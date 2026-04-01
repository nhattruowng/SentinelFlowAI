package main

import (
	"context"
	"errors"
	"log/slog"
	"net/http"
	"os"
	"os/signal"
	"syscall"
	"time"

	"github.com/sentinelflow/gateway-service/internal/auth"
	"github.com/sentinelflow/gateway-service/internal/clients"
	"github.com/sentinelflow/gateway-service/internal/config"
	"github.com/sentinelflow/gateway-service/internal/handler"
	"github.com/sentinelflow/gateway-service/internal/router"
	"github.com/sentinelflow/gateway-service/internal/telemetry"
)

func main() {
	cfg := config.Load()
	logger := telemetry.NewLogger(cfg)

	deps := handler.Dependencies{
		Logger:            logger,
		IdentityClient:    clients.NewStaticIdentityClient(),
		WorkflowClient:    clients.NewStaticWorkflowClient(),
		AuditClient:       clients.NewStaticAuditClient(),
		EventStreamClient: clients.NewStaticEventStreamClient(),
	}

	authVerifier := auth.NewVerifier(cfg)
	app := router.New(cfg, logger, authVerifier, deps)

	server := &http.Server{
		Addr:              cfg.HTTPAddress(),
		Handler:           app,
		ReadHeaderTimeout: 5 * time.Second,
	}
	errCh := make(chan error, 1)

	ctx, stop := signal.NotifyContext(context.Background(), syscall.SIGINT, syscall.SIGTERM)
	defer stop()

	go func() {
		logger.Info("gateway-service starting", slog.String("addr", cfg.HTTPAddress()))
		if err := server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
		}
	}()

	select {
	case <-ctx.Done():
		stop()
	case err := <-errCh:
		logger.Error("gateway-service stopped unexpectedly", slog.String("error", err.Error()))
		os.Exit(1)
	}

	shutdownCtx, cancel := context.WithTimeout(context.Background(), 10*time.Second)
	defer cancel()

	if err := server.Shutdown(shutdownCtx); err != nil {
		logger.Error("gateway-service shutdown failed", slog.String("error", err.Error()))
		return
	}

	logger.Info("gateway-service stopped")
}
