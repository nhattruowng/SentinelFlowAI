# gateway-service

## Overview

`gateway-service` la edge service bang Go, dong vai tro entrypoint duy nhat cho frontend-dashboard va external clients.

## Responsibilities

- terminate HTTP requests tu frontend va external integrations
- xac thuc JWT/OIDC va trich xuat tenant context
- route request den internal services qua gRPC hoac REST noi bo
- expose websocket or SSE channel cho realtime updates
- enforce rate limiting, request validation, correlation id, tracing

## Non-Responsibilities

- khong chua business orchestration
- khong evaluate policy hay SLA
- khong own workflow/task state
- khong query truc tiep database cua service khac

## Dependencies

- Keycloak hoac OIDC provider cho authn
- `identity-service` cho authz va principal lookup
- `workflow-service` cho cases/tasks read APIs
- `audit-service` cho audit query
- `event-stream-service` cho ingest facade
- Redis cho rate limit/cache neu can

## API Surface

### External REST

- `GET /api/v1/auth/me`
- `GET /api/v1/dashboard/summary`
- `GET /api/v1/cases`
- `GET /api/v1/cases/{caseId}`
- `GET /api/v1/tasks`
- `POST /api/v1/tasks/{taskId}/approve`
- `GET /api/v1/audit`
- `POST /api/v1/tickets/ingest`
- `GET /api/v1/stream`

### Internal Calls

- gRPC toi `identity-service`
- gRPC toi `workflow-service`
- gRPC toi `audit-service`
- HTTP hoac gRPC toi `event-stream-service`

## Data Ownership

- khong so huu business database
- co the su dung Redis cho:
  - rate limiting
  - short-lived session cache
  - realtime connection registry

## Folder Layout

```text
services/gateway-service/
  cmd/server/
  internal/config/
  internal/handler/
  internal/middleware/
  internal/router/
  internal/auth/
  internal/clients/
  internal/telemetry/
  pkg/
  api/openapi/
  deployments/docker/
  tests/
  Dockerfile
  go.mod
  README.md
```

## Local Setup

1. Tao `go.mod`.
2. Add HTTP router va middleware stack.
3. Add config loader tu env.
4. Tao gRPC client factory cho identity, workflow, audit.
5. Add `/health/live` va `/health/ready`.
6. Ket noi Redis neu can rate limit.

## Environment Variables

- `GATEWAY_HTTP_PORT`
- `GATEWAY_ALLOWED_ORIGINS`
- `OIDC_ISSUER_URL`
- `OIDC_AUDIENCE`
- `IDENTITY_GRPC_ADDR`
- `WORKFLOW_GRPC_ADDR`
- `AUDIT_GRPC_ADDR`
- `EVENT_STREAM_BASE_URL`
- `REDIS_ADDR`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- JSON structured logs
- request log phai co `trace_id`, `span_id`, `correlation_id`, `tenant_id`
- propagate `traceparent` qua outbound calls
- metrics toi thieu:
  - request count
  - request latency
  - auth failures
  - upstream error rate
  - websocket connections

## MVP TODO

- auth middleware + tenant extraction
- dashboard summary endpoint
- case/task read proxy
- ingest proxy endpoint
- websocket or SSE push channel

## Risks To Avoid

- de gateway tro thanh business gateway
- aggregation qua nhieu logic business tai edge
- bypass authz check vi cache stale
