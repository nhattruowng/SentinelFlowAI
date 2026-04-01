# SentinelFlow AI MVP: Bộ deliverable kỹ thuật để triển khai AI Support + SLA Control

## Executive Summary

MVP **AI Support + SLA Control** được đóng gói thành một hệ thống **event‑driven** (ticket → agent triage → policy/SLA → workflow escalation → notification → audit) với ranh giới microservice rõ ràng giữa **control plane** (IAM/policy/audit) và **execution plane** (ingest/orchestrate/act). Kiến trúc bám các chuẩn/nguồn “primary” để đảm bảo team có thể triển khai nghiêm túc, có governance và observability:

- Mọi message trên bus dùng **CloudEvents 1.0** (structured JSON), tận dụng core attributes bắt buộc và extension attributes để mang theo tenant/correlation/trace context. citeturn0search2turn0search10turn4search24  
- Chọn **NATS JetStream** cho MVP local/dev vì JetStream cung cấp **persistence + replay**, và consumer có thể cấu hình **at‑least‑once** với cơ chế ack/redelivery; đồng thời có **advisory** khi chạm `max_deliver` để triển khai DLQ thực dụng. citeturn2search33turn4search13turn2search1turn4search5  
- Với trade‑off Kafka, Kafka có bảo đảm **ordering theo partition** và cấu hình **retention theo topic** rất rõ, phù hợp khi quy mô tăng; tuy vậy vận hành nặng hơn cho MVP local. citeturn2search0turn0search2  
- Nội bộ service‑to‑service dùng **gRPC + Protobuf** để hợp đồng chặt/đa ngôn ngữ; frontend dùng REST qua API gateway. citeturn1search4turn1search0turn1search8  
- Workflow/SLA timers: MVP khuyến nghị **custom workflow state machine** (DB‑backed) để giảm phụ thuộc infra; interface được thiết kế “Temporal‑ready” để chuyển sang **Durable Execution** khi bước sang giai đoạn hardening/scale. Temporal định nghĩa durable execution là “crash‑proof execution” và có primitives retries/timeouts phù hợp workflow dài. citeturn2search2turn2search6turn2search26  
- Postgres dùng **partitioning** cho audit/log lớn (range partitions theo thời gian) và index strategy theo tenant + time. citeturn1search1  
- Authn/OIDC dùng Keycloak (có thể mock local); Keycloak cung cấp quản trị client/flow OIDC qua admin console. citeturn1search3turn1search39  
- Policy decision có thể tách bằng OPA (optional), OPA cung cấp policy‑as‑code (Rego) và API để query quyết định. citeturn2search11turn2search3turn3search32  
- Security cho agentic AI bám rủi ro trong OWASP Top 10 for LLM Apps (prompt injection, insecure output handling, model DoS, excessive agency, …). citeturn3search0turn3search4  
- Khung governance bám entity["organization","National Institute of Standards and Technology","us standards agency"] AI RMF 1.0 và entity["organization","International Organization for Standardization","iso standards body"] ISO/IEC 42001 để định nghĩa trách nhiệm, kiểm soát rủi ro, auditability. citeturn3search1turn3search8turn3search2  

Báo cáo này cung cấp trọn bộ deliverable theo đúng yêu cầu engineering steps: sơ đồ 1 trang, thiết kế topics + JSON Schema, full PostgreSQL DDL (8 DB), proto gRPC + REST surface cho frontend, mono‑repo layout + tooling, docker‑compose runnable cho infra + seed demo, và roadmap 3 tháng (person‑weeks).

## Giả định và quyết định kỹ thuật

### Giả định mặc định

Các giả định sau dùng để khóa thiết kế partitioning/retention và sizing MVP (nếu sau này khác, cần điều chỉnh theo thực tế quan sát):

| Tham số | Giá trị mặc định | Ghi chú |
|---|---:|---|
| Throughput tổng | 200 events/s | tổng tất cả topics |
| Số tenants | 50 | multi‑tenant |
| Tickets/ngày/tenant | 500 | trung bình |
| Kích thước CloudEvent | ≤ 64 KB | payload ticket text có thể lớn; nếu vượt, lưu object store và gửi pointer |
| SLA MVP | “First response” theo priority | ví dụ P1=15m, P2=1h, P3=4h (giả định) |
| Tracing | W3C Trace Context + OpenTelemetry propagation | HTTP/gRPC + event extensions citeturn0search23turn0search3 |

### Quyết định bus cho MVP

**Khuyến nghị cuối cho MVP: NATS JetStream.** Lý do: JetStream là persistence engine tích hợp, hỗ trợ lưu trữ + replay, và consumer có thể at‑least‑once với ack/redelivery; khi hit `max_deliver` sẽ phát advisory để triển khai DLQ. citeturn2search33turn4search13turn2search1turn4search5  

So sánh ngắn (để định hướng dùng Kafka khi scale):

| Tiêu chí | Kafka | NATS JetStream |
|---|---|---|
| Ordering | Ordering **trong 1 partition** (key‑based) citeturn2search0 | Không “partition concept”; ordering theo stream sequence (phụ thuộc arrival), cần idempotency + per‑ticket serialization ở consumer (thiết kế ứng dụng) |
| Retention | Per‑topic retention config rõ ràng citeturn0search2 | Stream giới hạn theo `MaxAge/MaxMsgs/MaxBytes…` citeturn0search3turn0search7 |
| Delivery | at‑least‑once là phổ biến; EOS cần transactions/streams pipeline phức tạp citeturn4search18 | at‑least‑once với ack/redelivery; advisory khi max deliveries citeturn2search1turn4search5 |
| Ops cho MVP local | nặng hơn (cluster, tools, concepts) | nhẹ hơn cho local/dev; hợp demo nhanh citeturn2search33 |

### Quyết định giao tiếp nội bộ và frontend

- **Nội bộ**: gRPC + Protobuf để hợp đồng chặt, codegen đa ngôn ngữ (Go/Java/C#/Python). citeturn1search4turn1search8turn1search0  
- **Frontend**: REST endpoints qua gateway để hợp UI tooling, caching, và dễ debug. (Đây là quyết định triển khai, không phải claim chuẩn.)

### Quyết định workflow engine

- **MVP**: workflow state machine trong `workflow-service` (Postgres + background scheduler) để giảm infra.  
- **Scale/hardening**: chuyển sang Temporal nếu cần durable execution, retries/timeouts chuẩn hóa cho workflow dài, giảm code xử lý failure. citeturn2search2turn2search6turn2search10  

### Quyết định CloudEvents envelope + tracing extensions

CloudEvents yêu cầu core attributes bắt buộc và cho phép extension attributes; structured JSON format được định nghĩa chính thức trong spec. citeturn0search2turn0search10turn4search24  
Traces dùng W3C Trace Context (headers `traceparent/tracestate`) và OpenTelemetry context propagation để nối trace xuyên services. citeturn0search23turn0search3turn0search7  

## Kiến trúc tổng thể MVP

### Danh sách service MVP và ranh giới plane

| Service | Ngôn ngữ | Plane | Trách nhiệm | DB sở hữu |
|---|---|---|---|---|
| frontend-dashboard | React | UI | dashboard case/task, audit timeline, realtime updates | — |
| gateway-service | Go | Edge | REST facade cho FE, routing, rate limit, WS/SSE hub | (optional) Redis |
| identity-service | Java | Control | tenant/RBAC mapping, authz check cho gateway | `identity_db` |
| rules-policy-service | Java | Control | SLA policy + action policy + approval thresholds | `policy_db` |
| audit-service | Java | Control | append-only audit log + query/export | `audit_db` |
| event-stream-service | Go | Execution | ingest ticket event (HTTP/webhook), normalize → publish CloudEvents | `ingest_db` |
| agent-orchestrator-service | C# | Execution | điều phối agent run, gọi AI/policy/workflow, idempotency, retry | `orchestrator_db` |
| ai-brain-service | Python | Execution | summarize/classify, risk hints, prompt/tool routing | `ai_db` |
| workflow-service | C# | Execution | case/task state machine, SLA timers, approvals, outbox publish | `workflow_db` |
| notification-service | Go | Execution | gửi Slack/email/push, retry, templates | `notify_db` |

### Sơ đồ kiến trúc 1 trang (mermaid)

```mermaid
flowchart LR
  classDef control fill:#E8F3FF,stroke:#1E88E5,stroke-width:1px;
  classDef exec fill:#E8FFE8,stroke:#43A047,stroke-width:1px;
  classDef edge fill:#FFF3E0,stroke:#FB8C00,stroke-width:1px;
  classDef store fill:#F3E5F5,stroke:#8E24AA,stroke-width:1px;

  subgraph UI["UI"]
    FE["Frontend Dashboard\n(React)"]:::edge
  end

  subgraph EDGE["Edge / Entry"]
    GW["gateway-service\n(Go)"]:::edge
  end

  subgraph CTRL["Control plane"]
    ID["identity-service\n(Java)"]:::control
    POL["rules-policy-service\n(Java)"]:::control
    AUD["audit-service\n(Java)"]:::control
    OPA["OPA (optional)\nPolicy-as-code"]:::control
    KC["Keycloak (optional)\nOIDC/SSO"]:::control
  end

  subgraph EXE["Execution plane"]
    ES["event-stream-service\n(Go)"]:::exec
    ORCH["agent-orchestrator-service\n(C#)"]:::exec
    AI["ai-brain-service\n(Python)"]:::exec
    WF["workflow-service\n(C#)"]:::exec
    NOTI["notification-service\n(Go)"]:::exec
  end

  BUS["NATS JetStream\n(event bus)"]:::edge

  subgraph DATA["Data stores (PostgreSQL / Redis / optional vector)"]
    PG["PostgreSQL\n8 logical DBs"]:::store
    RED["Redis (optional)\nrate-limit/cache"]:::store
    VDB["Vector DB (optional)\npgvector/Qdrant"]:::store
  end

  FE -->|HTTPS| GW
  GW -->|OIDC/JWT| KC
  GW -->|AuthZ check (gRPC)| ID
  GW -->|REST/WebSocket| WF
  GW -->|REST| AUD

  GW -->|POST /ingest| ES
  ES -->|publish CloudEvents| BUS
  ORCH <-->|consume/publish| BUS
  WF <-->|consume/publish| BUS
  NOTI <-->|consume/publish| BUS
  AUD <-->|consume| BUS

  ORCH -->|gRPC| AI
  ORCH -->|gRPC| POL
  POL -->|policy decisions| OPA

  ID --> PG
  POL --> PG
  AUD --> PG
  ES --> PG
  ORCH --> PG
  AI --> PG
  WF --> PG
  NOTI --> PG
  GW --> RED
  AI --> VDB
```

### Link SVG/PNG và cách render

Trong mono‑repo, lưu source diagram: `docs/diagrams/mvp-architecture.mmd` và render ra:

- SVG: `docs/diagrams/mvp-architecture.svg`  
- PNG: `docs/diagrams/mvp-architecture.png`

Render local bằng Mermaid CLI (khuyến nghị cho engineering):

```bash
# Render SVG/PNG từ file .mmd
npx -y @mermaid-js/mermaid-cli mmdc -i docs/diagrams/mvp-architecture.mmd -o docs/diagrams/mvp-architecture.svg
npx -y @mermaid-js/mermaid-cli mmdc -i docs/diagrams/mvp-architecture.mmd -o docs/diagrams/mvp-architecture.png
```

CloudEvents định nghĩa cấu trúc metadata event chuẩn hóa, giúp interoperability giữa producer/consumer. citeturn4search20turn0search10  

## Thiết kế event flow theo CloudEvents

### Quy ước CloudEvents cho SentinelFlow

- Structured JSON CloudEvent (body là CloudEvent) theo JSON format spec. citeturn0search10  
- Core attributes bắt buộc: `specversion`, `id`, `source`, `type`. citeturn0search2turn4search0  
- Extension attributes đề xuất:
  - `tenantid` (uuid)
  - `correlationid` (uuid)
  - `traceparent`, `tracestate` để nối distributed tracing theo W3C Trace Context (phù hợp OpenTelemetry context propagation). citeturn0search23turn0search3turn0search7  

### Sơ đồ event sequence (mermaid)

```mermaid
sequenceDiagram
  autonumber
  participant FE as Frontend (React)
  participant GW as API Gateway (Go)
  participant ES as Event Stream (Go)
  participant BUS as NATS JetStream
  participant ORCH as Agent Orchestrator (C#)
  participant AI as AI Brain (Python)
  participant POL as Rules/Policy (Java)
  participant WF as Workflow (C#)
  participant NOTI as Notification (Go)
  participant AUD as Audit (Java)

  FE->>GW: POST /api/v1/ingest/tickets (sample)
  GW->>ES: forward request
  ES->>BUS: Publish CloudEvent sf.ticket.created.v1
  par consumers
    BUS-->>ORCH: deliver ticket.created
    BUS-->>AUD: deliver ticket.created
  end
  ORCH->>AI: gRPC SummarizeAndClassifyTicket
  AI-->>ORCH: category, urgency, summary, suggested_actions
  ORCH->>POL: gRPC EvaluateSla + ActionPolicy
  POL-->>ORCH: sla_deadline, risk_level, approval_required
  ORCH->>WF: gRPC CreateCase/CreateTask (escalation)
  WF->>BUS: Publish sf.workflow.task.created.v1
  par consumers
    BUS-->>NOTI: deliver workflow.task.created
    BUS-->>AUD: deliver workflow.task.created
  end
  NOTI->>BUS: Publish sf.notification.delivered.v1 (or failed)
  BUS-->>AUD: deliver notification event
  FE-->>GW: WebSocket/SSE subscribe updates
  GW-->>FE: push task + audit timeline updates
```

### Topic/subject list cho MVP

Quy ước: `sf.<domain>.<event>.v1` (NATS subject hoặc Kafka topic). `type` trong CloudEvent nên trùng theo namespace nội bộ (ví dụ `sf.ticket.created.v1`).

| Topic/Subject | Producer | Consumers chính | Ordering yêu cầu | Retention khuyến nghị | Key/partition concept | Ghi chú DLQ |
|---|---|---|---|---:|---|---|
| `sf.ticket.created.v1` | event-stream | orchestrator, audit | theo `(tenantid,ticket_id)` | 7 ngày | Kafka: partition key=`tenantid|ticket_id` (ordering trong partition) citeturn2search0 | JetStream: `max_deliver` + advisory |
| `sf.ticket.updated.v1` | event-stream | orchestrator, audit | theo ticket | 7 ngày | tương tự | tương tự |
| `sf.agent.run.started.v1` | orchestrator | audit | theo `run_id` | 7 ngày | Kafka key=`run_id` | |
| `sf.agent.run.completed.v1` | orchestrator | workflow, audit | theo `run_id` | 7 ngày | Kafka key=`run_id` | |
| `sf.policy.evaluated.v1` | rules-policy | orchestrator, audit | không critical | 7 ngày | Kafka key=`eval_id` | |
| `sf.workflow.case.created.v1` | workflow | gateway(realtime), audit | theo `case_id` | 14 ngày | Kafka key=`case_id` | |
| `sf.workflow.task.created.v1` | workflow | notification, audit | theo `task_id` | 14 ngày | Kafka key=`task_id` | |
| `sf.workflow.task.updated.v1` | workflow | notification(optional), audit | theo `task_id` | 14 ngày | Kafka key=`task_id` | |
| `sf.notification.requested.v1` | workflow/orchestrator | notification, audit | theo `req_id` | 7 ngày | Kafka key=`req_id` | |
| `sf.notification.delivered.v1` | notification | audit | không critical | 7 ngày | Kafka key=`attempt_id` | |
| `sf.dlq.v1` | dlq-forwarder/app | ops tools | không | 14 ngày | key=`original_event_id` | DLQ stream/topic riêng |

Retention guidance dựa trên khả năng cấu hình retention của Kafka theo topic và JetStream theo stream limits (MaxAge/MaxMsgs/MaxBytes). citeturn0search2turn0search3turn0search7  

### DLQ strategy cho NATS JetStream (khuyến nghị MVP)

JetStream consumer có thể cấu hình redelivery khi message unacked/nacked; khi message vượt `max_deliver`, JetStream phát advisory. citeturn2search1turn2search13  
NATS docs mô tả rõ có advisory subject `$JS.EVENT.ADVISORY.CONSUMER.MAX_DELIVERIES.<STREAM>.<CONSUMER>` và có thể dùng sequence number để retrieve message rồi publish sang DLQ. citeturn4search5turn4search1  

**Thiết kế đề xuất**:
- Mỗi domain stream có 1 consumer pull‑based cho mỗi service (để scale ngang).  
- `max_deliver=5` (MVP), `ack_wait=30s` (tuỳ handler).  
- Một `dlq-forwarder` subscribe `$JS.EVENT.ADVISORY.CONSUMER.MAX_DELIVERIES.>` → lấy message theo `stream_seq` → publish `sf.dlq.v1` với payload chứa original event + metadata lỗi.

### Kafka vs NATS cho từng topic (bảng ngắn)

| Topic | Kafka | NATS JetStream | Khuyến nghị MVP |
|---|---|---|---|
| ticket.* | ordering theo partition key; retention theo topic citeturn2search0turn0search2 | stream retention theo MaxAge; at‑least‑once + ack/redelivery citeturn0search3turn2search1 | NATS |
| agent.* | phù hợp khi analytics/streaming cần scale/EOS (nặng MVP) citeturn4search18 | nhẹ; replay đủ cho debug | NATS |
| workflow.* | Kafka tốt nếu cần nhiều consumer groups và historical replay dài | JetStream đủ cho MVP; giữ source‑of‑truth ở workflow_db | NATS |
| notification.* | Kafka ok; thường không cần ordering mạnh | JetStream ok; retry bằng consumer ack | NATS |
| dlq | topic riêng | stream riêng + advisory | NATS |

### JSON Schema (CloudEvents + data schema theo topic)

Thiết kế schema theo mô hình: `cloudevent.v1.schema.json` (base) và mỗi topic schema “đóng” `type` + `data`.

#### Base schema: `schemas/cloudevent.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/cloudevent.v1.schema.json",
  "title": "CloudEvent v1.0 (Structured JSON)",
  "type": "object",
  "required": ["specversion", "id", "source", "type"],
  "properties": {
    "specversion": { "type": "string", "const": "1.0" },
    "id": { "type": "string", "minLength": 1 },
    "source": { "type": "string", "minLength": 1 },
    "type": { "type": "string", "minLength": 1 },
    "time": { "type": "string", "format": "date-time" },
    "subject": { "type": "string" },
    "datacontenttype": { "type": "string" },
    "dataschema": { "type": "string" },
    "data": {},
    "tenantid": { "type": "string", "format": "uuid" },
    "correlationid": { "type": "string", "format": "uuid" },
    "traceparent": { "type": "string" },
    "tracestate": { "type": "string" }
  },
  "additionalProperties": true
}
```

CloudEvents cho phép extension attributes và primer khuyến nghị metadata phục vụ routing/processing nên là extension, còn dữ liệu nghiệp vụ đặt trong `data`. citeturn4search24turn0search2  

#### `schemas/sf.ticket.created.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.ticket.created.v1.schema.json",
  "title": "sf.ticket.created.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.ticket.created.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["ticket_id", "channel", "created_at", "text"],
          "properties": {
            "ticket_id": { "type": "string", "minLength": 1 },
            "external_ticket_id": { "type": "string" },
            "channel": { "type": "string", "enum": ["email", "chat", "web", "phone", "api"] },
            "customer_tier": { "type": "string", "enum": ["standard", "gold", "platinum"] },
            "priority_hint": { "type": "string", "enum": ["unknown", "p1", "p2", "p3"] },
            "created_at": { "type": "string", "format": "date-time" },
            "text": { "type": "string", "minLength": 1 },
            "attachments": {
              "type": "array",
              "items": {
                "type": "object",
                "required": ["name", "content_type", "ref"],
                "properties": {
                  "name": { "type": "string" },
                  "content_type": { "type": "string" },
                  "ref": { "type": "string" }
                }
              },
              "default": []
            }
          },
          "additionalProperties": false
        }
      }
    }
  ]
}
```

#### `schemas/sf.agent.run.completed.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.agent.run.completed.v1.schema.json",
  "title": "sf.agent.run.completed.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.agent.run.completed.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["run_id", "ticket_id", "category", "urgency", "summary", "suggested_actions"],
          "properties": {
            "run_id": { "type": "string", "format": "uuid" },
            "ticket_id": { "type": "string" },
            "category": { "type": "string" },
            "urgency": { "type": "string", "enum": ["low", "medium", "high"] },
            "risk_level": { "type": "string", "enum": ["low", "medium", "high"] },
            "summary": { "type": "string" },
            "suggested_actions": {
              "type": "array",
              "items": {
                "type": "object",
                "required": ["action_type", "confidence"],
                "properties": {
                  "action_type": { "type": "string", "enum": ["reply_draft", "escalate", "request_info", "route_to_team"] },
                  "confidence": { "type": "number", "minimum": 0, "maximum": 1 },
                  "payload": { "type": "object" }
                }
              }
            },
            "llm_trace": { "type": "object" }
          },
          "additionalProperties": false
        }
      }
    }
  ]
}
```

#### `schemas/sf.policy.evaluated.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.policy.evaluated.v1.schema.json",
  "title": "sf.policy.evaluated.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.policy.evaluated.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["eval_id", "run_id", "ticket_id", "sla_deadline", "approval_required"],
          "properties": {
            "eval_id": { "type": "string", "format": "uuid" },
            "run_id": { "type": "string", "format": "uuid" },
            "ticket_id": { "type": "string" },
            "sla_metric": { "type": "string", "enum": ["first_response"] },
            "sla_deadline": { "type": "string", "format": "date-time" },
            "risk_of_breach": { "type": "number", "minimum": 0, "maximum": 1 },
            "approval_required": { "type": "boolean" },
            "required_roles": { "type": "array", "items": { "type": "string" }, "default": [] },
            "policy_version": { "type": "string" }
          },
          "additionalProperties": false
        }
      }
    }
  ]
}
```

#### `schemas/sf.workflow.task.created.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.workflow.task.created.v1.schema.json",
  "title": "sf.workflow.task.created.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.workflow.task.created.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["case_id", "task_id", "task_type", "status", "due_at"],
          "properties": {
            "case_id": { "type": "string", "format": "uuid" },
            "task_id": { "type": "string", "format": "uuid" },
            "task_type": { "type": "string", "enum": ["triage", "escalation", "approval"] },
            "status": { "type": "string", "enum": ["open", "in_progress", "waiting_approval", "done", "canceled"] },
            "assignee_user_id": { "type": "string", "format": "uuid" },
            "due_at": { "type": "string", "format": "date-time" },
            "title": { "type": "string" }
          },
          "additionalProperties": false
        }
      }
    }
  ]
}
```

#### `schemas/sf.notification.delivered.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.notification.delivered.v1.schema.json",
  "title": "sf.notification.delivered.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.notification.delivered.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["req_id", "attempt_id", "status", "delivered_at"],
          "properties": {
            "req_id": { "type": "string", "format": "uuid" },
            "attempt_id": { "type": "string", "format": "uuid" },
            "channel": { "type": "string", "enum": ["email", "slack", "websocket"] },
            "status": { "type": "string", "enum": ["delivered", "failed"] },
            "provider_message_id": { "type": "string" },
            "error": { "type": "string" },
            "delivered_at": { "type": "string", "format": "date-time" }
          },
          "additionalProperties": false
        }
      }
    }
  ]
}
```

#### `schemas/sf.dlq.v1.schema.json`

```json
{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "$id": "schemas/sf.dlq.v1.schema.json",
  "title": "sf.dlq.v1",
  "allOf": [
    { "$ref": "schemas/cloudevent.v1.schema.json" },
    {
      "properties": {
        "type": { "const": "sf.dlq.v1" },
        "datacontenttype": { "const": "application/json" },
        "data": {
          "type": "object",
          "required": ["original_subject", "original_event", "reason", "failed_at"],
          "properties": {
            "original_subject": { "type": "string" },
            "original_event": { "type": "object" },
            "reason": { "type": "string" },
            "consumer": { "type": "string" },
            "stream": { "type": "string" },
            "delivery_count": { "type": "integer", "minimum": 1 },
            "failed_at": { "type": "string", "format": "date-time" }
          }
        }
      }
    }
  ]
}
```

## Thiết kế dữ liệu và DDL PostgreSQL

### Ghi chú chung về Postgres và partitioning

- Dùng `uuid` keys với `gen_random_uuid()` (có trong tài liệu hàm UUID của Postgres). citeturn1search34  
- Bảng log/audit nên **partition by range (time)** theo hướng dẫn partitioning của Postgres (range/list/hash). citeturn1search1  
- Các DB ngoài `identity_db` lưu `tenant_id` như cột dữ liệu (không FK cross‑DB). Đây là giả định theo mô hình “DB per service”.

### Danh sách migration files (mẫu)

| DB | File baseline (mẫu) | File seed (mẫu) |
|---|---|---|
| identity_db | `db/migrations/identity_db/V0001__baseline.sql` | `db/migrations/identity_db/V9000__seed_demo.sql` |
| ingest_db | `db/migrations/ingest_db/V0001__baseline.sql` | `db/migrations/ingest_db/V9000__seed_demo.sql` |
| ai_db | `db/migrations/ai_db/V0001__baseline.sql` | (optional) |
| orchestrator_db | `db/migrations/orchestrator_db/V0001__baseline.sql` | (optional) |
| policy_db | `db/migrations/policy_db/V0001__baseline.sql` | `db/migrations/policy_db/V9000__seed_demo.sql` |
| workflow_db | `db/migrations/workflow_db/V0001__baseline.sql` | (optional) |
| notify_db | `db/migrations/notify_db/V0001__baseline.sql` | (optional) |
| audit_db | `db/migrations/audit_db/V0001__baseline.sql` | (optional) |

### Script tạo databases (Postgres init)

Tạo file `infra/postgres/init/00_create_databases.sql`:

```sql
-- Runs in default 'postgres' database
CREATE DATABASE identity_db;
CREATE DATABASE ingest_db;
CREATE DATABASE ai_db;
CREATE DATABASE orchestrator_db;
CREATE DATABASE policy_db;
CREATE DATABASE workflow_db;
CREATE DATABASE notify_db;
CREATE DATABASE audit_db;
```

### identity_db DDL

`db/migrations/identity_db/V0001__baseline.sql`

```sql
\connect identity_db;

CREATE SCHEMA IF NOT EXISTS identity;
SET search_path = identity, public;

CREATE TABLE tenants (
  tenant_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  slug text NOT NULL,
  name text NOT NULL,
  plan text NOT NULL DEFAULT 'trial',
  status text NOT NULL DEFAULT 'active',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('active','suspended'))
);
CREATE UNIQUE INDEX ux_tenants_slug ON tenants (slug);

CREATE TABLE users (
  user_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL REFERENCES tenants(tenant_id) ON DELETE CASCADE,
  email text NOT NULL,
  display_name text NOT NULL,
  status text NOT NULL DEFAULT 'active',
  external_subject text,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('active','disabled'))
);
CREATE UNIQUE INDEX ux_users_tenant_email ON users (tenant_id, lower(email));
CREATE INDEX ix_users_tenant ON users (tenant_id);

CREATE TABLE roles (
  role_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL REFERENCES tenants(tenant_id) ON DELETE CASCADE,
  name text NOT NULL,
  description text,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE UNIQUE INDEX ux_roles_tenant_name ON roles (tenant_id, name);

CREATE TABLE permissions (
  perm_code text PRIMARY KEY,
  description text
);

CREATE TABLE role_permissions (
  role_id uuid NOT NULL REFERENCES roles(role_id) ON DELETE CASCADE,
  perm_code text NOT NULL REFERENCES permissions(perm_code) ON DELETE CASCADE,
  PRIMARY KEY (role_id, perm_code)
);

CREATE TABLE user_roles (
  user_id uuid NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
  role_id uuid NOT NULL REFERENCES roles(role_id) ON DELETE CASCADE,
  PRIMARY KEY (user_id, role_id)
);
CREATE INDEX ix_user_roles_role ON user_roles(role_id);

CREATE TABLE api_clients (
  client_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL REFERENCES tenants(tenant_id) ON DELETE CASCADE,
  name text NOT NULL,
  client_key text NOT NULL,
  secret_hash text NOT NULL,
  scopes text[] NOT NULL DEFAULT '{}',
  status text NOT NULL DEFAULT 'active',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('active','revoked'))
);
CREATE UNIQUE INDEX ux_api_clients_tenant_key ON api_clients(tenant_id, client_key);

CREATE TABLE api_tokens (
  token_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  client_id uuid NOT NULL REFERENCES api_clients(client_id) ON DELETE CASCADE,
  token_hash text NOT NULL,
  issued_at timestamptz NOT NULL DEFAULT now(),
  expires_at timestamptz NOT NULL,
  revoked_at timestamptz
);
CREATE UNIQUE INDEX ux_api_tokens_hash ON api_tokens(token_hash);
CREATE INDEX ix_api_tokens_client_expires ON api_tokens(client_id, expires_at);

CREATE TABLE authz_audits (
  audit_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL REFERENCES tenants(tenant_id) ON DELETE CASCADE,
  user_id uuid REFERENCES users(user_id) ON DELETE SET NULL,
  action text NOT NULL,
  resource text NOT NULL,
  allowed boolean NOT NULL,
  reason text,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_authz_audits_tenant_time ON authz_audits(tenant_id, created_at DESC);
```

`db/migrations/identity_db/V9000__seed_demo.sql`

```sql
\connect identity_db;
SET search_path = identity, public;

INSERT INTO tenants(tenant_id, slug, name, plan, status)
VALUES ('00000000-0000-0000-0000-000000000001', 'demo', 'Demo Tenant', 'trial', 'active')
ON CONFLICT DO NOTHING;

INSERT INTO permissions(perm_code, description) VALUES
('cases.read', 'Read cases'),
('cases.write', 'Create/update cases'),
('tasks.approve', 'Approve tasks'),
('audit.read', 'Read audit logs')
ON CONFLICT DO NOTHING;

INSERT INTO roles(role_id, tenant_id, name, description)
VALUES ('00000000-0000-0000-0000-000000000010', '00000000-0000-0000-0000-000000000001', 'ops', 'Operations role')
ON CONFLICT DO NOTHING;

INSERT INTO role_permissions(role_id, perm_code) VALUES
('00000000-0000-0000-0000-000000000010', 'cases.read'),
('00000000-0000-0000-0000-000000000010', 'cases.write'),
('00000000-0000-0000-0000-000000000010', 'tasks.approve'),
('00000000-0000-0000-0000-000000000010', 'audit.read')
ON CONFLICT DO NOTHING;

INSERT INTO users(user_id, tenant_id, email, display_name, status, external_subject)
VALUES ('00000000-0000-0000-0000-000000000100', '00000000-0000-0000-0000-000000000001', 'ops@demo.local', 'Demo Ops', 'active', 'kc-sub-demo-ops')
ON CONFLICT DO NOTHING;

INSERT INTO user_roles(user_id, role_id)
VALUES ('00000000-0000-0000-0000-000000000100', '00000000-0000-0000-0000-000000000010')
ON CONFLICT DO NOTHING;
```

### ingest_db DDL (ingest + outbox)

Ghi chú: dùng **Transactional Outbox** để tránh dual‑write DB + event bus; AWS Prescriptive Guidance mô tả outbox pattern để giải bài toán inconsistent khi write DB và publish message là hai hệ khác nhau. citeturn0search0turn0search4  

`db/migrations/ingest_db/V0001__baseline.sql`

```sql
\connect ingest_db;

CREATE SCHEMA IF NOT EXISTS ingest;
SET search_path = ingest, public;

CREATE TABLE ingest_sources (
  source_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  source_type text NOT NULL,
  config jsonb NOT NULL DEFAULT '{}'::jsonb,
  status text NOT NULL DEFAULT 'active',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('active','disabled'))
);
CREATE INDEX ix_ingest_sources_tenant ON ingest_sources(tenant_id);

CREATE TABLE ingest_endpoints (
  endpoint_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  source_id uuid NOT NULL REFERENCES ingest_sources(source_id) ON DELETE CASCADE,
  auth_type text NOT NULL DEFAULT 'shared_secret',
  secret_hash text NOT NULL,
  rate_limit_per_min int NOT NULL DEFAULT 1200,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_ingest_endpoints_source ON ingest_endpoints(source_id);

CREATE TABLE ticket_events_raw (
  raw_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  source_id uuid REFERENCES ingest_sources(source_id) ON DELETE SET NULL,
  received_at timestamptz NOT NULL DEFAULT now(),
  event_name text NOT NULL,
  dedupe_key text NOT NULL,
  headers jsonb NOT NULL DEFAULT '{}'::jsonb,
  payload jsonb NOT NULL,
  status text NOT NULL DEFAULT 'new',
  error text,
  CHECK (status IN ('new','validated','outboxed','failed'))
);
CREATE UNIQUE INDEX ux_ticket_events_raw_dedupe ON ticket_events_raw(tenant_id, dedupe_key);
CREATE INDEX ix_ticket_events_raw_tenant_time ON ticket_events_raw(tenant_id, received_at DESC);

CREATE TABLE outbox_events (
  event_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  aggregate_type text NOT NULL,
  aggregate_id text NOT NULL,
  subject text NOT NULL,
  event_type text NOT NULL,
  payload jsonb NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  published_at timestamptz,
  status text NOT NULL DEFAULT 'pending',
  publish_attempts int NOT NULL DEFAULT 0,
  last_error text,
  CHECK (status IN ('pending','published','failed'))
);
CREATE INDEX ix_outbox_events_status_time ON outbox_events(status, created_at);
```

`db/migrations/ingest_db/V9000__seed_demo.sql`

```sql
\connect ingest_db;
SET search_path = ingest, public;

INSERT INTO ingest_sources(source_id, tenant_id, source_type, config, status)
VALUES ('00000000-0000-0000-0000-000000001000', '00000000-0000-0000-0000-000000000001', 'mock', '{}'::jsonb, 'active')
ON CONFLICT DO NOTHING;

INSERT INTO ticket_events_raw(raw_id, tenant_id, source_id, event_name, dedupe_key, payload, status)
VALUES (
  '00000000-0000-0000-0000-000000001100',
  '00000000-0000-0000-0000-000000000001',
  '00000000-0000-0000-0000-000000001000',
  'ticket.created',
  'demo-ticket-0001',
  jsonb_build_object(
    'ticket_id', 'TCK-0001',
    'channel', 'email',
    'customer_tier', 'gold',
    'priority_hint', 'unknown',
    'created_at', to_char(now(), 'YYYY-MM-DD"T"HH24:MI:SSOF'),
    'text', 'Payment failed but money deducted. Please help ASAP.'
  ),
  'validated'
)
ON CONFLICT DO NOTHING;
```

### ai_db DDL

`db/migrations/ai_db/V0001__baseline.sql`

```sql
\connect ai_db;

CREATE SCHEMA IF NOT EXISTS ai;
SET search_path = ai, public;

CREATE TABLE model_providers (
  provider_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  name text NOT NULL,
  endpoint text NOT NULL,
  credential_ref text NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE UNIQUE INDEX ux_model_providers_name ON model_providers(name);

CREATE TABLE model_configs (
  model_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  provider_id uuid NOT NULL REFERENCES model_providers(provider_id) ON DELETE CASCADE,
  model_name text NOT NULL,
  params jsonb NOT NULL DEFAULT '{}'::jsonb,
  cost_limits jsonb NOT NULL DEFAULT '{}'::jsonb,
  status text NOT NULL DEFAULT 'active',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('active','disabled'))
);
CREATE INDEX ix_model_configs_provider ON model_configs(provider_id);

CREATE TABLE prompt_templates (
  prompt_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  name text NOT NULL,
  version text NOT NULL,
  system_prompt text NOT NULL,
  tools jsonb NOT NULL DEFAULT '[]'::jsonb,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE UNIQUE INDEX ux_prompt_templates_name_version ON prompt_templates(name, version);

CREATE TABLE ticket_inferences (
  infer_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  ticket_id text NOT NULL,
  run_id uuid,
  model_id uuid REFERENCES model_configs(model_id) ON DELETE SET NULL,
  prompt_id uuid REFERENCES prompt_templates(prompt_id) ON DELETE SET NULL,
  input_hash text NOT NULL,
  output jsonb NOT NULL,
  latency_ms int NOT NULL DEFAULT 0,
  token_usage jsonb NOT NULL DEFAULT '{}'::jsonb,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_ticket_inferences_tenant_ticket_time ON ticket_inferences(tenant_id, ticket_id, created_at DESC);
CREATE INDEX ix_ticket_inferences_run ON ticket_inferences(run_id);
```

### orchestrator_db DDL

`db/migrations/orchestrator_db/V0001__baseline.sql`

```sql
\connect orchestrator_db;

CREATE SCHEMA IF NOT EXISTS orch;
SET search_path = orch, public;

CREATE TABLE processed_events (
  event_id text PRIMARY KEY,
  processed_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE agent_runs (
  run_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  ticket_id text NOT NULL,
  trigger_event_id text NOT NULL,
  correlation_id uuid,
  status text NOT NULL DEFAULT 'running',
  risk_level text NOT NULL DEFAULT 'low',
  started_at timestamptz NOT NULL DEFAULT now(),
  finished_at timestamptz,
  error text,
  CHECK (status IN ('running','succeeded','failed')),
  CHECK (risk_level IN ('low','medium','high'))
);
CREATE INDEX ix_agent_runs_tenant_ticket_time ON agent_runs(tenant_id, ticket_id, started_at DESC);
CREATE INDEX ix_agent_runs_status_time ON agent_runs(status, started_at DESC);

CREATE TABLE agent_steps (
  step_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  run_id uuid NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
  step_type text NOT NULL,
  status text NOT NULL DEFAULT 'running',
  started_at timestamptz NOT NULL DEFAULT now(),
  finished_at timestamptz,
  input_ref jsonb NOT NULL DEFAULT '{}'::jsonb,
  output_ref jsonb NOT NULL DEFAULT '{}'::jsonb,
  error text,
  CHECK (status IN ('running','succeeded','failed'))
);
CREATE INDEX ix_agent_steps_run ON agent_steps(run_id);
CREATE INDEX ix_agent_steps_type ON agent_steps(step_type);

CREATE TABLE tool_calls (
  call_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  run_id uuid NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
  step_id uuid REFERENCES agent_steps(step_id) ON DELETE SET NULL,
  tool_name text NOT NULL,
  request jsonb NOT NULL DEFAULT '{}'::jsonb,
  response jsonb NOT NULL DEFAULT '{}'::jsonb,
  status text NOT NULL DEFAULT 'pending',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('pending','succeeded','failed'))
);
CREATE INDEX ix_tool_calls_run_time ON tool_calls(run_id, created_at DESC);

CREATE TABLE run_artifacts (
  artifact_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  run_id uuid NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
  kind text NOT NULL,
  content jsonb NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_run_artifacts_run ON run_artifacts(run_id);
```

### policy_db DDL

OPA cung cấp cơ chế offload policy decision bằng API; policy written in Rego. citeturn2search11turn2search3turn3search32  

`db/migrations/policy_db/V0001__baseline.sql`

```sql
\connect policy_db;

CREATE SCHEMA IF NOT EXISTS policy;
SET search_path = policy, public;

CREATE TABLE sla_policies (
  policy_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  name text NOT NULL,
  version text NOT NULL,
  status text NOT NULL DEFAULT 'draft',
  calendar jsonb NOT NULL DEFAULT '{}'::jsonb,
  rules jsonb NOT NULL DEFAULT '{}'::jsonb,
  published_at timestamptz,
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('draft','published','archived'))
);
CREATE UNIQUE INDEX ux_sla_policies_tenant_name_version ON sla_policies(tenant_id, name, version);

CREATE TABLE action_policies (
  policy_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  name text NOT NULL,
  version text NOT NULL,
  status text NOT NULL DEFAULT 'draft',
  allowlist jsonb NOT NULL DEFAULT '[]'::jsonb,
  approval_matrix jsonb NOT NULL DEFAULT '{}'::jsonb,
  published_at timestamptz,
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('draft','published','archived'))
);
CREATE UNIQUE INDEX ux_action_policies_tenant_name_version ON action_policies(tenant_id, name, version);

CREATE TABLE policy_evaluations (
  eval_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  run_id uuid,
  ticket_id text,
  sla_policy_id uuid REFERENCES sla_policies(policy_id) ON DELETE SET NULL,
  action_policy_id uuid REFERENCES action_policies(policy_id) ON DELETE SET NULL,
  input_hash text NOT NULL,
  result jsonb NOT NULL,
  evaluated_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_policy_evals_tenant_time ON policy_evaluations(tenant_id, evaluated_at DESC);
CREATE INDEX ix_policy_evals_run ON policy_evaluations(run_id);
```

`db/migrations/policy_db/V9000__seed_demo.sql`

```sql
\connect policy_db;
SET search_path = policy, public;

INSERT INTO sla_policies(policy_id, tenant_id, name, version, status, calendar, rules, published_at)
VALUES (
  '00000000-0000-0000-0000-000000002000',
  '00000000-0000-0000-0000-000000000001',
  'default_first_response',
  'v1',
  'published',
  '{}'::jsonb,
  jsonb_build_object(
    'metric','first_response',
    'targets', jsonb_build_array(
      jsonb_build_object('priority','p1','minutes',15),
      jsonb_build_object('priority','p2','minutes',60),
      jsonb_build_object('priority','p3','minutes',240)
    )
  ),
  now()
)
ON CONFLICT DO NOTHING;

INSERT INTO action_policies(policy_id, tenant_id, name, version, status, allowlist, approval_matrix, published_at)
VALUES (
  '00000000-0000-0000-0000-000000002100',
  '00000000-0000-0000-0000-000000000001',
  'default_actions',
  'v1',
  'published',
  jsonb_build_array('reply_draft','escalate','route_to_team'),
  jsonb_build_object(
    'escalate', jsonb_build_object('approval_required', true, 'roles', jsonb_build_array('ops'))
  ),
  now()
)
ON CONFLICT DO NOTHING;
```

### workflow_db DDL (custom workflow + outbox)

`db/migrations/workflow_db/V0001__baseline.sql`

```sql
\connect workflow_db;

CREATE SCHEMA IF NOT EXISTS wf;
SET search_path = wf, public;

CREATE TABLE processed_events (
  event_id text PRIMARY KEY,
  processed_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE cases (
  case_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  ticket_id text NOT NULL,
  title text NOT NULL,
  priority text NOT NULL DEFAULT 'p3',
  status text NOT NULL DEFAULT 'open',
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK (priority IN ('p1','p2','p3')),
  CHECK (status IN ('open','in_progress','waiting_approval','resolved','canceled'))
);
CREATE UNIQUE INDEX ux_cases_tenant_ticket ON cases(tenant_id, ticket_id);
CREATE INDEX ix_cases_tenant_status ON cases(tenant_id, status);
CREATE INDEX ix_cases_tenant_updated ON cases(tenant_id, updated_at DESC);

CREATE TABLE tasks (
  task_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  case_id uuid NOT NULL REFERENCES cases(case_id) ON DELETE CASCADE,
  tenant_id uuid NOT NULL,
  task_type text NOT NULL,
  status text NOT NULL DEFAULT 'open',
  assignee_user_id uuid,
  due_at timestamptz,
  title text NOT NULL,
  payload jsonb NOT NULL DEFAULT '{}'::jsonb,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK (task_type IN ('triage','escalation','approval')),
  CHECK (status IN ('open','in_progress','waiting_approval','done','canceled'))
);
CREATE INDEX ix_tasks_case ON tasks(case_id);
CREATE INDEX ix_tasks_tenant_status_due ON tasks(tenant_id, status, due_at);

CREATE TABLE approvals (
  approval_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  task_id uuid NOT NULL REFERENCES tasks(task_id) ON DELETE CASCADE,
  tenant_id uuid NOT NULL,
  approver_user_id uuid NOT NULL,
  decision text NOT NULL,
  comment text,
  decided_at timestamptz NOT NULL DEFAULT now(),
  CHECK (decision IN ('approve','reject'))
);
CREATE INDEX ix_approvals_task ON approvals(task_id);

CREATE TABLE task_events (
  event_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  task_id uuid NOT NULL REFERENCES tasks(task_id) ON DELETE CASCADE,
  tenant_id uuid NOT NULL,
  event_type text NOT NULL,
  payload jsonb NOT NULL DEFAULT '{}'::jsonb,
  created_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX ix_task_events_task_time ON task_events(task_id, created_at DESC);

CREATE TABLE sla_timers (
  timer_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  case_id uuid NOT NULL REFERENCES cases(case_id) ON DELETE CASCADE,
  tenant_id uuid NOT NULL,
  metric text NOT NULL DEFAULT 'first_response',
  target_at timestamptz NOT NULL,
  breached_at timestamptz,
  state text NOT NULL DEFAULT 'active',
  CHECK (state IN ('active','breached','stopped'))
);
CREATE INDEX ix_sla_timers_case ON sla_timers(case_id);
CREATE INDEX ix_sla_timers_tenant_target ON sla_timers(tenant_id, target_at);

CREATE TABLE outbox_events (
  event_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  aggregate_type text NOT NULL,
  aggregate_id text NOT NULL,
  subject text NOT NULL,
  event_type text NOT NULL,
  payload jsonb NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  published_at timestamptz,
  status text NOT NULL DEFAULT 'pending',
  publish_attempts int NOT NULL DEFAULT 0,
  last_error text,
  CHECK (status IN ('pending','published','failed'))
);
CREATE INDEX ix_wf_outbox_status_time ON outbox_events(status, created_at);
```

### notify_db DDL

`db/migrations/notify_db/V0001__baseline.sql`

```sql
\connect notify_db;

CREATE SCHEMA IF NOT EXISTS notify;
SET search_path = notify, public;

CREATE TABLE processed_events (
  event_id text PRIMARY KEY,
  processed_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE channels (
  channel_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  channel_type text NOT NULL,
  config jsonb NOT NULL DEFAULT '{}'::jsonb,
  status text NOT NULL DEFAULT 'active',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (channel_type IN ('email','slack','websocket')),
  CHECK (status IN ('active','disabled'))
);
CREATE INDEX ix_channels_tenant ON channels(tenant_id);

CREATE TABLE templates (
  template_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  name text NOT NULL,
  channel_type text NOT NULL,
  body text NOT NULL,
  variables jsonb NOT NULL DEFAULT '[]'::jsonb,
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (channel_type IN ('email','slack','websocket'))
);
CREATE UNIQUE INDEX ux_templates_tenant_name ON templates(tenant_id, name);

CREATE TABLE notification_requests (
  req_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  source_event_id text NOT NULL,
  channel_id uuid REFERENCES channels(channel_id) ON DELETE SET NULL,
  template_id uuid REFERENCES templates(template_id) ON DELETE SET NULL,
  to_info jsonb NOT NULL,
  payload jsonb NOT NULL,
  status text NOT NULL DEFAULT 'queued',
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('queued','sending','sent','failed'))
);
CREATE INDEX ix_notify_requests_tenant_time ON notification_requests(tenant_id, created_at DESC);

CREATE TABLE delivery_attempts (
  attempt_id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  req_id uuid NOT NULL REFERENCES notification_requests(req_id) ON DELETE CASCADE,
  tenant_id uuid NOT NULL,
  attempt_no int NOT NULL,
  status text NOT NULL DEFAULT 'sending',
  provider_response jsonb NOT NULL DEFAULT '{}'::jsonb,
  error text,
  attempted_at timestamptz NOT NULL DEFAULT now(),
  CHECK (status IN ('delivered','failed','sending'))
);
CREATE INDEX ix_delivery_attempts_req_attempt ON delivery_attempts(req_id, attempt_no);
```

### audit_db DDL (partitioned)

Audit log nên partition theo thời gian; Postgres declarative partitioning hỗ trợ RANGE/LIST/HASH. citeturn1search1  

`db/migrations/audit_db/V0001__baseline.sql`

```sql
\connect audit_db;

CREATE SCHEMA IF NOT EXISTS audit;
SET search_path = audit, public;

CREATE TABLE audit_events (
  audit_id uuid NOT NULL DEFAULT gen_random_uuid(),
  tenant_id uuid NOT NULL,
  occurred_at timestamptz NOT NULL DEFAULT now(),
  actor_type text NOT NULL,
  actor_id text,
  action text NOT NULL,
  resource_type text NOT NULL,
  resource_id text NOT NULL,
  correlation_id uuid,
  payload jsonb NOT NULL DEFAULT '{}'::jsonb,
  PRIMARY KEY (audit_id, occurred_at)
) PARTITION BY RANGE (occurred_at);

-- Example partitions (create monthly in cron/migration)
CREATE TABLE IF NOT EXISTS audit_events_2026_03
  PARTITION OF audit_events
  FOR VALUES FROM ('2026-03-01') TO ('2026-04-01');

CREATE INDEX IF NOT EXISTS ix_audit_events_tenant_time_2026_03
  ON audit_events_2026_03 (tenant_id, occurred_at DESC);

CREATE INDEX IF NOT EXISTS ix_audit_events_corr_2026_03
  ON audit_events_2026_03 (correlation_id);
```

## Hợp đồng gRPC/Protobuf và REST surface

### Protobuf conventions

Proto3 là ngôn ngữ (.proto) dùng phổ biến với gRPC để định nghĩa messages/services và sinh code đa ngôn ngữ. citeturn1search0turn1search4  

#### File layout đề xuất

| Proto file | Mục đích |
|---|---|
| `proto/common/v1/common.proto` | types dùng chung |
| `proto/identity/v1/identity.proto` | Gateway ↔ Identity (AuthZ check) |
| `proto/ai/v1/ai_brain.proto` | Orchestrator ↔ AI Brain |
| `proto/policy/v1/policy.proto` | Orchestrator ↔ Policy |
| `proto/workflow/v1/workflow.proto` | Orchestrator ↔ Workflow |

### Protobuf definitions (core RPCs)

`proto/common/v1/common.proto`

```proto
syntax = "proto3";

package sf.common.v1;

import "google/protobuf/timestamp.proto";

message TenantContext {
  string tenant_id = 1; // uuid string
}

message ActorContext {
  string user_id = 1;        // uuid string
  string subject = 2;        // OIDC subject
  repeated string roles = 3;
  repeated string permissions = 4;
}

message RequestContext {
  string correlation_id = 1; // uuid string
  string traceparent = 2;
  string tracestate = 3;
}

message TicketRef {
  string ticket_id = 1;              // internal ticket id
  string external_ticket_id = 2;     // optional
}

message SlaDeadline {
  string metric = 1; // e.g. "first_response"
  google.protobuf.Timestamp deadline = 2;
}
```

`proto/ai/v1/ai_brain.proto`

```proto
syntax = "proto3";

package sf.ai.v1;

import "google/protobuf/timestamp.proto";
import "sf/common/v1/common.proto";

service AIBrainService {
  rpc SummarizeAndClassifyTicket(SummarizeAndClassifyTicketRequest)
      returns (SummarizeAndClassifyTicketResponse);
}

message SummarizeAndClassifyTicketRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;
  sf.common.v1.TicketRef ticket = 3;

  string channel = 10;        // email/chat/web/phone/api
  string customer_tier = 11;  // standard/gold/platinum
  string text = 12;
  google.protobuf.Timestamp created_at = 13;
}

message SuggestedAction {
  string action_type = 1; // reply_draft/escalate/request_info/route_to_team
  double confidence = 2;  // 0..1
  string title = 3;
  map<string,string> labels = 4;
  string draft_reply = 5; // optional
}

message SummarizeAndClassifyTicketResponse {
  string category = 1;
  string urgency = 2;        // low/medium/high
  string risk_level = 3;     // low/medium/high
  string summary = 4;
  repeated SuggestedAction actions = 5;

  // Minimal trace info for audit; avoid storing raw prompts unless needed.
  map<string,string> llm_meta = 10;
}
```

`proto/policy/v1/policy.proto`

```proto
syntax = "proto3";

package sf.policy.v1;

import "google/protobuf/timestamp.proto";
import "sf/common/v1/common.proto";

service PolicyService {
  rpc EvaluateSla(EvaluateSlaRequest) returns (EvaluateSlaResponse);
  rpc CheckActionAllowed(CheckActionAllowedRequest) returns (CheckActionAllowedResponse);
}

message EvaluateSlaRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;
  sf.common.v1.TicketRef ticket = 3;

  string priority = 10; // p1/p2/p3
  string metric = 11;   // first_response
  google.protobuf.Timestamp created_at = 12;

  // Optional hints from AI
  string urgency = 20;       // low/medium/high
  double risk_hint = 21;     // 0..1
}

message EvaluateSlaResponse {
  string eval_id = 1; // uuid string
  sf.common.v1.SlaDeadline sla = 2;
  double risk_of_breach = 3; // 0..1
  bool approval_required = 4;
  repeated string required_roles = 5;
  string policy_version = 6;
}

message CheckActionAllowedRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;

  string action_type = 10; // escalate, reply_draft...
  sf.common.v1.ActorContext actor = 11; // who requests action
}

message CheckActionAllowedResponse {
  bool allowed = 1;
  bool approval_required = 2;
  repeated string required_roles = 3;
  string reason = 4;
}
```

`proto/workflow/v1/workflow.proto`

```proto
syntax = "proto3";

package sf.workflow.v1;

import "google/protobuf/timestamp.proto";
import "sf/common/v1/common.proto";

service WorkflowService {
  rpc CreateCase(CreateCaseRequest) returns (CreateCaseResponse);
  rpc CreateTask(CreateTaskRequest) returns (CreateTaskResponse);
  rpc ApproveTask(ApproveTaskRequest) returns (ApproveTaskResponse);
}

message CreateCaseRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;
  sf.common.v1.TicketRef ticket = 3;

  string title = 10;
  string priority = 11; // p1/p2/p3
}

message CreateCaseResponse {
  string case_id = 1; // uuid string
}

message CreateTaskRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;

  string case_id = 10;
  string task_type = 11; // triage/escalation/approval
  string title = 12;
  google.protobuf.Timestamp due_at = 13;
  string assignee_user_id = 14; // optional
}

message CreateTaskResponse {
  string task_id = 1;
  string status = 2;
}

message ApproveTaskRequest {
  sf.common.v1.TenantContext tenant = 1;
  sf.common.v1.RequestContext ctx = 2;
  sf.common.v1.ActorContext actor = 3;

  string task_id = 10;
  string decision = 11; // approve/reject
  string comment = 12;
}

message ApproveTaskResponse {
  string task_id = 1;
  string status = 2;
}
```

`proto/identity/v1/identity.proto`

```proto
syntax = "proto3";

package sf.identity.v1;

import "sf/common/v1/common.proto";

service IdentityService {
  rpc Authorize(AuthorizeRequest) returns (AuthorizeResponse);
}

message AuthorizeRequest {
  sf.common.v1.RequestContext ctx = 1;

  string tenant_id = 10;
  string access_token = 11;

  string action = 20;
  string resource = 21;
  repeated string required_permissions = 22;
}

message AuthorizeResponse {
  bool allowed = 1;
  sf.common.v1.ActorContext actor = 2;
  string reason = 3;
}
```

Keycloak có thể quản trị clients/flows cho OIDC qua admin console và cấu hình client secrets/flow; phù hợp cho MVP dùng OIDC auth. citeturn1search3turn1search39  

### REST endpoints cho frontend (qua gateway)

Bảng dưới đây là “surface” tối thiểu để React dashboard triển khai TanStack Query/React Query.

| Path | Method | Mục đích | Backend chính |
|---|---|---|---|
| `/api/v1/me` | GET | user + roles + perms | identity |
| `/api/v1/ingest/tickets` | POST | tạo ticket sample (demo) | event-stream |
| `/api/v1/cases` | GET | list cases | workflow |
| `/api/v1/cases/{caseId}` | GET | case detail | workflow |
| `/api/v1/cases/{caseId}/tasks` | GET | task board per case | workflow |
| `/api/v1/tasks/{taskId}/approve` | POST | approve/reject | workflow |
| `/api/v1/agent-runs?ticket_id=...` | GET | xem agent run timeline | orchestrator |
| `/api/v1/audit?correlation_id=...` | GET | audit timeline | audit |

Ví dụ payload:

```http
POST /api/v1/ingest/tickets
Content-Type: application/json
Authorization: Bearer <access_token>

{
  "ticket_id": "TCK-0001",
  "channel": "email",
  "customer_tier": "gold",
  "priority_hint": "unknown",
  "created_at": "2026-03-31T10:11:58Z",
  "text": "Payment failed but money deducted. Please help ASAP."
}
```

Response:

```json
{
  "accepted": true,
  "event_id": "evt_123",
  "correlation_id": "0c2d3b68-3b1d-4a50-85a2-0aa2f0c2e1d1"
}
```

Distributed tracing: W3C Trace Context định nghĩa headers chuẩn để propagate trace identity xuyên service boundary. citeturn0search23 OpenTelemetry mô tả context propagation giúp correlate traces/metrics/logs giữa services. citeturn0search3  

## Mono-repo layout, tooling và docker-compose chạy local

### Mono-repo layout đề xuất

```text
sentinelflow/
  docs/
    diagrams/
      mvp-architecture.mmd
      mvp-event-sequence.mmd
  proto/
    sf/common/v1/common.proto
    sf/identity/v1/identity.proto
    sf/ai/v1/ai_brain.proto
    sf/policy/v1/policy.proto
    sf/workflow/v1/workflow.proto
  services/
    gateway-service/                # Go
    event-stream-service/           # Go
    notification-service/           # Go
    identity-service/               # Java
    rules-policy-service/           # Java
    audit-service/                  # Java
    agent-orchestrator-service/     # C#
    workflow-service/               # C#
    ai-brain-service/               # Python
  web/
    frontend-dashboard/             # React
  db/
    migrations/
      identity_db/...
      ingest_db/...
      ai_db/...
      orchestrator_db/...
      policy_db/...
      workflow_db/...
      notify_db/...
      audit_db/...
  infra/
    postgres/
      init/
        00_create_databases.sql
        01_identity.sql
        02_ingest.sql
        03_ai.sql
        04_orchestrator.sql
        05_policy.sql
        06_workflow.sql
        07_notify.sql
        08_audit.sql
        90_seed_identity.sql
        91_seed_ingest.sql
        92_seed_policy.sql
    keycloak/
      realm-sentinelflow.json
    nats/
      streams.sh
    seed/
      sample-ticket-created.ce.json
      publish_sample_event.sh
    compose.yml
  Makefile
  .env.example
```

### Tooling khuyến nghị theo ngôn ngữ (ngắn gọn, “production‑hygiene”)

| Stack | Build/Test | Lint/Format | Notes |
|---|---|---|---|
| Go | `go test ./...` | `gofmt`, `golangci-lint` | minimal base image distroless/static (tuỳ) |
| Java | Maven/Gradle | Spotless + Checkstyle | Spring Boot (nếu dùng) |
| C# | `dotnet test` | `dotnet format`, analyzers | .NET 8 |
| Python | `pytest` | `ruff`, `black`, `mypy` | FastAPI/Uvicorn |
| React | `pnpm build/test` | `eslint`, `prettier` | Vite |

### docker-compose (infra + seed runnable)

JetStream là persistence engine của NATS cho phép store + replay; stream có thể cấu hình retention theo limits (MaxAge/MaxMsgs/MaxBytes). citeturn2search33turn0search3turn0search7  

Tạo file `infra/compose.yml`:

```yaml
name: sentinelflow-mvp

services:
  postgres:
    image: pgvector/pgvector:pg16
    environment:
      POSTGRES_PASSWORD: postgres
      POSTGRES_USER: postgres
    ports:
      - "5432:5432"
    volumes:
      - ./postgres/init:/docker-entrypoint-initdb.d:ro
      - pgdata:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U postgres"]
      interval: 5s
      timeout: 3s
      retries: 30

  nats:
    image: nats:2.10-alpine
    command: ["-js", "-m", "8222"]
    ports:
      - "4222:4222"
      - "8222:8222"
    volumes:
      - natsdata:/data

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"

  keycloak:
    image: quay.io/keycloak/keycloak:26.2.0
    command: ["start-dev", "--import-realm"]
    environment:
      KC_BOOTSTRAP_ADMIN_USERNAME: admin
      KC_BOOTSTRAP_ADMIN_PASSWORD: admin
    ports:
      - "8080:8080"
    volumes:
      - ./keycloak/realm-sentinelflow.json:/opt/keycloak/data/import/realm-sentinelflow.json:ro

  nats-init:
    image: natsio/nats-box:0.15.0
    depends_on:
      - nats
    entrypoint: ["/bin/sh", "-c"]
    command: ["chmod +x /work/streams.sh && /work/streams.sh"]
    volumes:
      - ./nats/streams.sh:/work/streams.sh:ro

  publish-sample-event:
    image: natsio/nats-box:0.15.0
    depends_on:
      - nats
      - nats-init
      - postgres
    entrypoint: ["/bin/sh", "-c"]
    command: ["chmod +x /work/publish_sample_event.sh && /work/publish_sample_event.sh"]
    volumes:
      - ./seed/publish_sample_event.sh:/work/publish_sample_event.sh:ro
      - ./seed/sample-ticket-created.ce.json:/work/sample-ticket-created.ce.json:ro

  # App services go here (enable after implementing code)
  # gateway-service:
  #   build: ../services/gateway-service
  #   environment:
  #     NATS_URL: nats://nats:4222
  #     REDIS_URL: redis://redis:6379
  #   depends_on: [nats, redis, postgres, keycloak]
  #   ports: ["8000:8000"]

  frontend:
    image: node:20-alpine
    working_dir: /app
    command: ["sh", "-c", "corepack enable && npm i -g pnpm && pnpm i && pnpm dev --host 0.0.0.0 --port 5173"]
    ports:
      - "5173:5173"
    volumes:
      - ../web/frontend-dashboard:/app
    depends_on:
      - keycloak
    profiles: ["ui"]

volumes:
  pgdata:
  natsdata:
```

### Script tạo streams/retention cho JetStream

Tạo file `infra/nats/streams.sh` (retention khác nhau theo domain):

```sh
#!/bin/sh
set -e

NATS_URL="${NATS_URL:-nats://nats:4222}"

# Create streams with MaxAge (retention) and subjects
nats --server "$NATS_URL" stream add SF_TICKET \
  --subjects "sf.ticket.*.v1" \
  --storage file \
  --retention limits \
  --max-age 168h \
  --max-msgs -1 \
  --max-bytes -1 \
  --discard old \
  --replicas 1 || true

nats --server "$NATS_URL" stream add SF_AGENT \
  --subjects "sf.agent.*.v1" \
  --storage file \
  --retention limits \
  --max-age 168h \
  --discard old \
  --replicas 1 || true

nats --server "$NATS_URL" stream add SF_WORKFLOW \
  --subjects "sf.workflow.*.v1" \
  --storage file \
  --retention limits \
  --max-age 336h \
  --discard old \
  --replicas 1 || true

nats --server "$NATS_URL" stream add SF_NOTIFY \
  --subjects "sf.notification.*.v1" \
  --storage file \
  --retention limits \
  --max-age 168h \
  --discard old \
  --replicas 1 || true

nats --server "$NATS_URL" stream add SF_DLQ \
  --subjects "sf.dlq.v1" \
  --storage file \
  --retention limits \
  --max-age 336h \
  --discard old \
  --replicas 1 || true

echo "JetStream streams created."
```

JetStream “streams are message stores” và retention theo limits (MaxAge/MaxMsgs/MaxBytes…), đúng với cách cấu hình trong script. citeturn0search9turn0search3  

### Seed CloudEvent để demo flow (publish vào NATS)

Tạo file `infra/seed/sample-ticket-created.ce.json`:

```json
{
  "specversion": "1.0",
  "id": "evt-demo-ticket-created-0001",
  "source": "sf.ingest.mock",
  "type": "sf.ticket.created.v1",
  "time": "2026-03-31T10:12:00Z",
  "datacontenttype": "application/json",
  "tenantid": "00000000-0000-0000-0000-000000000001",
  "correlationid": "00000000-0000-0000-0000-00000000C001",
  "traceparent": "00-4bf92f3577b34da6a3ce929d0e0e4736-00f067aa0ba902b7-01",
  "data": {
    "ticket_id": "TCK-0001",
    "channel": "email",
    "customer_tier": "gold",
    "priority_hint": "unknown",
    "created_at": "2026-03-31T10:11:58Z",
    "text": "Payment failed but money deducted. Please help ASAP."
  }
}
```

CloudEvents JSON format định nghĩa representation của CloudEvent trong JSON (structured mode). citeturn0search10  

Tạo file `infra/seed/publish_sample_event.sh`:

```sh
#!/bin/sh
set -e

NATS_URL="${NATS_URL:-nats://nats:4222}"
SUBJECT="sf.ticket.created.v1"

echo "Publishing sample CloudEvent to $SUBJECT ..."
nats --server "$NATS_URL" pub "$SUBJECT" --file /work/sample-ticket-created.ce.json
echo "Done."
```

### Makefile (chạy nhanh)

`Makefile`:

```makefile
.PHONY: up down logs ps diagrams

up:
	cd infra && docker compose -f compose.yml up -d --remove-orphans

down:
	cd infra && docker compose -f compose.yml down -v

logs:
	cd infra && docker compose -f compose.yml logs -f --tail=200

ps:
	cd infra && docker compose -f compose.yml ps

diagrams:
	npx -y @mermaid-js/mermaid-cli mmdc -i docs/diagrams/mvp-architecture.mmd -o docs/diagrams/mvp-architecture.svg
	npx -y @mermaid-js/mermaid-cli mmdc -i docs/diagrams/mvp-event-sequence.mmd -o docs/diagrams/mvp-event-sequence.svg
```

### Guardrails tối thiểu cần gắn vào engineering checklist

OWASP Top 10 for LLM Apps liệt kê các rủi ro như Prompt Injection, Insecure Output Handling, Model Denial of Service, Excessive Agency…; do đó MVP phải có tool allowlist/policy gate + approval cho action rủi ro. citeturn3search0turn3search4  
AI RMF 1.0 nhấn mạnh quản trị rủi ro AI cho tổ chức; ISO/IEC 42001 định nghĩa yêu cầu/hướng dẫn cho AI management system. citeturn3search1turn3search2  

## Roadmap 3 tháng, vai trò và ước lượng effort

### Milestones theo tuần (12 tuần)

| Milestone | Phạm vi output | Vai trò chính | Effort (person‑weeks) |
|---|---|---|---:|
| Nền móng repo + contracts | mono‑repo, proto baseline, CI skeleton, compose infra, schemas CloudEvents | Tech lead, DevOps, BE | 10 |
| Ingest + bus + outbox | event-stream ingest API, outbox publisher, JetStream streams, dedupe strategy | Go BE, DevOps | 12 |
| Identity + authz | Keycloak realm import, gateway auth middleware, identity authz gRPC + RBAC DB | Java BE, Go BE | 10 |
| AI Brain MVP | summarize/classify stub + storage inference logs + cost guardrails | Python/AI eng | 10 |
| Policy + SLA | SLA policy engine (DB‑stored rules), evaluate SLA deadline/risk, approval rules | Java BE | 8 |
| Orchestrator end‑to‑end | consume ticket.created → call AI/policy/workflow → publish agent events; idempotency | C# BE, Go BE | 8 |
| Workflow + dashboard | case/task board, approvals, SLA timers, gateway REST facade, React UI | C# BE, FE | 12 |
| Audit + hardening demo | audit consumer + timeline API, DLQ forwarder MVP, e2e demo script | Java BE, QA | 8 |

**Tổng**: ~78 person‑weeks (có buffer). Team 6–7 người full‑time trong 12 tuần tương ứng khả thi (tuỳ mức độ reuse framework).

### Cấu hình team đề xuất

| Role | Headcount | Ghi chú |
|---|---:|---|
| Tech lead / Architect | 1 | quyết định boundary, contracts, review |
| Backend Go | 1–2 | gateway + event-stream + notification |
| Backend Java | 1–2 | identity + rules-policy + audit |
| Backend C# | 1–2 | orchestrator + workflow |
| AI/Python | 1 | ai-brain + evaluation harness |
| Frontend | 1 | dashboard + realtime |
| DevOps/Platform | 0.5–1 | compose/CI, observability hooks |
| QA/Automation | 0.5 | e2e tests + load sanity |

### Trade-offs cuối cùng (kết luận cho MVP)

| Lựa chọn | Pros | Cons | Khuyến nghị MVP |
|---|---|---|---|
| Kafka vs NATS JetStream | Kafka: ordering theo partition + retention topic rõ citeturn2search0turn0search2 | Kafka ops nặng cho local; EOS cần transactions/streams setup citeturn4search18 | Chọn JetStream vì persistence+replay + at‑least‑once + advisory DLQ citeturn2search33turn4search5 |
| gRPC vs REST nội bộ | gRPC contract‑first + Protobuf codegen đa ngôn ngữ citeturn1search4turn1search8 | Debug khó hơn REST; cần tooling (grpcurl) | gRPC nội bộ, REST cho FE |
| Temporal vs custom workflow | Temporal cung cấp durable execution + retries/timeouts rõ citeturn2search2turn2search6 | thêm infra + learning curve | MVP custom workflow DB‑backed; thiết kế interface để chuyển Temporal sau |

