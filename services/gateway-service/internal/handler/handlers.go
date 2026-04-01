package handler

import (
	"log/slog"

	"github.com/sentinelflow/gateway-service/internal/clients"
)

type Dependencies struct {
	Logger            *slog.Logger
	IdentityClient    clients.IdentityClient
	WorkflowClient    clients.WorkflowClient
	AuditClient       clients.AuditClient
	EventStreamClient clients.EventStreamClient
}
