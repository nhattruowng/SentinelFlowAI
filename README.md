# SentinelFlow AI

SentinelFlow AI la mono-repo cho nen tang multi-agent AI theo kien truc microservice, event-driven, phuc vu bai toan AI Support + SLA Control.

## Tong quan he thong

Muc tieu cua he thong la xu ly luong support ticket theo chuoi:

`ticket event -> AI triage -> policy/SLA evaluation -> workflow escalation -> notification -> audit -> dashboard`

He thong duoc chia thanh 3 nhom:

- `Control Plane`: quan ly identity, policy, audit va governance
- `Execution Plane`: ingest event, dieu phoi agent, AI inference, workflow, notification
- `Edge/UI`: gateway va frontend dashboard

Nguyen tac kien truc:

- database per service
- frontend chi goi qua gateway
- internal service contracts uu tien gRPC + Protobuf
- async communication qua NATS JetStream
- outbox pattern cho DB transaction -> event publish
- idempotency bat buoc o consumer
- audit trail bat buoc cho action quan trong
- policy gate bat buoc truoc action rui ro

## Cong nghe dang su dung

### Theo layer

| Layer | Cong nghe |
|---|---|
| Frontend | React JS, TailwindCSS |
| Gateway | Go |
| Event / Notification | Go |
| Identity / Policy / Audit | Java Spring Boot |
| Orchestrator / Workflow | C# ASP.NET Core |
| AI Brain | Python |
| Database | PostgreSQL |
| Cache | Redis |
| Message Broker | NATS JetStream |
| Authn / OIDC | Keycloak |
| Internal Communication | gRPC + Protobuf |
| External Communication | REST |
| Observability | OpenTelemetry, Prometheus, Grafana |
| Containerization | Docker, Docker Compose |

### Theo service

| Service | Vai tro | Stack |
|---|---|---|
| `gateway-service` | edge entrypoint, auth middleware, REST facade, realtime fan-out | Go |
| `identity-service` | tenant, RBAC, authz checks | Java |
| `event-stream-service` | ticket ingest, normalization, publish event | Go |
| `ai-brain-service` | summarize, classify, risk hints, model routing | Python |
| `agent-orchestrator-service` | consume events, call AI/policy/workflow, track run state | C# |
| `rules-policy-service` | SLA evaluation, action gate, approval threshold | Java |
| `workflow-service` | case, task, approval, escalation, timers | C# |
| `notification-service` | email, Slack, webhook delivery | Go |
| `audit-service` | append-only audit trail, export, timeline query | Java |
| `frontend-dashboard` | dashboard, queue, audit explorer, approvals | React |

## Kien truc tong the

### Control Plane

- `identity-service`
- `rules-policy-service`
- `audit-service`

Vai tro:

- authz va tenant boundary
- policy-as-decision point
- auditability va compliance

### Execution Plane

- `event-stream-service`
- `agent-orchestrator-service`
- `ai-brain-service`
- `workflow-service`
- `notification-service`

Vai tro:

- nhan event tu external systems
- triage bang AI
- evaluate policy
- tao escalation va workflow
- gui notification

### Edge/UI

- `gateway-service`
- `frontend-dashboard`

Vai tro:

- entrypoint duy nhat cho frontend
- expose REST cho web app
- auth + routing + realtime

## Cach cac service giao tiep

| Giao tiep | Muc dich |
|---|---|
| REST | frontend va external integrations |
| gRPC | internal sync request/response giua services |
| NATS JetStream | async event-driven workflow va fan-out |

Quy uoc giao tiep:

- frontend -> gateway qua REST
- gateway -> internal services qua gRPC hoac HTTP noi bo
- event-stream -> NATS JetStream
- orchestrator/workflow/notification/audit consume hoac publish events qua JetStream
- correlation id va traceparent duoc propagate xuyen suot request va event

## Cau truc mono-repo

```text
SentinelFlowAI/
  README.md
  Makefile
  .gitignore
  buf.yaml
  buf.gen.yaml
  docs/
  proto/
  gen/
  services/
  web/
  db/
  infra/
  scripts/
```

### Y nghia tung thu muc

| Thu muc | Noi dung |
|---|---|
| `docs/` | architecture, blueprint, contracts, diagrams, runbooks |
| `proto/` | protobuf contracts versioned theo domain |
| `gen/` | generated code cho Go, Java, C#, Python |
| `services/` | backend services |
| `web/` | frontend dashboard |
| `db/` | migrations va seeds cho 8 logical databases |
| `infra/` | docker compose, postgres init, keycloak, nats, observability, env |
| `scripts/` | helper scripts nhu generate proto |

## Chi tiet thu muc chinh

### `docs/`

- [blueprint tong the](/D:/SentinelFlowAI/docs/blueprints/sentinelflow-implementation-blueprint.md)
- [contracts guide](/D:/SentinelFlowAI/docs/contracts/README.md)
- [architecture diagram source](/D:/SentinelFlowAI/docs/diagrams/mvp-architecture.mmd)

### `proto/`

Proto duoc tach theo domain:

- `common/v1`
- `eventing/v1`
- `identity/v1`
- `policy/v1`
- `ai/v1`
- `workflow/v1`
- `notification/v1`
- `audit/v1`
- `orchestrator/v1`

Huong dan: [proto/README.md](/D:/SentinelFlowAI/proto/README.md)

### `gen/`

Code generated tu `buf generate` cho:

- `gen/go`
- `gen/java`
- `gen/csharp`
- `gen/python`

### `services/`

```text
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
```

### `web/`

```text
web/
  frontend-dashboard/
```

### `db/`

8 logical DB:

- `identity_db`
- `ingest_db`
- `ai_db`
- `orchestrator_db`
- `policy_db`
- `workflow_db`
- `notify_db`
- `audit_db`

Huong dan: [db/README.md](/D:/SentinelFlowAI/db/README.md)

### `infra/`

```text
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
```

## Trang thai repo hien tai

Repo hien tai da co:

- mono-repo tree scaffold day du
- README cho tung service
- proto contracts cho cac domain chinh
- generated code cho Go, Java, C#, Python
- `gateway-service` source skeleton build duoc
- migrations SQL `000001_init_schema.sql` cho 8 DB
- Dockerfile cho tung service va frontend
- infra compose cho Postgres, Redis, NATS, Keycloak, OTel, Prometheus, Grafana

Chua hoan tat:

- source implementation day du cho tat ca services
- gRPC server/client wiring that cho tat ca stack
- migration runner va seed runner tong hop
- compose chay full 10 service end-to-end

## Tai lieu va file quan trong

- Root blueprint: [sentinelflow-implementation-blueprint.md](/D:/SentinelFlowAI/docs/blueprints/sentinelflow-implementation-blueprint.md)
- Infra compose: [docker-compose.yml](/D:/SentinelFlowAI/infra/compose/docker-compose.yml)
- Proto guide: [proto/README.md](/D:/SentinelFlowAI/proto/README.md)
- DB guide: [db/README.md](/D:/SentinelFlowAI/db/README.md)
- Gateway source skeleton: [main.go](/D:/SentinelFlowAI/services/gateway-service/cmd/server/main.go)

## Cach generate contracts

PowerShell:

```powershell
./scripts/generate-proto.ps1
./scripts/generate-proto.ps1 -Clean
```

Shell:

```sh
./scripts/generate-proto.sh
./scripts/generate-proto.sh --clean
```

## Local dev flow de xuat

1. Khoi dong infra bang Docker Compose.
2. Generate proto code.
3. Apply migrations cho cac DB can thiet.
4. Scaffold va code `event-stream-service`, `agent-orchestrator-service`, `workflow-service`.
5. Ket noi `gateway-service` vao gRPC clients that.
6. Scaffold frontend dashboard.

## Thu tu service nen code tiep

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

## Quick links README tung service

- [gateway-service](/D:/SentinelFlowAI/services/gateway-service/README.md)
- [identity-service](/D:/SentinelFlowAI/services/identity-service/README.md)
- [event-stream-service](/D:/SentinelFlowAI/services/event-stream-service/README.md)
- [ai-brain-service](/D:/SentinelFlowAI/services/ai-brain-service/README.md)
- [agent-orchestrator-service](/D:/SentinelFlowAI/services/agent-orchestrator-service/README.md)
- [rules-policy-service](/D:/SentinelFlowAI/services/rules-policy-service/README.md)
- [workflow-service](/D:/SentinelFlowAI/services/workflow-service/README.md)
- [notification-service](/D:/SentinelFlowAI/services/notification-service/README.md)
- [audit-service](/D:/SentinelFlowAI/services/audit-service/README.md)
- [frontend-dashboard](/D:/SentinelFlowAI/web/frontend-dashboard/README.md)
