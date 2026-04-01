# SentinelFlow AI Implementation Blueprint

## 1. Tong quan

### Tom tat muc tieu he thong

SentinelFlow AI la nen tang multi-agent AI theo kien truc microservice, event-driven, nham tu dong hoa va kiem soat quy trinh AI Support + SLA Control. Luong MVP:

`ticket event -> agent triage -> policy/SLA evaluation -> workflow escalation -> notification -> audit -> dashboard`

### Nhom service va vai tro

| Nhom | Services | Vai tro |
|---|---|---|
| Control Plane | `identity-service`, `rules-policy-service`, `audit-service` | Governance, authz, policy gate, auditability |
| Execution Plane | `event-stream-service`, `agent-orchestrator-service`, `ai-brain-service`, `workflow-service`, `notification-service` | Ingest, triage, evaluate, act, notify |
| Edge/UI | `gateway-service`, `frontend-dashboard` | External entrypoint, dashboard, realtime updates |

### Tai sao phan ngon ngu nhu vay

| Nhom | Ngon ngu | Ly do |
|---|---|---|
| Gateway/Event/Notification | Go | Network-heavy, concurrency tot, footprint nho, phu hop I/O services |
| Identity/Rules/Audit | Java | Spring Boot phu hop IAM, policy, transaction va enterprise concerns |
| Orchestrator/Workflow | C# | ASP.NET Core + background processing manh cho orchestration va state machine |
| AI Brain | Python | Ecosystem LLM/ML, prompt tooling, retrieval va experimentation nhanh |
| Frontend | React + Tailwind | UI dashboard nhanh, component-driven, phu hop admin console |

### Cach service giao tiep

| Loai giao tiep | Dung cho | Quy tac |
|---|---|---|
| REST | Frontend va external integrations | Frontend chi goi gateway; external webhooks vao gateway/event-stream |
| gRPC + Protobuf | Noi bo service-to-service | Default cho sync request/response, typed contract, low latency |
| NATS JetStream events | Async workflow va fan-out | Default cho state transition, notifications, audit capture, decoupling |

So do flow:

```text
frontend -> gateway -> REST/gRPC -> internal services
external ticket source -> gateway/event-stream -> NATS JetStream
event-stream -> agent-orchestrator -> ai-brain + rules-policy -> workflow
workflow -> notification + audit -> gateway realtime -> frontend
```

## 2. Tree mono-repo

```text
sentinelflow/
  README.md
  Makefile
  .gitignore
  buf.yaml
  docs/
    architecture/
    blueprints/
      sentinelflow-implementation-blueprint.md
    contracts/
      README.md
    diagrams/
    runbooks/
  proto/
    README.md
    common/v1/
    identity/v1/
    policy/v1/
    audit/v1/
    eventing/v1/
    ai/v1/
    orchestrator/v1/
    workflow/v1/
    notification/v1/
  services/
    gateway-service/
    identity-service/
    event-stream-service/
    ai-brain-service/
    agent-orchestrator-service/
    rules-policy-service/
    workflow-service/
    notification-service/
    audit-service/
  web/
    frontend-dashboard/
  db/
    identity_db/
    ingest_db/
    ai_db/
    orchestrator_db/
    policy_db/
    workflow_db/
    notify_db/
    audit_db/
  infra/
    compose/
    postgres/init/
    keycloak/realm/
    nats/streams/
    nats/consumers/
    observability/
    env/
    seeds/events/
    scripts/
  scripts/
```

## 3. Service-by-service detail

### 3.1 gateway-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Go |
| Vai tro | Edge gateway cho frontend va external clients |
| Trach nhiem chinh | Auth middleware, tenant context, REST facade, websocket or SSE fan-out |
| Input | HTTP tu frontend, webhook tu external systems |
| Output | gRPC toi internal services, websocket or SSE cho frontend |
| Giao tiep | REST outward, gRPC inward |
| Database so huu | Khong bat buoc; Redis cho cache/rate-limit |

- Dependencies chinh: Keycloak JWKS/OIDC, Redis, OpenTelemetry SDK, gRPC clients.
- Middleware/cross-cutting: authn, authz pre-check, correlation id, tracing, logging, panic recovery, request size limit.
- Logging/tracing/config/secrets: log JSON; propagate `traceparent`; secrets qua env/secret store; config file + env override.
- Rule ky thuat: gateway phai mong; khong chua orchestration business; khong query DB service khac.
- API hoac RPC can co: `POST /api/v1/tickets/ingest`, `GET /api/v1/dashboard/summary`, `GET /api/v1/cases`, `GET /api/v1/audit`, `GET /api/v1/stream`.
- Event publish/consume: thuong khong consume bus truc tiep; co the publish edge observability events neu can.
- Setup ban dau: scaffold Go module, router, middleware stack, health endpoints, grpc client factory.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: chuyen JWT -> internal principal headers, enforce frontend chi qua gateway.
- TODO MVP: dashboard aggregation endpoint, websocket push, role-based route guard.
- Rui ro can tranh: thanh business gateway; long-running business transactions tai gateway.

### 3.2 identity-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Java Spring Boot |
| Vai tro | Tenant, RBAC, authz decision, Keycloak integration |
| Trach nhiem chinh | Role-permission mapping, tenant access, service authz lookup |
| Input | gRPC authz requests, admin REST qua gateway |
| Output | Authz decisions, tenant/user metadata |
| Giao tiep | gRPC noi bo, REST admin |
| Database so huu | `identity_db` |

- Bang du lieu chinh: `tenants`, `users`, `roles`, `permissions`, `user_roles`, `role_permissions`, `oidc_identities`, `api_clients`.
- Dependencies chinh: PostgreSQL, Keycloak admin API, Spring Security, gRPC server.
- Middleware/cross-cutting: audit admin changes, cache permission lookup, optimistic locking.
- Logging/tracing/config/secrets: tenant-aware logging, trace propagation, DB creds qua env.
- Rule ky thuat: authn o Keycloak; authz ownership o identity-service; khong embed policy escalation rules tai day.
- API hoac RPC can co: `CheckPermission`, `GetUserProfile`, `ListTenantRoles`, `SyncIdentity`.
- Event publish/consume: publish `sf.identity.role.updated.v1` khi can.
- Setup ban dau: tao Spring Boot app, Flyway/Liquibase, Keycloak client, grpc endpoint.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: app-level authz tách khoi IdP de tranh service nao do tu doc JWT va tu quyen.
- TODO MVP: RBAC co ban, tenant bootstrap, admin role assignment.
- Rui ro can tranh: business services tu parse JWT roi authz local gay drift.

### 3.3 event-stream-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Go |
| Vai tro | Ingest ticket events va normalize thanh CloudEvents |
| Trach nhiem chinh | Validation, normalization, dedupe, outbox publish, DLQ handoff |
| Input | Webhook/API tu external ticket systems |
| Output | Events len NATS JetStream |
| Giao tiep | REST inbound, JetStream outbound |
| Database so huu | `ingest_db` |

- Bang du lieu chinh: `ingest_sources`, `ingest_endpoints`, `ingest_events_raw`, `outbox_events`, `publish_attempts`.
- Dependencies chinh: NATS client, PostgreSQL, JSON schema validator.
- Middleware/cross-cutting: idempotency key enforcement, payload size limit, poison-message tagging.
- Logging/tracing/config/secrets: log request envelope, trace correlation theo CloudEvents extension.
- Rule ky thuat: service nay khong evaluate SLA, khong call AI.
- API hoac RPC can co: `POST /internal/ingest/tickets`, `POST /internal/ingest/webhooks/{source}`.
- Event publish/consume: publish cac `sf.ticket.*.v1`.
- Setup ban dau: CloudEvents envelope builder, outbox worker, NATS publisher, health checks.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: raw event luu de replay/debug, nhung business payload phai la normalized shape.
- TODO MVP: one source adapter mau, replay endpoint noi bo, DLQ subject.
- Rui ro can tranh: publish truc tiep khong outbox; letting external schema leak vao internal event.

### 3.4 ai-brain-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Python FastAPI + gRPC server |
| Vai tro | Summarize, classify, risk hints, prompt/model routing |
| Trach nhiem chinh | Structured AI decision payload, prompt/template versioning |
| Input | gRPC requests tu orchestrator |
| Output | Triage result cho orchestrator |
| Giao tiep | gRPC internal, REST admin/test optional |
| Database so huu | `ai_db` |

- Bang du lieu chinh: `model_providers`, `model_configs`, `prompt_templates`, `ticket_inferences`.
- Dependencies chinh: LLM SDK, PostgreSQL, optional vector store, telemetry exporter.
- Middleware/cross-cutting: prompt guardrails, timeout budget, model fallback, PII scrubbing.
- Logging/tracing/config/secrets: khong log raw secret/prompt sensitive; token usage metrics.
- Rule ky thuat: khong publish workflow event truc tiep; khong tu call notification.
- API hoac RPC can co: `SummarizeTicket`, `ClassifyTicket`, `EstimateRisk`, `GenerateSuggestedActions`.
- Event publish/consume: co the publish `sf.ai.inference.logged.v1` cho analytics neu can.
- Setup ban dau: FastAPI + gRPC dual server, prompt registry, model router abstraction.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: moi output AI phai la schema-co-rang buoc, khong de free-form text lam command source.
- TODO MVP: one provider adapter, one deterministic mock model, confidence score field.
- Rui ro can tranh: schema AI output khong deterministic; letting model choose unsupported action types.

### 3.5 agent-orchestrator-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | C# ASP.NET Core |
| Vai tro | Dieu phoi agent run lifecycle |
| Trach nhiem chinh | Consume ticket events, tao `agent_run`, call AI, call policy, call workflow |
| Input | Ticket events tu bus |
| Output | Calls toi AI, policy, workflow; orchestration events |
| Giao tiep | JetStream consume/publish, gRPC sync |
| Database so huu | `orchestrator_db` |

- Bang du lieu chinh: `agent_runs`, `agent_steps`, `tool_calls`, `run_artifacts`, `processed_events`.
- Dependencies chinh: NATS JetStream client, PostgreSQL, gRPC clients, retry libs.
- Middleware/cross-cutting: idempotency, backoff, circuit breaking, failure state capture.
- Logging/tracing/config/secrets: run-level correlation id, per-step spans, action decision audit hooks.
- Rule ky thuat: orchestrator dieu phoi, khong so huu task state; policy gate bat buoc truoc risky action.
- API hoac RPC can co: consumer-based, `RunReplay`, `GetRunStatus` optional.
- Event publish/consume: consume `sf.ticket.*.v1`; publish `sf.ticket.triaged.v1`, `sf.orchestrator.failed.v1`.
- Setup ban dau: worker host, JetStream durable consumer, step executor, gRPC clients.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: moi step phai co timeout budget va reason code.
- TODO MVP: ticket created happy path, retry policy, failure state machine.
- Rui ro can tranh: dat business state vao memory; duplicate processing neu thieu `processed_events`.

### 3.6 rules-policy-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Java Spring Boot |
| Vai tro | SLA evaluation va risk action gate |
| Trach nhiem chinh | Evaluate SLA rules, route policy, approval threshold, allowed actions |
| Input | gRPC tu orchestrator/workflow/gateway admin |
| Output | Policy decisions co version |
| Giao tiep | gRPC internal, REST admin via gateway |
| Database so huu | `policy_db` |

- Bang du lieu chinh: `sla_policies`, `routing_policies`, `action_policies`, `policy_evaluations`.
- Dependencies chinh: PostgreSQL, rules engine hoac policy-as-code engine, cache.
- Middleware/cross-cutting: policy version pinning, explain decision, dry-run mode.
- Logging/tracing/config/secrets: log versioned policy id, no hidden fallback decisions.
- Rule ky thuat: moi risky action phai qua service nay; khong tao workflow task tai day.
- API hoac RPC can co: `EvaluateSla`, `EvaluateActionPolicy`, `EvaluateRouting`, `GetActivePolicySet`.
- Event publish/consume: publish `sf.policy.evaluated.v1`, `sf.policy.version.published.v1`.
- Setup ban dau: policy repository, evaluator, versioning, explain payload.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: response phai co `decision_reason`, `policy_version`, `approval_required`.
- TODO MVP: SLA deadlines by priority, approval_required boolean, reason codes.
- Rui ro can tranh: hardcode policy trong orchestrator/workflow gay split-brain logic.

### 3.7 workflow-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | C# ASP.NET Core |
| Vai tro | Case, task, approval, timer, escalation |
| Trach nhiem chinh | Create case/task, manage lifecycle, approvals, SLA timers |
| Input | gRPC commands, workflow-related events |
| Output | Workflow events cho notify, audit, dashboard |
| Giao tiep | gRPC internal, REST read facade via gateway, JetStream publish/consume |
| Database so huu | `workflow_db` |

- Bang du lieu chinh: `cases`, `tasks`, `task_events`, `approvals`, `sla_timers`, `outbox_events`.
- Dependencies chinh: PostgreSQL, background scheduler, NATS publisher.
- Middleware/cross-cutting: optimistic concurrency, outbox relay, timer jobs idempotent.
- Logging/tracing/config/secrets: case/task correlation, audit hook per important action.
- Rule ky thuat: task ownership nam tai workflow-service; khong de orchestrator sua task DB truc tiep.
- API hoac RPC can co: `CreateCase`, `CreateTask`, `RequestApproval`, `EscalateCase`, `ListCases`, `ListTasks`.
- Event publish/consume: consume `sf.policy.evaluated.v1`, `sf.ticket.triaged.v1`; publish workflow state events.
- Setup ban dau: DB model, command handlers, outbox worker, timer scheduler.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: `task_events` la event history cap service, khac voi global audit.
- TODO MVP: create case on breach-risk, assign queue, simple approval path.
- Rui ro can tranh: direct sync call chain qua dai; cron timers khong idempotent.

### 3.8 notification-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Go |
| Vai tro | Delivery engine cho email, Slack, webhook |
| Trach nhiem chinh | Render template, chon provider, retry, record delivery attempts |
| Input | Notification-related events va optional admin REST |
| Output | Delivery result events |
| Giao tiep | JetStream consume/publish, REST admin/test |
| Database so huu | `notify_db` |

- Bang du lieu chinh: `channels`, `templates`, `notification_requests`, `delivery_attempts`, `processed_events`.
- Dependencies chinh: NATS, PostgreSQL, SMTP/Slack providers, secret manager.
- Middleware/cross-cutting: rate limiting, retry with backoff, provider failover.
- Logging/tracing/config/secrets: redact recipient secrets, store provider response summary only.
- Rule ky thuat: khong tu sinh business event ngoai delivery result; khong doc workflow DB.
- API hoac RPC can co: `POST /internal/notifications/preview`, `DispatchNotification` optional gRPC.
- Event publish/consume: consume workflow events; publish `sf.notification.delivered.v1`, `sf.notification.failed.v1`.
- Setup ban dau: one email mock provider, one Slack webhook adapter, event consumer.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: moi delivery request phai co idempotency key cap business event.
- TODO MVP: template rendering, dead-letter strategy, preview endpoint.
- Rui ro can tranh: duplicate sends neu thieu idempotency; template drift khong versioning.

### 3.9 audit-service

| Muc | Gia tri |
|---|---|
| Ngon ngu | Java Spring Boot |
| Vai tro | Append-only audit trail va query/export |
| Trach nhiem chinh | Luu immutable-ish audit records, search/export |
| Input | Events tu bus, query tu gateway |
| Output | Audit search/export results |
| Giao tiep | JetStream consume, REST/gRPC query |
| Database so huu | `audit_db` |

- Bang du lieu chinh: `audit_events`, `audit_export_jobs` optional, partition tables.
- Dependencies chinh: PostgreSQL, object storage optional cho export lon.
- Middleware/cross-cutting: append-only rule, partitioning, retention, hashing tamper evidence optional.
- Logging/tracing/config/secrets: preserve correlation id, trace event ingest.
- Rule ky thuat: audit-service khong duoc tro thanh transaction source of truth cho workflow.
- API hoac RPC can co: `ListAuditEvents`, `GetResourceTimeline`, `ExportAudit`.
- Event publish/consume: consume all important business events; publish export-ready event optional.
- Setup ban dau: generic CloudEvent consumer, audit mapper, query API.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: timeline query can toi uu theo `tenant_id + correlation_id + time`.
- TODO MVP: timeline by ticket/case, correlation search, CSV export.
- Rui ro can tranh: luu payload qua lon khong partition; cho phep update audit rows.

### 3.10 frontend-dashboard

| Muc | Gia tri |
|---|---|
| Ngon ngu | React + TailwindCSS |
| Vai tro | Dashboard, case/task views, audit timeline, realtime monitoring |
| Trach nhiem chinh | Hien thi case queue, SLA status, audit trail, ticket triage result |
| Input | REST + websocket or SSE tu gateway |
| Output | User actions toi gateway |
| Giao tiep | REST + websocket or SSE |
| Database so huu | Khong |

- Dependencies chinh: router, query client, state management nhe, telemetry web.
- Middleware/cross-cutting: role-based route guards, retry on reconnect, correlation id display in detail view.
- Logging/tracing/config/secrets: frontend telemetry, khong luu secret trong local storage neu co the.
- Rule ky thuat: khong goi truc tiep backend services; khong chua business rules policy.
- API can co: `/api/v1/dashboard/summary`, `/api/v1/cases`, `/api/v1/tasks`, `/api/v1/audit`, `/api/v1/stream`.
- Event publish/consume: frontend khong consume bus truc tiep; realtime qua gateway.
- Setup ban dau: app shell, auth callback, dashboard layout, case detail, audit panel.
- Folder structure rieng: xem Phan 4.
- Ghi chu trien khai: UI nen center quanh work queue va audit explainability, khong chi charts.
- TODO MVP: dashboard landing, task list, realtime badge updates.
- Rui ro can tranh: call thang workflow/audit services; duplicate business transform trong frontend.

## 4. Folder tree tung service

### gateway-service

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

### identity-service

```text
services/identity-service/
  src/main/java/com/sentinelflow/identity/
    config/
    controller/
    grpc/
    domain/
    application/
    infrastructure/
    repository/
    security/
  src/main/resources/
    application.yml
    db/migration/
  src/test/java/com/sentinelflow/identity/
  deployments/docker/
  docs/
  build.gradle
  Dockerfile
  README.md
```

### event-stream-service

```text
services/event-stream-service/
  cmd/server/
  internal/config/
  internal/http/
  internal/ingest/
  internal/jetstream/
  internal/outbox/
  internal/store/
  internal/telemetry/
  pkg/
  deployments/docker/
  tests/
  Dockerfile
  go.mod
  README.md
```

### ai-brain-service

```text
services/ai-brain-service/
  app/api/
  app/core/
  app/domain/
  app/services/
  app/adapters/llm/
  app/adapters/vectorstore/
  app/adapters/repository/
  app/telemetry/
  tests/
  deployments/docker/
  pyproject.toml
  Dockerfile
  README.md
```

### agent-orchestrator-service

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

### rules-policy-service

```text
services/rules-policy-service/
  src/main/java/com/sentinelflow/policy/
    config/
    controller/
    grpc/
    domain/
    application/
    engine/
    repository/
  src/main/resources/
    application.yml
    db/migration/
    policies/
  src/test/java/com/sentinelflow/policy/
  deployments/docker/
  docs/
  build.gradle
  Dockerfile
  README.md
```

### workflow-service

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

### notification-service

```text
services/notification-service/
  cmd/server/
  internal/config/
  internal/channel/
  internal/consumer/
  internal/provider/
  internal/store/
  internal/template/
  internal/telemetry/
  pkg/
  deployments/docker/
  tests/
  Dockerfile
  go.mod
  README.md
```

### audit-service

```text
services/audit-service/
  src/main/java/com/sentinelflow/audit/
    config/
    controller/
    grpc/
    consumer/
    domain/
    application/
    repository/
  src/main/resources/
    application.yml
    db/migration/
  src/test/java/com/sentinelflow/audit/
  deployments/docker/
  docs/
  build.gradle
  Dockerfile
  README.md
```

### frontend-dashboard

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

## 5. Notes tung service

### gateway-service

- service nay lam gi: entrypoint duy nhat cho frontend, auth middleware, route to internal APIs, realtime fan-out.
- khong duoc lam gi: business workflow orchestration, policy evaluation, direct DB hop nhat.
- boundary: chi facade va edge concerns.
- khi nao nen goi REST: frontend CRUD/read model, external webhook, admin endpoints.
- khi nao nen publish event: edge-level observability hoac accepted ingest handoff; khong dung cho read API.
- khi nao nen dung gRPC: gateway can sync typed calls vao identity, workflow, audit, event-stream.
- du lieu nao khong duoc truy cap truc tiep: `workflow_db`, `identity_db`, `audit_db`.
- logic nao phai de tai service nay: request auth, tenant extraction, correlation injection, route-level auth guard.

### identity-service

- service nay lam gi: source of truth cho tenant, role, permission mapping o app-level.
- khong duoc lam gi: enforce SLA, workflow approvals, AI prompt logic.
- boundary: identity va authorization business boundary, khong phai full IdP thay Keycloak.
- khi nao nen goi REST: admin screens va tenant setup.
- khi nao nen publish event: role/permission assignments thay doi.
- khi nao nen dung gRPC: authz checks cho internal services.
- du lieu nao khong duoc truy cap truc tiep: `identity_db`.
- logic nao phai de tai service nay: permission matrix, tenant membership checks, API client scopes.

### event-stream-service

- service nay lam gi: nhan raw ticket event, validate, normalize, emit CloudEvents.
- khong duoc lam gi: route business by policy, assign task, call AI.
- boundary: ingest boundary giua external world va internal bus.
- khi nao nen goi REST: inbound webhooks va ingest API.
- khi nao nen publish event: sau khi raw event da luu va outbox commit.
- khi nao nen dung gRPC: hiem khi can, chu yeu cho config lookup neu co.
- du lieu nao khong duoc truy cap truc tiep: `ingest_db`.
- logic nao phai de tai service nay: payload normalization, source adapter mapping, dedupe theo external id.

### ai-brain-service

- service nay lam gi: tra ve structured intelligence, khong side effects business.
- khong duoc lam gi: publish task created, call notify, update workflow state.
- boundary: model inference va AI-specific control.
- khi nao nen goi REST: admin/test endpoints.
- khi nao nen publish event: analytics/logging bat dong bo, khong cho command chain chinh.
- khi nao nen dung gRPC: sync typed inference calls tu orchestrator.
- du lieu nao khong duoc truy cap truc tiep: `ai_db`.
- logic nao phai de tai service nay: prompt templates, model routing, confidence scoring.

### agent-orchestrator-service

- service nay lam gi: dieu phoi step-by-step, keep run state, enforce retry/timeouts.
- khong duoc lam gi: own task lifecycle, own policy source, own authz matrix.
- boundary: orchestration and coordination only.
- khi nao nen goi REST: hieu chinh replay/status admin optional.
- khi nao nen publish event: run state quan trong thay doi hoac triage xong.
- khi nao nen dung gRPC: sync decision tu AI, policy, workflow.
- du lieu nao khong duoc truy cap truc tiep: `orchestrator_db`.
- logic nao phai de tai service nay: run state machine, tool-call orchestration, compensation notes.

### rules-policy-service

- service nay lam gi: decision point cho policy va SLA.
- khong duoc lam gi: trigger side effects thay cho orchestrator/workflow.
- boundary: rules ownership.
- khi nao nen goi REST: admin policy management.
- khi nao nen publish event: audit/analytics cho decision hoac publish policy version.
- khi nao nen dung gRPC: synchronous evaluation requests.
- du lieu nao khong duoc truy cap truc tiep: `policy_db`.
- logic nao phai de tai service nay: deadlines, approval thresholds, allowlist/denylist.

### workflow-service

- service nay lam gi: own cases, tasks, approvals, escalations, timers.
- khong duoc lam gi: infer triage AI, validate auth token, decide policy version.
- boundary: all human-task state and workflow lifecycle.
- khi nao nen goi REST: read models cho dashboard qua gateway.
- khi nao nen publish event: moi state transition quan trong cho notify/audit/realtime.
- khi nao nen dung gRPC: create/update task commands tu orchestrator va gateway facade.
- du lieu nao khong duoc truy cap truc tiep: `workflow_db`.
- logic nao phai de tai service nay: assignment rules after policy decision, approval progression, timer breach handling.

### notification-service

- service nay lam gi: send and track notifications.
- khong duoc lam gi: decide whether an escalation should exist.
- boundary: delivery, template, provider adapters.
- khi nao nen goi REST: preview, test send, admin config.
- khi nao nen publish event: delivery result success/failure.
- khi nao nen dung gRPC: preview/dispatch command neu can sync.
- du lieu nao khong duoc truy cap truc tiep: `notify_db`.
- logic nao phai de tai service nay: provider retry, template rendering, delivery status normalization.

### audit-service

- service nay lam gi: append-only audit repository va query/export.
- khong duoc lam gi: operational reporting aggregator cho moi dashboard metric.
- boundary: auditability va evidence trail.
- khi nao nen goi REST: search va export qua gateway.
- khi nao nen publish event: export-ready hoac compliance hooks optional.
- khi nao nen dung gRPC: typed query/export service-to-service.
- du lieu nao khong duoc truy cap truc tiep: `audit_db`.
- logic nao phai de tai service nay: audit mapping, retention, export filters, correlation search.

### frontend-dashboard

- service nay lam gi: render dashboard va user actions.
- khong duoc lam gi: own business rules, bypass gateway, hold sensitive service credentials.
- boundary: presentation + user intent capture.
- khi nao nen goi REST: query views va command actions qua gateway.
- khi nao nen publish event: khong publish len bus truc tiep.
- khi nao nen dung gRPC: khong dung tu frontend.
- du lieu nao khong duoc truy cap truc tiep: tat ca backend DB.
- logic nao phai de tai service nay: client routing, local UI state, visualization formatting.

## 6. Contracts can chuan bi

### Proto files

| File | Muc dich |
|---|---|
| `proto/common/v1/common.proto` | metadata, tenant context, pagination, errors |
| `proto/common/v1/health.proto` | health/readiness RPC |
| `proto/identity/v1/identity_service.proto` | authz and identity lookup |
| `proto/policy/v1/policy_service.proto` | SLA, routing, action gate |
| `proto/ai/v1/ai_brain_service.proto` | summarize, classify, estimate risk |
| `proto/workflow/v1/workflow_service.proto` | create case/task, approvals, queries |
| `proto/notification/v1/notification_service.proto` | dispatch/test/preview |
| `proto/audit/v1/audit_service.proto` | write/query/export audit |
| `proto/orchestrator/v1/orchestrator_events.proto` | agent run snapshots and replay control |

### REST endpoints cho frontend

| Endpoint | Method | Service facade |
|---|---|---|
| `/api/v1/auth/me` | GET | gateway -> identity |
| `/api/v1/dashboard/summary` | GET | gateway aggregate |
| `/api/v1/cases` | GET | gateway -> workflow |
| `/api/v1/cases/{caseId}` | GET | gateway -> workflow |
| `/api/v1/tasks` | GET | gateway -> workflow |
| `/api/v1/tasks/{taskId}/approve` | POST | gateway -> workflow |
| `/api/v1/audit` | GET | gateway -> audit |
| `/api/v1/tickets/ingest` | POST | gateway -> event-stream |
| `/api/v1/stream` | GET | gateway realtime stream |

### Event names

| Domain | Events |
|---|---|
| Ticket | `sf.ticket.created.v1`, `sf.ticket.updated.v1`, `sf.ticket.comment.added.v1`, `sf.ticket.triaged.v1` |
| Policy | `sf.policy.evaluated.v1`, `sf.policy.version.published.v1` |
| Workflow | `sf.workflow.case.created.v1`, `sf.workflow.task.created.v1`, `sf.workflow.approval.required.v1`, `sf.workflow.escalated.v1`, `sf.workflow.task.completed.v1` |
| Notification | `sf.notification.requested.v1`, `sf.notification.delivered.v1`, `sf.notification.failed.v1` |
| Audit | `sf.audit.recorded.v1` |
| Ops | `sf.orchestrator.failed.v1`, `sf.ingest.dlq.raised.v1` |

### JSON schema can co

| Schema | Muc dich |
|---|---|
| `docs/contracts/schemas/cloudevent-envelope.schema.json` | validate event envelope |
| `ticket-created.schema.json` | normalized ticket payload |
| `ticket-triaged.schema.json` | AI triage result payload |
| `policy-evaluated.schema.json` | SLA/policy decision payload |
| `workflow-task-created.schema.json` | task creation payload |
| `notification-requested.schema.json` | notification command payload |
| `audit-recorded.schema.json` | audit payload shape |

### Correlation id va traceparent

- `correlation_id` duoc tao tai edge hoac ingest boundary, giu nguyen xuyen suot ticket flow.
- `traceparent` va `tracestate` follow W3C Trace Context; duoc propagate qua HTTP headers, gRPC metadata, va event extensions.
- Moi log record phai co `trace_id`, `span_id`, `correlation_id`, `tenant_id`.
- Khi event duoc republish, giu `correlation_id`, tao span moi thay vi tao correlation moi.

### Convention dat ten

| Loai | Convention |
|---|---|
| Repo modules | kebab-case |
| Proto package | `sentinelflow.<domain>.v1` |
| Java package | `com.sentinelflow.<service>` |
| C# namespace | `SentinelFlow.<Service>` |
| Go module | `github.com/sentinelflow/<service>` |
| Python module | `sentinelflow_<service>` hoac `sentinelflow.<service>` |
| Event name | `sf.<domain>.<action>.v1` |
| DB tables | snake_case |
| Env vars | upper snake case |

## 7. DB organization

### Cau truc migration

```text
db/
  identity_db/
    migrations/
      000001_init_schema.sql
      000002_add_rbac_indexes.sql
    seeds/
      seed_dev.sql
      seed_demo.sql
  ingest_db/
    migrations/
    seeds/
  ai_db/
    migrations/
    seeds/
  orchestrator_db/
    migrations/
    seeds/
  policy_db/
    migrations/
    seeds/
  workflow_db/
    migrations/
    seeds/
  notify_db/
    migrations/
    seeds/
  audit_db/
    migrations/
    seeds/
```

### Logical DB va bang chinh

| DB | Owner service | Bang chinh |
|---|---|---|
| `identity_db` | identity-service | tenants, users, roles, permissions, user_roles |
| `ingest_db` | event-stream-service | ingest_sources, ingest_events_raw, outbox_events |
| `ai_db` | ai-brain-service | model_configs, prompt_templates, ticket_inferences |
| `orchestrator_db` | agent-orchestrator-service | agent_runs, agent_steps, processed_events |
| `policy_db` | rules-policy-service | sla_policies, action_policies, policy_evaluations |
| `workflow_db` | workflow-service | cases, tasks, approvals, sla_timers, outbox_events |
| `notify_db` | notification-service | templates, notification_requests, delivery_attempts |
| `audit_db` | audit-service | audit_events, audit_export_jobs |

### Naming convention migration files

- `000001_init_schema.sql`
- `000002_add_<aggregate>.sql`
- `000003_add_<index_or_constraint>.sql`
- Neu can rollback, dung migration tool ho tro versioning, khong rely on manual SQL patching.

### Nguyen tac bat buoc

- Khong join cross-service DB.
- Moi DB co service owner ro rang.
- Shared reporting dung read model hoac event-fed projection, khong query truc tiep.
- Outbox pattern bat buoc o `event-stream-service`, `workflow-service`, bat ky service nao vua commit DB vua publish event.
- Consumer bat buoc co idempotency store (`processed_events`) hoac unique dedupe key.
- Transaction sync chi trong boundary 1 service. Cross-service consistency dung eventual consistency.
- `audit_db` nen partition theo thang; `notify_db` va `ingest_db` nen co retention strategy.

## 8. Infra organization

```text
infra/
  compose/
    docker-compose.yml
  postgres/
    init/
      00-create-logical-dbs.sql
  keycloak/
    realm/
      sentinelflow-realm.json
  nats/
    streams/
      sentinelflow-streams.json
    consumers/
      orchestrator-consumer.json
      workflow-consumer.json
      notification-consumer.json
      audit-consumer.json
  observability/
    otel-collector/
      config.yaml
    prometheus/
      prometheus.yml
    grafana/
      provisioning/
        datasources/
        dashboards/
      dashboards/
  env/
    .env.example
    gateway.env
    identity.env
    event-stream.env
    ai-brain.env
    orchestrator.env
    policy.env
    workflow.env
    notification.env
    audit.env
    frontend.env
  seeds/
    events/
      ticket-created.json
      ticket-updated.json
  scripts/
    bootstrap-local.ps1
    create-nats-streams.ps1
    seed-demo-events.ps1
```

### Notes

- Docker Compose truoc mat dung de chay infra va dev shells, chua nhat thiet build full services ngay.
- `postgres/init` tao 8 logical DB va service users rieng.
- `keycloak/realm` giu realm export de local boot nhanh.
- `nats/streams` va `nats/consumers` giu declarative config cho stream/durable consumer.
- `observability` tach rieng de mo rong sang Loki/Tempo sau.
- `env` giu sample env per service, khong commit secrets that.

## 9. Build order

### Thu tu build de demo som nhat

| Thu tu | Viec | Ly do |
|---|---|---|
| 1 | Chot proto `common`, `ai`, `policy`, `workflow`, `identity` | Khoa service boundaries truoc khi code |
| 2 | Dung infra local: Postgres, NATS, Keycloak, OTel stack | Tao nen tang chay end-to-end |
| 3 | Scaffold `event-stream-service` | Tao entrypoint bus cho demo |
| 4 | Scaffold `agent-orchestrator-service` | Trung tam flow xu ly ticket |
| 5 | Scaffold `ai-brain-service` voi mock deterministic | Tao triage output nhanh ma khong phu thuoc model that |
| 6 | Scaffold `rules-policy-service` voi 1 policy set MVP | Enable policy gate bat buoc |
| 7 | Scaffold `workflow-service` | Tao case/task/escalation ket qua huu hinh |
| 8 | Scaffold `gateway-service` | Expose API cho frontend/demo |
| 9 | Scaffold `frontend-dashboard` | Demo UI som nhat |
| 10 | Them `notification-service` mock | Hoan thien luong notify |
| 11 | Them `audit-service` | Day du compliance va timeline |
| 12 | Hardening `identity-service` | Lam authz dung chuan sau khi flow co demo |

### Service nen mock truoc

| Service | Mock chien luoc |
|---|---|
| `ai-brain-service` | deterministic JSON response theo priority keywords |
| `identity-service` | hard-coded tenant + roles o dev profile |
| `notification-service` | log-only provider |
| `audit-service` | write-to-console or simple table insert |

### Service can DB truoc

| Service | Muc do can DB som |
|---|---|
| `event-stream-service` | Cao, vi outbox + raw ingest |
| `agent-orchestrator-service` | Cao, vi run state + dedupe |
| `workflow-service` | Cao, vi cases/tasks la demo output chinh |
| `rules-policy-service` | Trung binh, co the seed 1 bo policy |
| `identity-service` | Trung binh, co the mock profile dau tien |
| `notification-service` | Trung binh |
| `audit-service` | Trung binh |
| `ai-brain-service` | Thap cho MVP neu log memory |

### Service chi can scaffold luc dau

- `identity-service`
- `audit-service`
- `notification-service`

### Danh sach service uu tien code truoc

1. `event-stream-service`
2. `agent-orchestrator-service`
3. `ai-brain-service`
4. `rules-policy-service`
5. `workflow-service`
6. `gateway-service`
7. `frontend-dashboard`
8. `notification-service`
9. `audit-service`
10. `identity-service`

### Danh sach file nen tao dau tien

1. `proto/common/v1/common.proto`
2. `proto/ai/v1/ai_brain_service.proto`
3. `proto/policy/v1/policy_service.proto`
4. `proto/workflow/v1/workflow_service.proto`
5. `proto/identity/v1/identity_service.proto`
6. `infra/postgres/init/00-create-logical-dbs.sql`
7. `db/ingest_db/migrations/000001_init_schema.sql`
8. `db/orchestrator_db/migrations/000001_init_schema.sql`
9. `db/workflow_db/migrations/000001_init_schema.sql`
10. `services/event-stream-service/go.mod`
11. `services/agent-orchestrator-service/SentinelFlow.AgentOrchestrator.sln`
12. `services/ai-brain-service/pyproject.toml`
13. `services/workflow-service/SentinelFlow.Workflow.sln`
14. `services/gateway-service/go.mod`
15. `web/frontend-dashboard/package.json`

### Prompt tiep theo nen dung

1. `Sinh code scaffold cho proto/common, proto/ai, proto/policy, proto/workflow, proto/identity theo conventions trong repo.`
2. `Sinh docker init SQL va migration 000001 cho ingest_db, orchestrator_db, workflow_db.`
3. `Scaffold event-stream-service bang Go gom health check, config, ingest REST, outbox worker, JetStream publisher.`
4. `Scaffold agent-orchestrator-service bang C# gom consumer JetStream, run state, gRPC clients toi ai-brain/policy/workflow.`
5. `Scaffold ai-brain-service bang Python FastAPI + gRPC voi mock deterministic summarize/classify endpoint.`
6. `Scaffold rules-policy-service bang Java Spring Boot voi EvaluateSla va EvaluateActionPolicy.`
7. `Scaffold workflow-service bang C# voi CreateCase, CreateTask, outbox va list API.`
8. `Scaffold gateway-service bang Go voi auth middleware, dashboard routes va workflow proxy.`
9. `Scaffold frontend-dashboard bang React + Tailwind cho dashboard, case list, audit panel.`
