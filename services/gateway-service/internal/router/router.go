package router

import (
	"log/slog"
	"net/http"
	"strings"

	"github.com/sentinelflow/gateway-service/internal/auth"
	"github.com/sentinelflow/gateway-service/internal/config"
	"github.com/sentinelflow/gateway-service/internal/handler"
	"github.com/sentinelflow/gateway-service/internal/middleware"
)

func New(cfg config.Config, logger *slog.Logger, verifier auth.Verifier, deps handler.Dependencies) http.Handler {
	mux := http.NewServeMux()

	mux.Handle("GET /health/live", handler.Live())
	mux.Handle("GET /health/ready", handler.Ready())

	protected := middleware.Chain(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch {
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/auth/me":
			handler.Me(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/dashboard/summary":
			handler.DashboardSummary(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/cases":
			handler.ListCases(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && strings.HasPrefix(r.URL.Path, "/api/v1/cases/"):
			handler.GetCase(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/tasks":
			handler.ListTasks(deps).ServeHTTP(w, r)
		case r.Method == http.MethodPost && strings.HasPrefix(r.URL.Path, "/api/v1/tasks/") && strings.HasSuffix(r.URL.Path, "/approve"):
			handler.ApproveTask(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/audit":
			handler.ListAuditEvents(deps).ServeHTTP(w, r)
		case r.Method == http.MethodPost && r.URL.Path == "/api/v1/tickets/ingest":
			handler.IngestTicket(deps).ServeHTTP(w, r)
		case r.Method == http.MethodGet && r.URL.Path == "/api/v1/stream":
			handler.Stream().ServeHTTP(w, r)
		default:
			handler.WriteError(w, http.StatusNotFound, "not_found", "route not found")
		}
	}), middleware.RequireAuth(verifier))

	mux.Handle("/api/", protected)

	return middleware.Chain(mux,
		middleware.Recover(logger),
		middleware.Correlation(),
		middleware.CORS(cfg),
		middleware.RequestLogging(logger),
	)
}
