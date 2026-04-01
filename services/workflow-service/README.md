# workflow-service

## Overview

`workflow-service` la C# service so huu case, task, approval, escalation va SLA timer lifecycle. Day la source of truth cho human-in-the-loop va workflow state.

## Responsibilities

- tao va cap nhat case
- tao task escalation hoac approval
- quan ly assignment va task status
- manage SLA timers
- publish workflow state changes qua outbox
- expose read model cho dashboard

## Non-Responsibilities

- khong infer triage AI
- khong own policy decisions
- khong own user identity or authz
- khong gui notification truc tiep

## Dependencies

- PostgreSQL `workflow_db`
- NATS JetStream
- gRPC server stack
- background scheduler cho timers

## Data Ownership

### Main Tables

- `cases`
- `tasks`
- `task_events`
- `approvals`
- `sla_timers`
- `outbox_events`

## Contracts

### gRPC

- `CreateCase`
- `CreateTask`
- `RequestApproval`
- `EscalateCase`
- `ListCases`
- `ListTasks`

### Read REST via Gateway

- `GET /api/v1/cases`
- `GET /api/v1/cases/{caseId}`
- `GET /api/v1/tasks`
- `POST /api/v1/tasks/{taskId}/approve`

### Consumed Events

- `sf.ticket.triaged.v1`
- `sf.policy.evaluated.v1`

### Published Events

- `sf.workflow.case.created.v1`
- `sf.workflow.task.created.v1`
- `sf.workflow.approval.required.v1`
- `sf.workflow.escalated.v1`
- `sf.workflow.task.completed.v1`

## Boundary Rules

- task va case state chi nam tai service nay
- downstream services khong duoc update `workflow_db` truc tiep
- moi state transition quan trong phai co event
- scheduler jobs phai idempotent

## Folder Layout

```text
services/workflow-service/
  src/Api/
  src/Application/
  src/Domain/
  src/Infrastructure/Messaging/
  src/Infrastructure/Persistence/
  src/Infrastructure/Scheduling/
  src/Infrastructure/Telemetry/
  tests/
  deployments/docker/
  SentinelFlow.Workflow.sln
  Dockerfile
  README.md
```

## Local Setup

1. Scaffold .NET solution.
2. Add EF Core or Dapper persistence layer.
3. Tao aggregates cho case, task, approval.
4. Add outbox worker.
5. Add timer scheduler.
6. Add gRPC commands va list queries.

## Environment Variables

- `WORKFLOW_HTTP_PORT`
- `WORKFLOW_GRPC_PORT`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `NATS_URL`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- logs phai co `case_id`, `task_id`, `ticket_id`, `correlation_id`
- metrics:
  - task created count
  - approval pending count
  - timer breach count
  - outbox lag

## MVP TODO

- create case when breach risk high
- create escalation task
- simple approval flow
- case/task list query cho dashboard

## Risks To Avoid

- de orchestrator own workflow state
- cron scheduler khong dedupe khi restart
- outbox publish khong transactional
