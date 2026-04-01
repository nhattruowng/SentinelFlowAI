# frontend-dashboard

## Overview

`frontend-dashboard` la React + TailwindCSS web app cho operators, admins va auditors theo doi ticket flow, workflow escalation, SLA state va audit timeline.

## Responsibilities

- hien thi dashboard summary
- case va task work queue
- ticket detail + triage result
- approval UI
- audit timeline va correlation trace view
- realtime updates qua gateway websocket or SSE

## Non-Responsibilities

- khong goi truc tiep internal services
- khong hold service credentials nhay cam
- khong own business rules
- khong publish events truc tiep len NATS

## Dependencies

- `gateway-service`
- OIDC login flow qua Keycloak
- React router
- query client
- TailwindCSS

## API Surface

- `GET /api/v1/auth/me`
- `GET /api/v1/dashboard/summary`
- `GET /api/v1/cases`
- `GET /api/v1/cases/{caseId}`
- `GET /api/v1/tasks`
- `POST /api/v1/tasks/{taskId}/approve`
- `GET /api/v1/audit`
- `GET /api/v1/stream`

## UI Modules

- dashboard overview
- case list
- case detail
- task list
- approval panel
- audit explorer
- auth session shell

## Folder Layout

```text
web/frontend-dashboard/
  public/
  src/app/
  src/components/
  src/features/dashboard/
  src/features/tickets/
  src/features/audit/
  src/features/auth/
  src/features/shared/
  src/lib/api/
  src/lib/config/
  src/lib/state/
  src/lib/telemetry/
  src/styles/
  tests/
  deployments/docker/
  package.json
  tailwind.config.js
  Dockerfile
  README.md
```

## Local Setup

1. Scaffold React app voi Vite hoac equivalent.
2. Add TailwindCSS.
3. Tao auth layout + protected routes.
4. Tao API client layer chi point vao gateway.
5. Tao dashboard page, case list, task list.
6. Add realtime hook cho websocket or SSE.

## Environment Variables

- `VITE_API_BASE_URL`
- `VITE_OIDC_ISSUER`
- `VITE_OIDC_CLIENT_ID`
- `VITE_APP_NAME`
- `VITE_OTEL_ENDPOINT`

## Observability

- frontend telemetry cho page load, API latency, auth redirect failure
- hien thi `correlation_id` trong detail view neu co

## MVP TODO

- dashboard overview page
- case queue table
- task approve action
- audit timeline panel
- realtime badge updates

## Risks To Avoid

- call truc tiep workflow-service hay audit-service
- duplicate formatting/business rules khong can thiet tu backend
- local storage token handling khong an toan
