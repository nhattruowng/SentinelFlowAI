package clients

import (
	"context"
	"time"
)

type IdentityProfile struct {
	Subject     string   `json:"subject"`
	Email       string   `json:"email"`
	DisplayName string   `json:"display_name"`
	TenantID    string   `json:"tenant_id"`
	Roles       []string `json:"roles"`
}

type DashboardSummary struct {
	OpenCases          int `json:"open_cases"`
	PendingTasks       int `json:"pending_tasks"`
	SlaBreaches        int `json:"sla_breaches"`
	NotificationsToday int `json:"notifications_today"`
}

type Case struct {
	ID          string    `json:"id"`
	TicketID    string    `json:"ticket_id"`
	Title       string    `json:"title"`
	Priority    string    `json:"priority"`
	Status      string    `json:"status"`
	AssignedTo  string    `json:"assigned_to"`
	CreatedAt   time.Time `json:"created_at"`
	UpdatedAt   time.Time `json:"updated_at"`
	Correlation string    `json:"correlation_id"`
}

type Task struct {
	ID          string    `json:"id"`
	CaseID      string    `json:"case_id"`
	Type        string    `json:"type"`
	Status      string    `json:"status"`
	Assignee    string    `json:"assignee"`
	DueAt       time.Time `json:"due_at"`
	Correlation string    `json:"correlation_id"`
}

type AuditEvent struct {
	ID            string    `json:"id"`
	Action        string    `json:"action"`
	ResourceType  string    `json:"resource_type"`
	ResourceID    string    `json:"resource_id"`
	Actor         string    `json:"actor"`
	CorrelationID string    `json:"correlation_id"`
	CreatedAt     time.Time `json:"created_at"`
}

type IngestTicketRequest struct {
	TenantID    string         `json:"tenant_id"`
	TicketID    string         `json:"ticket_id"`
	Source      string         `json:"source"`
	Channel     string         `json:"channel"`
	Title       string         `json:"title"`
	Description string         `json:"description"`
	Metadata    map[string]any `json:"metadata"`
}

type IngestTicketResult struct {
	EventID       string `json:"event_id"`
	CorrelationID string `json:"correlation_id"`
	Status        string `json:"status"`
}

type IdentityClient interface {
	GetProfile(ctx context.Context, subject string) (IdentityProfile, error)
}

type WorkflowClient interface {
	GetDashboardSummary(ctx context.Context, tenantID string) (DashboardSummary, error)
	ListCases(ctx context.Context, tenantID string) ([]Case, error)
	GetCase(ctx context.Context, tenantID, caseID string) (Case, error)
	ListTasks(ctx context.Context, tenantID string) ([]Task, error)
	ApproveTask(ctx context.Context, tenantID, taskID string) (Task, error)
}

type AuditClient interface {
	ListEvents(ctx context.Context, tenantID string) ([]AuditEvent, error)
}

type EventStreamClient interface {
	IngestTicket(ctx context.Context, request IngestTicketRequest) (IngestTicketResult, error)
}
