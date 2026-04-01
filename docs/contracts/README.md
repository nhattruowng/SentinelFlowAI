# Contracts Checklist

Can tao som:

- `proto/common/v1/common.proto`
- `proto/common/v1/health.proto`
- `proto/identity/v1/identity_service.proto`
- `proto/policy/v1/policy_service.proto`
- `proto/ai/v1/ai_brain_service.proto`
- `proto/workflow/v1/workflow_service.proto`
- `proto/notification/v1/notification_service.proto`
- `proto/audit/v1/audit_service.proto`
- `proto/orchestrator/v1/orchestrator_events.proto`

Event name convention:

- `sf.ticket.created.v1`
- `sf.ticket.updated.v1`
- `sf.ticket.triaged.v1`
- `sf.policy.evaluated.v1`
- `sf.workflow.case.created.v1`
- `sf.workflow.task.created.v1`
- `sf.workflow.escalated.v1`
- `sf.notification.requested.v1`
- `sf.notification.delivered.v1`
- `sf.audit.recorded.v1`
