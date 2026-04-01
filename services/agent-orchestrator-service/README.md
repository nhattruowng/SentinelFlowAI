# agent-orchestrator-service

## Overview

`agent-orchestrator-service` la C# execution-plane coordinator, chiu trach nhiem dieu phoi ticket flow theo tung buoc va luu run state cho multi-agent pipeline.

## Responsibilities

- consume ticket events tu NATS JetStream
- tao va cap nhat `agent_runs`
- goi `ai-brain-service` de triage
- goi `rules-policy-service` de evaluate gate
- goi `workflow-service` de tao case/task
- publish orchestration events
- enforce retry, timeout, idempotency

## Non-Responsibilities

- khong own task lifecycle
- khong own policy definitions
- khong own user permissions
- khong send notifications truc tiep

## Dependencies

- PostgreSQL `orchestrator_db`
- NATS JetStream
- gRPC clients: AI, policy, workflow
- background worker host trong ASP.NET Core

## Data Ownership

### Main Tables

- `agent_runs`
- `agent_steps`
- `tool_calls`
- `run_artifacts`
- `processed_events`

## Contracts

### Consumed Events

- `sf.ticket.created.v1`
- `sf.ticket.updated.v1`

### gRPC Outbound

- `SummarizeTicket`, `ClassifyTicket`, `EstimateRisk`
- `EvaluateSla`, `EvaluateActionPolicy`
- `CreateCase`, `CreateTask`, `RequestApproval`

### Published Events

- `sf.ticket.triaged.v1`
- `sf.orchestrator.failed.v1`
- `sf.policy.evaluation.requested.v1`

## Boundary Rules

- orchestration la coordination, khong phai source of truth cho workflow state
- moi risky action phai pass policy gate
- moi event consume phai qua dedupe check
- run state phai persist, khong chi nam trong memory

## Folder Layout

```text
services/agent-orchestrator-service/
  src/Api/
  src/Application/
  src/Domain/
  src/Infrastructure/Clients/
  src/Infrastructure/Messaging/
  src/Infrastructure/Persistence/
  src/Infrastructure/Telemetry/
  tests/
  deployments/docker/
  SentinelFlow.AgentOrchestrator.sln
  Dockerfile
  README.md
```

## Local Setup

1. Scaffold .NET solution va worker host.
2. Add JetStream consumer.
3. Tao persistence layer cho `agent_runs` va `processed_events`.
4. Add gRPC clients toi AI, policy, workflow.
5. Tao step executor pipeline.
6. Add replay endpoint hoac admin command sau.

## Environment Variables

- `ORCHESTRATOR_HTTP_PORT`
- `ORCHESTRATOR_GRPC_PORT`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `NATS_URL`
- `AI_BRAIN_GRPC_ADDR`
- `POLICY_GRPC_ADDR`
- `WORKFLOW_GRPC_ADDR`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- moi run phai co `run_id`, `ticket_id`, `correlation_id`
- metrics:
  - run success/failure
  - step latency
  - retry count
  - duplicate event drop count

## MVP TODO

- happy path ticket created -> triage -> policy -> workflow
- step timeout policies
- replay failed run
- store structured run artifact

## Risks To Avoid

- de workflow state duplicate trong orchestrator
- retry vo han khong co poison-state
- bo qua idempotency khi consumer redelivery
