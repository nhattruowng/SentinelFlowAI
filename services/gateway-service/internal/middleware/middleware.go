package middleware

import (
	"context"
	"log/slog"
	"net/http"
	"runtime/debug"
	"strings"
	"time"

	"github.com/sentinelflow/gateway-service/internal/auth"
	"github.com/sentinelflow/gateway-service/internal/config"
	"github.com/sentinelflow/gateway-service/internal/handler"
)

type Middleware func(http.Handler) http.Handler

type contextKey string

const correlationIDKey contextKey = "correlation_id"

func Chain(handler http.Handler, middlewares ...Middleware) http.Handler {
	wrapped := handler
	for i := len(middlewares) - 1; i >= 0; i-- {
		wrapped = middlewares[i](wrapped)
	}
	return wrapped
}

func Recover(logger *slog.Logger) Middleware {
	return func(next http.Handler) http.Handler {
		return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			defer func() {
				if recovered := recover(); recovered != nil {
					logger.Error("panic recovered",
						slog.Any("panic", recovered),
						slog.String("stack", string(debug.Stack())),
					)
					handler.WriteError(w, http.StatusInternalServerError, "internal_error", "unexpected server error")
				}
			}()

			next.ServeHTTP(w, r)
		})
	}
}

func Correlation() Middleware {
	return func(next http.Handler) http.Handler {
		return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			correlationID := strings.TrimSpace(r.Header.Get("X-Correlation-Id"))
			if correlationID == "" {
				correlationID = strings.TrimSpace(r.Header.Get("X-Request-Id"))
			}
			if correlationID == "" {
				correlationID = strconvTimeID()
			}

			ctx := context.WithValue(r.Context(), correlationIDKey, correlationID)
			w.Header().Set("X-Correlation-Id", correlationID)
			next.ServeHTTP(w, r.WithContext(ctx))
		})
	}
}

func CORS(cfg config.Config) Middleware {
	return func(next http.Handler) http.Handler {
		return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			origin := r.Header.Get("Origin")
			if allowOrigin(cfg.AllowedOrigins, origin) {
				w.Header().Set("Access-Control-Allow-Origin", originOrWildcard(origin))
				w.Header().Set("Access-Control-Allow-Headers", "Authorization, Content-Type, X-Correlation-Id, X-Tenant-Id, X-User-Id, X-User-Roles")
				w.Header().Set("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
			}

			if r.Method == http.MethodOptions {
				w.WriteHeader(http.StatusNoContent)
				return
			}

			next.ServeHTTP(w, r)
		})
	}
}

func RequestLogging(logger *slog.Logger) Middleware {
	return func(next http.Handler) http.Handler {
		return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			startedAt := time.Now()
			recorder := &statusRecorder{ResponseWriter: w, statusCode: http.StatusOK}

			next.ServeHTTP(recorder, r)

			logger.Info("http request completed",
				slog.String("method", r.Method),
				slog.String("path", r.URL.Path),
				slog.Int("status_code", recorder.statusCode),
				slog.Duration("duration", time.Since(startedAt)),
				slog.String("correlation_id", CorrelationIDFromContext(r.Context())),
			)
		})
	}
}

func RequireAuth(verifier auth.Verifier) Middleware {
	return func(next http.Handler) http.Handler {
		return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
			principal, err := verifier.Verify(r.Context(), r)
			if err != nil {
				handler.WriteError(w, http.StatusUnauthorized, "unauthorized", err.Error())
				return
			}

			next.ServeHTTP(w, r.WithContext(auth.ContextWithPrincipal(r.Context(), principal)))
		})
	}
}

func CorrelationIDFromContext(ctx context.Context) string {
	value, ok := ctx.Value(correlationIDKey).(string)
	if !ok {
		return ""
	}

	return value
}

type statusRecorder struct {
	http.ResponseWriter
	statusCode int
}

func (r *statusRecorder) WriteHeader(statusCode int) {
	r.statusCode = statusCode
	r.ResponseWriter.WriteHeader(statusCode)
}

func allowOrigin(allowed []string, origin string) bool {
	for _, item := range allowed {
		if item == "*" || item == origin {
			return true
		}
	}

	return false
}

func originOrWildcard(origin string) string {
	if strings.TrimSpace(origin) == "" {
		return "*"
	}

	return origin
}

func strconvTimeID() string {
	return time.Now().UTC().Format("20060102150405.000000000")
}
