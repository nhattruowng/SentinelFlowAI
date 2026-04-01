# SentinelFlow AI MVP: Kiến trúc tổng thể, microservice, database schema và luồng xử lý cho AI Support + SLA Control

## Phạm vi MVP và tiêu chí “đủ thực chiến” để lên microservice

MVP “AI Support + SLA Control” hợp lý vì đây là lát cắt có **event đầu vào rõ** (ticket), **đầu ra hành động rõ** (triage/escalate/assign/notify), **đo được ROI rõ** (giảm time-to-first-response, giảm SLA breach, giảm thời gian triage thủ công). Các nhà cung cấp lớn trong mảng support cũng đang đóng gói rõ “intelligent triage / ticket automation” như một hướng đi chính để tăng năng suất agent và giảm thời gian phản hồi. citeturn3search0turn3search13turn2search11

Về mặt thị trường, bối cảnh 2026 cho agentic/multi-agent là “cơ hội lớn nhưng rủi ro thất bại cao nếu không khóa vào ROI + kiểm soát”. entity["organization","Gartner","research and advisory firm"] dự báo tỷ lệ ứng dụng doanh nghiệp tích hợp agent tăng rất nhanh đến 2026, đồng thời nhấn mạnh rủi ro về security, chi phí khó đoán và lỗi cộng dồn khi agent tương tác nhiều hơn. citeturn0search1turn0search0 Ở chiều ngược lại, Reuters tóm lược cảnh báo rằng >40% dự án agentic AI có thể bị hủy đến 2027 nếu chi phí tăng, giá trị không rõ hoặc kiểm soát rủi ro yếu. entity["organization","Reuters","news agency"] citeturn5search6turn5search3

Trong MVP này, “đủ thực chiến” nên được định nghĩa bằng 4 tiêu chí vận hành:

- **Tính hành động (actionable):** hệ thống không chỉ “nhận xét”, mà **tạo task + escalation + notify** và theo dõi outcome.  
- **Tính kiểm soát (governable):** mọi hành động của agent đi qua policy + approval + audit trail (tránh “excessive agency”). citeturn0search2turn4search2  
- **Tính quan sát (observable):** có trace end-to-end (ticket → agent → workflow → notify), có correlation id, có theo dõi latency/cost. OpenTelemetry mặc định dựa trên W3C TraceContext để propagate trace headers xuyên dịch vụ. citeturn1search3turn1search11  
- **Tính đo ROI:** dashboard có KPI SLA/triage (time-to-first-response, time-in-status, SLA breach rate). Các metric SLA (first response, resolution, time in status) là nhóm đo phổ biến trong ITSM/Jira Service Management. citeturn2search11turn2search7  

## Kiến trúc tổng thể theo control plane và execution plane

Cách chia **control plane / execution plane** là hướng “enterprise đúng bài” vì thị trường đang hội tụ về “AI control tower/command center” để quản trị agent, workflow, policy và ROI. Ví dụ, entity["company","ServiceNow","enterprise workflow company"] công bố AI Control Tower như “command center” tập trung cho quản trị/kiểm soát agent, model và workflow. citeturn3search1turn3search30

Trong SentinelFlow MVP, hai mặt phẳng được hiện thực hóa như sau:

**Control plane (govern + prove + measure)**  
- **Identity/IAM & tenant**: RBAC, workspace/tenant, API token, SSO/OIDC (có thể dùng entity["organization","Keycloak","iam server project"] để giảm thời gian). citeturn4search3turn4search9  
- **Rules/Policy**: SLA policy, routing policy, action allowlist, approval thresholds (có thể dùng Drools/OPA). citeturn4search1turn4search2  
- **Audit**: log bất biến (immutable-ish), giải trình “ai quyết cái gì, dựa trên dữ liệu nào, ai approve”.  
- **Observability**: trace + metrics + logs; propagate theo W3C TraceContext. citeturn1search3turn1search11  

**Execution plane (ingest + decide + act)**  
- **Event ingestion/stream**: nhận ticket events, phát qua bus, consumer song song (triage, SLA evaluation…). Event streaming phù hợp cho bài toán realtime. citeturn1search2turn2search0  
- **Agent orchestration**: điều phối swarm theo step, giữ state, retry/timeout, gọi AI Brain và tools.  
- **Workflow**: state machine / approval chain / SLA timers / escalation tasks. Với workflow dài hơi và chịu lỗi, “durable execution” giúp giảm code retry/state-handling tự viết. citeturn6search9turn6search14  
- **Notification**: gửi email/SMS/Slack/WebSocket, retry, rate limit.  

image_group{"layout":"carousel","aspect_ratio":"16:9","query":["control plane execution plane architecture diagram","event-driven microservices architecture Kafka NATS diagram","workflow engine approval process BPMN diagram","OpenTelemetry trace context propagation diagram"],"num_per_query":1}

### Chốt Kafka hay NATS cho MVP

Để không “tranh luận tôn giáo”, nên chốt theo tiêu chí: **độ đơn giản vận hành 3 tháng**, **độ bền event (persistence + replay)**, **độ phù hợp với scale sau 6 tháng**.

- **Kafka**: tài liệu chính thức mô tả Kafka như nền tảng event streaming với nhiều đảm bảo, bao gồm khả năng xử lý “exactly-once” (tùy cách dùng hệ sinh thái như Kafka Streams/transactions). citeturn2search0turn2search8  
- **NATS JetStream**: JetStream cung cấp **persistence + replay**, và consumer JetStream có thể cho “at-least-once”; Core NATS “at-most-once”. citeturn2search5turn2search1 NATS FAQ cũng nhắc JetStream có chế độ “exactly-once” trong một cửa sổ thời gian (tùy cấu hình/đặc tính). citeturn2search13  

**Khuyến nghị thực dụng cho MVP 3 tháng:** chọn **NATS JetStream** để dựng nhanh (nhẹ hơn, dễ compose trong môi trường demo), nhưng thiết kế **event contracts theo CloudEvents** để giữ khả năng “port Kafka” về sau. CloudEvents là đặc tả mô tả metadata event theo format chung để tăng interoperability giữa hệ thống. entity["organization","Cloud Native Computing Foundation","cncf"] citeturn7search1turn7search0turn7search20

Dù dùng Kafka hay NATS, vì delivery thường “at-least-once” trong thực tế, cần thiết kế **idempotency + dedupe** ở consumer.

### Cơ chế “event publish đáng tin” (bắt buộc cho enterprise)

Microservice có “database per service” sẽ gặp bài toán consistency: không thể dùng 2PC/transaction phân tán một cách đơn giản, nên thường dùng event-driven eventual consistency. citeturn1search2turn1search6  
Để tránh “dual-write” (commit DB xong nhưng publish event fail, hoặc ngược lại), nên áp dụng **Transactional Outbox**: ghi business data + event vào outbox trong cùng transaction, rồi relay ra message broker. Pattern này được mô tả cụ thể cả ở microservices.io và AWS Prescriptive Guidance. citeturn4search0turn4search28 Debezium cũng có “outbox event router” như một cách CDC để đẩy outbox ra bus. citeturn7search2turn7search4

## Danh mục microservice MVP và hợp đồng giao tiếp

Microservices “đúng nghĩa” là suite các service nhỏ chạy process riêng, giao tiếp nhẹ (thường HTTP) và có thể deploy độc lập. citeturn1search0 Với MVP polyglot, ưu tiên tách theo business capability + bounded context như hướng dẫn Azure. citeturn1search5

### Bảng đặc tả service (MVP chốt AI Support + SLA Control)

| Service | Ngôn ngữ | Trách nhiệm “không lẫn” | DB sở hữu (logical DB per service) | Giao tiếp chính |
|---|---:|---|---|---|
| gateway-service | Go | Entry point, routing, rate limit, auth middleware, WebSocket/SSE fan-out | (không bắt buộc) Redis cho rate-limit/session cache | REST/HTTP cho FE; gRPC nội bộ (optional) |
| identity-service | Java | Tenant/workspace, RBAC, mapping user-to-role; tích hợp SSO/OIDC | PostgreSQL: `identity_db` | REST cho FE (qua gateway); gRPC nội bộ cho authz check |
| event-stream-service | Go | Ingest ticket events (webhook/API), normalize → publish bus; DLQ handling | PostgreSQL: `ingest_db` (source config + offsets) | REST ingest; publish NATS/Kafka |
| ai-brain-service | Python | LLM router, summarization, classification, risk score, retrieval (optional) | PostgreSQL: `ai_db` (prompt/model config + logs) + (optional) vector store | gRPC nội bộ từ orchestrator |
| agent-orchestrator-service | C# | State machine cho “Agent Run”; gọi AI Brain; gọi Rules/Workflow/Notification; retry/timeout | PostgreSQL: `orchestrator_db` | gRPC nội bộ; publish events |
| rules-policy-service | Java | SLA policy, escalation threshold, action allowlist, approval rules; policy versioning | PostgreSQL: `policy_db` | gRPC nội bộ + publish decision events |
| workflow-service | C# | Task board, assignment, approvals, SLA timers, escalation workflow | PostgreSQL: `workflow_db` | REST cho dashboard; gRPC nội bộ; publish workflow events |
| notification-service | Go | Send email/SMS/Slack/web push; template & retry; provider abstraction | PostgreSQL: `notify_db` | Consume events; REST cho test/admin; publish delivery events |
| audit-service | Java | Append-only audit log, explanation store, export API | PostgreSQL: `audit_db` (partitioning) + object storage cho long payload | Consume events; REST query/export |

**Lý do chốt gRPC nội bộ:** gRPC là framework RPC hiệu năng cao, phù hợp kết nối service-to-service và có sẵn health check/tracing/auth hooks. entity["organization","gRPC","rpc framework"] citeturn2search2  
**Lý do external ưu tiên REST:** web dashboard + external integrations thường dễ tương thích hơn qua HTTP/JSON; còn nội bộ cần contract-first + latency thấp thì gRPC hợp lý (và giảm “chatty I/O” nếu thiết kế proto tốt). citeturn1search36turn2search2  

**Lưu ý về API Gateway:** mô hình gateway giúp gom cross-cutting concerns (auth, routing, SSL termination…), nhưng tài liệu Microsoft cảnh báo gateway dễ “phình” thành monolithic aggregator nếu ôm quá nhiều aggregation logic. citeturn1search16 Vì vậy MVP nên giữ gateway mỏng: auth, routing, websocket hub; còn orchestration business nằm ở orchestrator/workflow.

## Thiết kế dữ liệu và database schema theo từng service

Nguyên tắc mặc định: **Database per service** (data private, service khác không query trực tiếp), đây là pattern cốt lõi để giảm coupling. citeturn1search6turn1search10  
Trong triển khai thật, “per service” có thể là **mỗi service một database** hoặc **mỗi service một schema + user + quyền** trong cùng cluster PostgreSQL (tối ưu vận hành giai đoạn đầu), nhưng vẫn phải giữ “ownership boundary”.

Dưới đây là schema gợi ý (đủ chi tiết để code-first hoặc DB-first), tập trung vào MVP AI Support + SLA.

### identity-service (`identity_db`)

Bảng lõi (RBAC + tenant + API clients):

- `tenants`(tenant_id PK, name, plan, status, created_at)  
- `users`(user_id PK, tenant_id FK, email, display_name, status, created_at)  
- `roles`(role_id PK, tenant_id FK, name, description)  
- `permissions`(perm_id PK, code, description)  
- `role_permissions`(role_id FK, perm_id FK, PK(role_id, perm_id))  
- `user_roles`(user_id FK, role_id FK, PK(user_id, role_id))  
- `oidc_identities`(user_id FK, issuer, subject, provider, PK(issuer, subject))  
- `api_clients`(client_id PK, tenant_id FK, name, secret_hash, scopes, status)  
- `api_tokens`(token_id PK, client_id FK, token_hash, expires_at, created_at)

Gợi ý: nếu tích hợp Keycloak, `oidc_identities` chỉ là mapping; authn nằm ở IdP, còn authz/RBAC app-level nằm ở đây. citeturn4search3turn4search9

### event-stream-service (`ingest_db`)

Mục tiêu: quản lý nguồn ingest và đảm bảo “nhận → chuẩn hóa → publish” có khả năng quan sát, retry, DLQ.

- `ingest_sources`(source_id PK, tenant_id, type, config_json, status)  
- `ingest_endpoints`(endpoint_id PK, source_id FK, auth_type, secret_hash, rate_limit)  
- `ingest_events_raw`(raw_id PK, source_id, received_at, headers_json, payload_json, dedupe_key, status)  
- `publish_attempts`(attempt_id PK, raw_id FK, bus_topic, published_at, status, error)  

Lưu ý: raw store giúp replay và debug; nếu cần nhẹ hơn, có thể chỉ lưu “failed events” + sampling.

### ai-brain-service (`ai_db`)

Mục tiêu: quản trị cấu hình model/prompt + log inference để audit/cost.

- `model_providers`(provider_id PK, name, endpoint, credential_ref, created_at)  
- `model_configs`(model_id PK, provider_id FK, model_name, params_json, cost_limits_json, status)  
- `prompt_templates`(prompt_id PK, name, version, system_prompt, tools_json, created_at)  
- `ticket_inferences`(infer_id PK, tenant_id, ticket_ref, model_id, prompt_id, input_hash, output_json, latency_ms, token_usage_json, created_at)  
- (optional) `embeddings` hoặc vector store riêng nếu làm retrieval/similar-ticket.

### agent-orchestrator-service (`orchestrator_db`)

Mục tiêu: lưu “Agent Run state” theo từng ticket; đây là nền cho audit và quan sát.

- `agent_runs`(run_id PK, tenant_id, trigger_event_id, ticket_ref, status, started_at, finished_at, risk_level, correlation_id)  
- `agent_steps`(step_id PK, run_id FK, step_type, status, started_at, finished_at, input_ref, output_ref, error)  
- `tool_calls`(call_id PK, run_id FK, step_id FK, tool_name, request_json, response_json, status, created_at)  
- `run_artifacts`(artifact_id PK, run_id FK, kind, content_json, created_at)  
- `processed_events`(event_id PK, processed_at)  — dùng làm dedupe vì bus delivery có thể at-least-once.

### rules-policy-service (`policy_db`)

Mục tiêu: SLA policy + policy versioning (để audit “lúc đó policy version nào?”).

- `sla_policies`(policy_id PK, tenant_id, name, version, calendar_json, rules_json, status, published_at)  
- `routing_policies`(policy_id PK, tenant_id, name, version, rules_json, status)  
- `action_policies`(policy_id PK, tenant_id, name, version, allowlist_json, approval_matrix_json, status)  
- `policy_evaluations`(eval_id PK, tenant_id, policy_id, input_hash, result_json, evaluated_at)

Nếu dùng engine:
- Drools phù hợp “business-rule management + rules engine” cho domain rules. citeturn4search1turn4search11  
- Hoặc OPA phù hợp “policy-as-code” để tách decision khỏi enforcement và unify policy trên nhiều tầng. citeturn4search2turn4search26

### workflow-service (`workflow_db`)

Mục tiêu: “task board + approvals + SLA timers”.

- `cases`(case_id PK, tenant_id, ticket_ref, title, priority, status, created_at, updated_at)  
- `tasks`(task_id PK, case_id FK, type, status, assignee_user_id, due_at, created_at, updated_at)  
- `task_events`(event_id PK, task_id FK, event_type, payload_json, created_at)  
- `approvals`(approval_id PK, task_id FK, approver_user_id, decision, decided_at, comment)  
- `sla_timers`(timer_id PK, case_id FK, metric, target_at, breached_at, state)  
- `outbox_events`(event_id PK, aggregate_type, aggregate_id, event_type, payload_json, created_at, published_at, status)

Workflow engine: nếu dùng Temporal/Camunda, `cases/tasks` có thể là read model; workflow history nằm trong engine. Durable execution được mô tả như “crash-proof execution”, hữu ích cho workflow dài và retry phức tạp. entity["company","Temporal","workflow orchestration company"] citeturn6search14turn6search9 Camunda cung cấp pattern/workflow BPMN cho approval flows như “four-eyes principle”. citeturn6search10turn6search3

### notification-service (`notify_db`)

- `channels`(channel_id PK, tenant_id, type, config_json, status)  
- `templates`(template_id PK, tenant_id, name, channel_type, body, variables_json)  
- `notification_requests`(req_id PK, tenant_id, source_event_id, channel_id, template_id, to_json, payload_json, status, created_at)  
- `delivery_attempts`(attempt_id PK, req_id FK, attempt_no, status, provider_response, attempted_at)  
- `processed_events`(event_id PK, processed_at)

### audit-service (`audit_db`)

Mục tiêu: append-only audit + query/export.

- `audit_events`(audit_id UUID PK, tenant_id, time, actor_type, actor_id, action, resource_type, resource_id, correlation_id, payload_json)  
- `audit_indexes` (tùy chọn) để tối ưu query: theo `resource_id`, `correlation_id`, `time`  
- partitioning theo thời gian (tháng/quý) nếu volume lớn.

Với agentic system, audit nên capture cả rủi ro OWASP: prompt injection, insecure output handling, excessive agency, model DoS… để điều tra “vì sao agent làm vậy”. entity["organization","OWASP","app security foundation"] citeturn0search2turn0search11

## Luồng xử lý chi tiết cho MVP AI Support + SLA Control

Mục tiêu luồng: **phát hiện ticket có nguy cơ “cháy SLA”** sớm, tự tạo escalation task và notify đúng người, nhưng vẫn giữ “human-in-the-loop” theo ngưỡng rủi ro (mô hình này cũng được nhấn mạnh trong nhiều nghiên cứu/quan sát về orchestration multi-agent: human-in-the-loop giúp hệ thống phù hợp kỳ vọng tổ chức). citeturn0search27turn3search24

### Chuẩn hóa event contracts

Khuyến nghị chuẩn hóa envelope theo CloudEvents 1.0 để dễ tích hợp/bảo trì khi số event tăng. citeturn7search1turn7search6

Ví dụ event (rút gọn để dễ implement):

```json
{
  "specversion": "1.0",
  "id": "evt_01H...",
  "source": "ingest/zendesk",
  "type": "sentinelflow.ticket.created",
  "time": "2026-03-31T10:12:00Z",
  "subject": "tenant/t_123/ticket/98765",
  "datacontenttype": "application/json",
  "data": {
    "tenant_id": "t_123",
    "ticket_id": "98765",
    "channel": "email",
    "customer_tier": "gold",
    "priority_hint": "unknown",
    "created_at": "2026-03-31T10:11:58Z",
    "text": "My payment failed but money deducted..."
  },
  "extensions": {
    "correlation_id": "corr_abc",
    "traceparent": "00-....",
    "tracestate": "..."
  }
}
```

Phần `traceparent/tracestate` đi theo W3C TraceContext; OpenTelemetry khuyến nghị dùng propagator mặc định dựa trên chuẩn này để nối trace xuyên hệ thống. citeturn1search3turn1search11

### Sequence xử lý (theo đúng service MVP bạn chốt)

**Bước nhận ticket**
1) `event-stream-service` nhận webhook/API từ nguồn ticketing → chuẩn hóa + publish `ticket.created`.  
2) Toàn bộ thao tác publish dùng outbox/relay (nếu ingest có DB update) để tránh dual-write. citeturn4search28turn4search0  

**Bước triage bằng agent**
3) `agent-orchestrator-service` consume `ticket.created` (at-least-once) → ghi `processed_events` để dedupe → tạo `agent_run`.  
4) Orchestrator gọi `ai-brain-service` qua gRPC để thực hiện:
   - tóm tắt ticket
   - phân loại intent/category
   - ước lượng urgency/risk (low/med/high)
   - đề xuất next actions (draft)  
   Các vendor support lớn mô tả triage như intent/language/sentiment/entity extraction để phục vụ routing và automation. citeturn3search13turn3search3  

**Bước SLA evaluation + policy gate**
5) Orchestrator gọi `rules-policy-service` để:
   - xác định SLA mục tiêu theo policy (calendar + tier + priority)
   - tính “time-to-first-response deadline”
   - quyết định escalation threshold & approval requirements  
   (SLA metrics phổ biến: time to first response, time to resolution, time in status). citeturn2search11turn2search7  

**Bước tạo workflow + notify**
6) Nếu “at risk”, orchestrator gọi `workflow-service` tạo `case` + `task(escalation)` với `due_at` (SLA deadline).  
7) `workflow-service` publish `workflow.task.created`.  
8) `notification-service` consume `workflow.task.created` → gửi Slack/Email/WebSocket ping người trực; ghi delivery attempts và publish `notification.delivered/failed`.  

**Bước audit và dashboard**
9) `audit-service` consume các event quan trọng (ticket.created, agent.run.completed, policy.evaluated, workflow.task.created, notification.delivered, approval.decided…) để ghi audit trail.  
10) `frontend-dashboard` hiển thị:
   - ticket summary + phân loại + lý do at-risk  
   - task board + nút approve/reassign/escalate  
   - timeline audit & trace link theo correlation_id  

### Guardrails bắt buộc cho tool-calling và tự động hóa

Để tránh agent “đi quá quyền”, thiết kế policy gate cần map trực tiếp vào OWASP Top 10 for LLM Apps, đặc biệt:
- Prompt Injection (đầu vào ticket/file có thể chứa chỉ thị độc hại),
- Insecure Output Handling (đưa output LLM vào downstream mà không validate),
- Model DoS (prompt gây tốn tài nguyên/chi phí),
- Excessive Agency (agent có quyền gọi tool quá rộng). citeturn0search2turn0search11

Cách triển khai guardrails “đủ production” trong MVP:
- **Tool allowlist theo tenant + role** (policy-service quyết định tool nào được gọi).  
- **Approval chain theo risk** (low-risk auto, mid/high require approval). Microsoft mô tả “AI approvals” như cách tự động hóa quyết định nhưng vẫn giữ human oversight khi cần. entity["company","Microsoft","software company"] citeturn3search24turn6search17  
- **Audit bắt buộc**: log input/output + tool call + policy decision + người approve.  
- **Cost guardrails**: token budget per run/per tenant, rate limit. (OWASP Model DoS gợi ý rủi ro này). citeturn0search2  

## Roadmap 3 tháng và 6 tháng theo phase “build được – demo được – vận hành được”

### Roadmap 3 tháng (MVP có demo end-to-end)

| Phase | Deliverables kỹ thuật | Deliverables sản phẩm (demo/ROI) |
|---|---|---|
| Nền móng | Repo mono + CI/CD, baseline service templates (Go/Java/C#/Python), OpenTelemetry propagation, contract proto + CloudEvents schema, bus (NATS JetStream) | Dashboard skeleton: login, ticket list, task board rỗng |
| Ingest + Workflow tối thiểu | event-stream ingest API + publish; workflow-service: cases/tasks/approvals; notification-service basic; audit-service append-only | Demo: tạo ticket mẫu → tạo task escalation thủ công → notify + audit trail |
| Agentic triage + SLA policy | ai-brain: summarization + intent + urgency; policy-service: SLA rules; orchestrator state machine; dedupe/at-least-once safe | Demo “wow”: ticket.created → agent triage → SLA at-risk → auto-create escalation task |
| Hardening + Observability + ROI | outbox pattern cho workflow/audit nếu publish; DLQ; dashboards KPI; export audit | ROI board: time-to-first-response prediction, số case at-risk prevented, triage time saved (ước lượng) |

Các phase này bám sát bài học từ thị trường: agent muốn lên enterprise phải có “visibility + control + ROI evidence”, tương tự định vị “control tower/command center” mà nhiều vendor đang nhấn mạnh. citeturn3search1turn5search3turn0search0

### Roadmap 6 tháng (từ MVP thành “module bán được”)

| Cụm nâng cấp | Nội dung | Lý do (gắn rủi ro/ROI) |
|---|---|---|
| Multi-tenancy + billing/quota | quota token/run, plan-based features, metering; module on/off | Giảm “unpredictable costs” & “agent sprawl” mà Gartner cảnh báo. citeturn0search0turn5search3 |
| Integrations chuẩn | Zendesk/Jira/Email ingest connectors; Slack/PagerDuty; webhook library | Support triage có giá trị nhất khi ingest đa kênh; Zendesk mô tả intelligent triage theo intent/sentiment/language đủ rộng để tích hợp automation. citeturn3search13turn3search0 |
| Governance framework | policy-as-code (OPA) hoặc rules versioning đầy đủ; evaluation; red-teaming prompt injection | Chuẩn bị cho compliance và giảm rủi ro OWASP LLM. citeturn4search2turn0search11 |
| Compliance alignment | mapping controls theo NIST AI RMF / ISO 42001; data retention; DLP | NIST AI RMF là khung quản trị rủi ro AI theo vòng đời; ISO/IEC 42001 là chuẩn hệ thống quản trị AI. entity["organization","NIST","us standards institute"] entity["organization","ISO","international standards body"] citeturn5search0turn5search1turn5search10 |
| Chuẩn hóa pháp lý theo thị trường mục tiêu | nếu bán EU: đánh giá nghĩa vụ theo AI Act (risk-based + transparency) | EU AI Act là khung pháp lý dựa trên mức rủi ro; transparency/risk management xuất hiện rõ trong nội dung chính thức. entity["organization","European Union","political union"] citeturn5search2turn5search31 |

Tóm lại, bản MVP service list bạn chốt đã “đúng xương sống”. Phần còn thiếu để biến nó thành sản phẩm enterprise-ready là: (1) **event contracts chuẩn (CloudEvents)**, (2) **outbox + idempotency** để event đáng tin, (3) **policy gate + approvals + audit** bám OWASP, (4) **observability + ROI board** để tránh rơi vào nhóm dự án agentic AI bị hủy vì “giá trị không rõ/kiểm soát yếu” như cảnh báo của Gartner và Reuters. citeturn5search3turn5search6turn0search2turn4search0