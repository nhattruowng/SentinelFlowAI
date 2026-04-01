package tests

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"

	"github.com/sentinelflow/gateway-service/internal/auth"
	"github.com/sentinelflow/gateway-service/internal/clients"
	"github.com/sentinelflow/gateway-service/internal/config"
	"github.com/sentinelflow/gateway-service/internal/handler"
	"github.com/sentinelflow/gateway-service/internal/router"
)

func TestHealthLive(t *testing.T) {
	cfg := config.Config{
		ServiceName:    "gateway-service",
		Environment:    "test",
		AllowedOrigins: []string{"*"},
		AuthMode:       "disabled",
	}

	deps := handler.Dependencies{
		Logger:            slog.Default(),
		IdentityClient:    clients.NewStaticIdentityClient(),
		WorkflowClient:    clients.NewStaticWorkflowClient(),
		AuditClient:       clients.NewStaticAuditClient(),
		EventStreamClient: clients.NewStaticEventStreamClient(),
	}

	app := router.New(cfg, slog.Default(), auth.NewVerifier(cfg), deps)
	req := httptest.NewRequest(http.MethodGet, "/health/live", nil)
	recorder := httptest.NewRecorder()

	app.ServeHTTP(recorder, req)

	if recorder.Code != http.StatusOK {
		t.Fatalf("expected status 200, got %d", recorder.Code)
	}
}
