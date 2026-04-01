package clients

import (
	"context"
	"fmt"
	"time"
)

func NewStaticIdentityClient() IdentityClient {
	return staticIdentityClient{}
}

func NewStaticWorkflowClient() WorkflowClient {
	return staticWorkflowClient{}
}

func NewStaticAuditClient() AuditClient {
	return staticAuditClient{}
}

func NewStaticEventStreamClient() EventStreamClient {
	return staticEventStreamClient{}
}

type staticIdentityClient struct{}
type staticWorkflowClient struct{}
type staticAuditClient struct{}
type staticEventStreamClient struct{}

func (staticIdentityClient) GetProfile(_ context.Context, subject string) (IdentityProfile, error) {
	return IdentityProfile{
		Subject:     subject,
		Email:       "operator@sentinelflow.local",
		DisplayName: "Sentinel Operator",
		TenantID:    "tenant-demo",
		Roles:       []string{"sf-admin", "sf-operator"},
	}, nil
}

func (staticWorkflowClient) GetDashboardSummary(_ context.Context, _ string) (DashboardSummary, error) {
	return DashboardSummary{
		OpenCases:          12,
		PendingTasks:       5,
		SlaBreaches:        1,
		NotificationsToday: 18,
	}, nil
}

func (staticWorkflowClient) ListCases(_ context.Context, _ string) ([]Case, error) {
	now := time.Now().UTC()
	return []Case{
		{
			ID:          "case-1001",
			TicketID:    "TCK-001",
			Title:       "Payment deducted but transaction failed",
			Priority:    "P1",
			Status:      "OPEN",
			AssignedTo:  "ops-oncall",
			CreatedAt:   now.Add(-35 * time.Minute),
			UpdatedAt:   now.Add(-5 * time.Minute),
			Correlation: "corr-demo-001",
		},
		{
			ID:          "case-1002",
			TicketID:    "TCK-002",
			Title:       "Enterprise customer cannot access SSO",
			Priority:    "P2",
			Status:      "WAITING_APPROVAL",
			AssignedTo:  "identity-team",
			CreatedAt:   now.Add(-90 * time.Minute),
			UpdatedAt:   now.Add(-15 * time.Minute),
			Correlation: "corr-demo-002",
		},
	}, nil
}

func (c staticWorkflowClient) GetCase(ctx context.Context, tenantID, caseID string) (Case, error) {
	cases, _ := c.ListCases(ctx, tenantID)
	for _, item := range cases {
		if item.ID == caseID {
			return item, nil
		}
	}

	return Case{}, fmt.Errorf("case not found: %s", caseID)
}

func (staticWorkflowClient) ListTasks(_ context.Context, _ string) ([]Task, error) {
	now := time.Now().UTC()
	return []Task{
		{
			ID:          "task-2001",
			CaseID:      "case-1001",
			Type:        "ESCALATION",
			Status:      "PENDING",
			Assignee:    "ops-oncall",
			DueAt:       now.Add(10 * time.Minute),
			Correlation: "corr-demo-001",
		},
		{
			ID:          "task-2002",
			CaseID:      "case-1002",
			Type:        "APPROVAL",
			Status:      "PENDING",
			Assignee:    "service-owner",
			DueAt:       now.Add(30 * time.Minute),
			Correlation: "corr-demo-002",
		},
	}, nil
}

func (c staticWorkflowClient) ApproveTask(ctx context.Context, tenantID, taskID string) (Task, error) {
	tasks, _ := c.ListTasks(ctx, tenantID)
	for _, item := range tasks {
		if item.ID == taskID {
			item.Status = "APPROVED"
			return item, nil
		}
	}

	return Task{}, fmt.Errorf("task not found: %s", taskID)
}

func (staticAuditClient) ListEvents(_ context.Context, _ string) ([]AuditEvent, error) {
	now := time.Now().UTC()
	return []AuditEvent{
		{
			ID:            "audit-3001",
			Action:        "ticket.triaged",
			ResourceType:  "ticket",
			ResourceID:    "TCK-001",
			Actor:         "agent-orchestrator-service",
			CorrelationID: "corr-demo-001",
			CreatedAt:     now.Add(-20 * time.Minute),
		},
		{
			ID:            "audit-3002",
			Action:        "workflow.task.created",
			ResourceType:  "task",
			ResourceID:    "task-2001",
			Actor:         "workflow-service",
			CorrelationID: "corr-demo-001",
			CreatedAt:     now.Add(-18 * time.Minute),
		},
	}, nil
}

func (staticEventStreamClient) IngestTicket(_ context.Context, request IngestTicketRequest) (IngestTicketResult, error) {
	correlationID := fmt.Sprintf("corr-%s", request.TicketID)
	return IngestTicketResult{
		EventID:       fmt.Sprintf("evt-%s", request.TicketID),
		CorrelationID: correlationID,
		Status:        "ACCEPTED",
	}, nil
}
