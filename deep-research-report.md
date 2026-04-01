# SentinelFlow AI: Nền tảng multi-agent điều hành vận hành doanh nghiệp theo thời gian thực

## Tóm tắt luận đề và giả thuyết sản phẩm

**SentinelFlow AI** có thể được định vị như một “**control tower** / hệ điều hành tác vụ” cho doanh nghiệp: hệ thống **đón sự kiện (event) từ nhiều nguồn**, để **agent phân tích–ra quyết định–tạo tác vụ–kích hoạt workflow** và **theo dõi kết quả theo thời gian thực**. Khác với chatbot/coplilot “hỏi–đáp”, hướng đi này bám sát định nghĩa về **agentic/multi-agent**: chia một mục tiêu lớn thành các bước, giao cho **agent chuyên biệt**, phối hợp theo một **quy trình có kiểm soát**. citeturn4view0turn4view1turn4view2

Điểm làm ý tưởng “đủ wow nhưng vẫn thực chiến” nằm ở chỗ: SentinelFlow không bán “chat”, mà bán **kết quả vận hành đo được** (SLA, MTTR, giảm thất thoát/chargeback, giảm backlog xử lý, tăng tỷ lệ tuân thủ) — thứ mà **agent** có thể tác động trực tiếp khi được cắm vào dữ liệu và workflow. citeturn5search23turn4view1turn6view1

Giả thuyết cốt lõi để tránh “agent demo đẹp nhưng không lên production” là: **mọi agent phải nằm trong một vòng kiểm soát** gồm (1) quan sát (observe) → (2) quyết định có ràng buộc (policy/guardrails) → (3) hành động có giới hạn quyền (least privilege) → (4) audit/trace đầy đủ → (5) đo ROI theo module. Lý do: chính các nhà phân tích và nhà cung cấp nền tảng đều nhấn mạnh “scale agent” bị chặn bởi **visibility, control, governance** và rủi ro bảo mật/chi phí không đoán trước. citeturn4view0turn6view3turn7view0turn4view2

## Xu hướng thị trường 2024–2026: từ copilot sang agentic và multi-agent

Dữ liệu xu hướng cho thấy “agent hóa” trong doanh nghiệp đang bước vào pha tăng tốc:

- entity["organization","Gartner","it research firm"] dự báo **40% ứng dụng doanh nghiệp** sẽ tích hợp **task‑specific AI agents vào cuối 2026**, tăng từ **<5% năm 2025**; đồng thời mô tả lộ trình tiến hóa từ “AI assistants” (phụ thuộc người dùng) sang “AI agents” (thực thi end‑to‑end), rồi tới **collaborative agents** và **agent ecosystems**. citeturn4view1  
- Gartner cũng xếp **multiagent systems** vào nhóm xu hướng công nghệ chiến lược cho 2026, nhấn mạnh lợi ích của **agent mô-đun, chuyên biệt** để tăng hiệu quả và **giảm rủi ro bằng cách tái dùng “proven solutions”** — đồng thời cảnh báo rủi ro mới: **security**, **integration complexity**, **unpredictable costs**, và **compounded error rates** khi số tương tác agent tăng. citeturn4view2turn4view0

Ở góc độ “tín hiệu thị trường”, các suite enterprise lớn đang chuyển từ “thêm chatbot” sang “đóng gói agentic apps / digital labor” và cùng hội tụ vào 3 chủ đề: **(1) agent thực thi hành động**, **(2) orchestration đa-agent**, **(3) control tower/command center + ROI dashboard** để quản trị. citeturn0news42turn6view1turn6view3turn5search15  

Một cách đọc thực dụng cho SentinelFlow: 2026 là thời điểm “agent” được chấp nhận rộng hơn, nhưng **tỷ lệ thất bại/không scale** cao nếu không có (a) ranh giới quyền hành động, (b) quan sát hoạt động agent, (c) gắn module vào KPI/ROI. Đây cũng là thông điệp nổi bật khi các nền tảng cạnh tranh nhấn mạnh “visibility & control” như điều kiện để scale AI agents. citeturn6view3turn4view0turn5search23

image_group{"layout":"carousel","aspect_ratio":"16:9","query":["AI agent control tower dashboard enterprise","multi-agent orchestration diagram enterprise","real-time operations dashboard alerts workflow","AIOps incident workflow dashboard"],"num_per_query":1}

## Bản đồ cạnh tranh và khoảng trống thị trường cho SentinelFlow

Các nền tảng cùng hướng “agentic enterprise” thường mạnh ở **một miền** (CRM, ITSM, ERP, automation) và tận dụng dữ liệu nội bộ của hệ sinh thái họ; vì vậy khoảng trống tiềm năng cho SentinelFlow nằm ở việc trở thành **vendor‑neutral orchestration + governance layer** chạy **xuyên nhiều hệ** (ticketing, payments, logistics, observability, data warehouse). citeturn6view1turn6view3turn0news42turn5search12turn1search16

Bảng dưới đây tóm tắt “điểm mạnh mặc định” của các nhóm đối thủ và gợi ý khe hở định vị:

| Nhóm nền tảng | Ví dụ tiêu biểu | “Vũ khí” của họ | Hàm ý khoảng trống để SentinelFlow khác biệt |
|---|---|---|---|
| Suite ERP/Finance/Back‑office nhúng agentic apps | entity["company","Oracle","enterprise software company"] | Đẩy agent vào quy trình nghiệp vụ chuẩn (invoice, procurement…), nhấn mạnh automation và ROI dashboard. citeturn0news42turn0search26 | SentinelFlow nên tập trung “cross‑domain”: nối dữ liệu–workflow từ nhiều hệ, không chỉ trong 1 suite; đồng thời làm governance/audit như lớp trung lập. |
| CRM + digital labor platform | entity["company","Salesforce","crm software company"] | Định vị “digital labor”, có **skills/actions** và đặc biệt nhấn mạnh **Command Center (observability) + visibility & control** để scale agent. citeturn6view2turn6view3 | SentinelFlow cần “agent observability” ngang tầm (timeline, trace, chi phí, quyết định) nhưng hướng vào ops/risk/support đa nguồn, không bị khóa trong CRM. |
| Workflow/ITSM platform thành “AI control tower” | entity["company","ServiceNow","workflow software company"] | Nhấn mạnh “AI agent control tower”, “AI Agent Orchestrator”, và agentic workforces cho IT ops, customer support, security. citeturn6view1turn6view0 | SentinelFlow có thể thắng ở tốc độ dựng “thin-slice demo” + tích hợp event streaming realtime + mô-đun risk/fraud/compliance ngoài ITSM. |
| SaaS agent platform cho citizen dev / agentic workflows | entity["company","Microsoft","technology company"] | Mô tả Copilot Studio như nền tảng SaaS để build agent và agentic workflows/multi-agent processes; nhấn mạnh kỷ luật đo lường, governance khi triển khai agent. citeturn5search15turn5search23 | SentinelFlow nên “ưu tiên production‑grade”: event-driven, audit trail, policy engine, và connector sâu (payments/logs/fulfillment) thay vì chỉ low-code chat. |
| Agentic automation (RPA + agent + tools + humans) | entity["company","UiPath","automation software company"] | Định vị Agent Builder/Maestro: phối hợp agents + robots + tools + people cho quy trình end‑to‑end. citeturn5search12turn5search16 | SentinelFlow có thể coi RPA/automation là “tool” phía dưới; tập trung lớp **decisioning + risk + audit** và orchestration realtime theo sự kiện. |
| Cloud AI agent runtime/agents | entity["company","Amazon Web Services","cloud services provider"] | Agents được mô tả như lớp orchestrate giữa model, data source/knowledge base, application và API actions; hỗ trợ trace để theo dõi rationale/actions/observations. citeturn1search16turn1search24 | SentinelFlow có thể “portable”: hỗ trợ nhiều model/provider, nhưng tạo khác biệt ở policy engine, tenant governance, audit/compliance và mô-đun ops/risk. |

Kết luận cạnh tranh: xu hướng đang hình thành “**agent control plane**” (observability, governance, identity, policy) như điều kiện để scale. SentinelFlow nếu muốn đứng vững nên coi **Audit + Policy + Observability** là **core product**, không phải tính năng phụ. citeturn6view3turn6view1turn4view2turn7view0

## Thiết kế giá trị thực chiến: ICP, use case, và mô hình ROI

Một bài học chung từ thị trường là: agent cần **được đóng gói theo module gắn KPI** (vì “agent chung chung” dễ thành chatbot). Gartner cũng nhấn mạnh multi-agent “augment human work”, không thay thế hoàn toàn; giá trị nằm ở phối hợp human‑AI và tự động hóa từng phần nhiệm vụ. citeturn4view0turn4view1

### Chân dung khách hàng mục tiêu phù hợp nhất

SentinelFlow “fit” nhất với tổ chức có 3 đặc trưng:

- **Nhiều sự kiện realtime** (ticket, đơn hàng, thanh toán, log hệ thống, cảnh báo fraud, biến động tồn kho).  
- **Latency quyết định quan trọng** (trễ escalation → cháy SLA; trễ chặn gian lận → mất tiền; trễ xử lý sự cố → downtime).  
- **Yêu cầu kiểm soát/audit** (tài chính, bảo mật, compliance, quy trình có approval).  

Điều này tương thích với cách các nền tảng lớn đang đóng gói agent cho finance/HR/supply chain/CX, và cách ITSM/workflow định vị agent như “digital workforce” có người giám sát. citeturn0news42turn6view0turn6view1turn6view2

### Use case “dễ bán” theo logic ROI

Thay vì liệt kê quá rộng, nên chốt 3 “đầu kéo” mà CFO/COO nhìn thấy ngay:

**Support & SLA control (AI Support + AI Workflow)**  
Value driver: giảm SLA breach, giảm backlog, tăng tốc phân loại & escalation. “Scale agent” ở CSKH có bằng chứng thực tế: ví dụ Salesforce nêu các chỉ số như giảm handle time và tỷ lệ tự xử lý một phần tương tác (tùy khách hàng), cho thấy câu chuyện ROI có thể kể được nếu có observability và action library. citeturn6view3

**Fraud/Risk scoring (AI Fraud/Risk + Policy + Case Management)**  
Value driver: giảm thất thoát/chargeback, giảm false positive nhờ “risk + policy + human approval”. Đây là mảng cần audit/trace mạnh và “excessive agency” phải bị chặn bằng policy + approval. citeturn7view0turn4view0

**Ops incident & anomaly (AI Ops + Incident workflow)**  
Value driver: giảm MTTR, giảm downtime, tự động hóa bước triage/correlate. Ở các đội security/ops, mô hình “agent làm Tier-1/Tier-2” đang được ghi nhận: có doanh nghiệp cybersecurity dùng nhiều agent để tự động một phần công việc SOC và tiết kiệm chi phí/giờ công; nhưng vẫn nhấn mạnh cần human oversight cho ca phức tạp hoặc rủi ro cao. citeturn0news45

### Khung KPI/ROI nên “đóng gói” ngay trong sản phẩm

Một điểm mạnh nên học từ thị trường là biến ROI thành **dashboard bắt buộc** (không chỉ slide). Việc các nhà cung cấp nhấn mạnh ROI dashboard/observability phản ánh đây là thứ khách hàng đòi hỏi khi agent bắt đầu tự hành động. citeturn0news42turn6view3turn5search23

Gợi ý khung đo (dùng để thiết kế telemetry & schema dữ liệu ngay từ đầu):

| Module | KPI vận hành | KPI tài chính | Dấu hiệu “agent làm quá tay” cần guardrail |
|---|---|---|---|
| Support/SLA | % SLA breach, time-to-first-response, backlog theo priority | cost/ticket, tiết kiệm giờ xử lý Tier‑1 | escalation spam, phân loại sai hàng loạt → phải có sampling & approval |
| Ops/Incident | MTTR, MTTD, số incident lặp lại, giảm alert noise | chi phí downtime ước tính, cost of on-call | auto-remediation sai → phải có playbook giới hạn và “kill switch” |
| Fraud/Risk | chargeback rate, detection rate, false positive rate | thất thoát ngăn chặn, chi phí điều tra | chặn nhầm hàng loạt → policy engine + human-in-the-loop |
| Compliance/Audit | thời gian chuẩn bị audit, coverage log | rủi ro phạt/vi phạm | thiếu trace/thiếu giải trình → audit trail bắt buộc |

Các rủi ro kiểu “agent tự ý hành động” phù hợp với nhóm rủi ro “Excessive Agency” và “Overreliance” trong OWASP Top 10 for LLM Applications, vì vậy cần đưa guardrail thành yêu cầu thiết kế ngay từ MVP. citeturn7view0

## Kiến trúc tham chiếu và ranh giới microservice để “tách đẹp” nhưng không thành distributed monolith

Microservice đúng nghĩa không phải “cắt nhỏ cho vui”, mà là thiết kế thành **tập hợp service nhỏ**, chạy **process riêng**, giao tiếp qua cơ chế nhẹ (thường HTTP) và **độc lập deploy**. citeturn3search0  
Do đó, SentinelFlow muốn “tách microservice đẹp” cần bám vào **ranh giới năng lực nghiệp vụ** (bounded context) và **quyền sở hữu dữ liệu theo service**. citeturn3search5turn3search11turn3search8  

### Bố cục kiến trúc nên dùng: Control plane và Execution plane

Một cách tách “đúng chất enterprise agent” là chia 2 mặt phẳng:

**Control plane (quản trị & kiểm soát)**  
- Identity/IAM, RBAC/tenant.  
- Policy/rules (cái gì được làm, khi nào cần approval).  
- Audit/trace log (giải trình).  
- Observability (metrics, cost, quality).  

**Execution plane (thực thi & realtime)**  
- Event ingestion/stream processing (nhận sự kiện).  
- Agent runtime/orchestrator (điều phối swarm).  
- Tool/action execution (gọi API, tạo task, gửi cảnh báo).  
- Workflow engine (approval chain, SLA, state machine).  

Cách tách này phản ánh đúng “điểm nghẽn” của agentic AI ở enterprise: không phải thiếu model, mà thiếu **visibility/control/governance** để scale. citeturn6view3turn6view1turn4view2turn4view0

### Event-driven là “xương sống” của SentinelFlow

Vì SentinelFlow nhắm tới “theo dõi realtime”, kiến trúc nên ưu tiên **event streaming**: capture event từ các nguồn (DB, ticketing, payment gateway, logs), cho nhiều consumer phản ứng song song. Apache Kafka mô tả event streaming như việc “capture dữ liệu realtime từ nguồn sự kiện” và xử lý theo dòng. citeturn3search2  
Nếu chọn NATS, JetStream nhấn mạnh khả năng vừa “queueing” vừa “streaming” với replay theo nhu cầu — rất hợp cho việc **replay sự kiện** khi debug agent hoặc audit. citeturn3search3  

### Workflow engine nên được coi là core, không phải addon

Agent “thực chiến” thường phải chạy quy trình nhiều bước, dài hơi, có retry, có human-in-the-loop. Đây là chỗ mà một workflow/durable execution engine giúp tránh tự viết lại logic chống lỗi. Temporal định nghĩa “durable execution” là “crash‑proof execution” (thực thi chống crash), hữu ích cho các workflow kéo dài và chịu lỗi. citeturn2search15turn2search36

### Gợi ý ranh giới microservice theo năng lực

Để vừa “wow” vừa khả thi trong MVP, nên chia theo năng lực, đồng thời gộp những phần dễ tạo “distributed monolith” lại trong giai đoạn đầu.

| Nhóm năng lực | Service đề xuất | Lý do “tách đẹp” | Citation nền về pattern |
|---|---|---|---|
| Edge & routing | gateway-service | gom cross-cutting (rate limit, routing, auth passthrough) | API gateway là pattern phổ biến trong microservices. citeturn3search7 |
| Identity & tenant | identity-service | enterprise bắt buộc; tách để kiểm soát quyền tool/agent theo tenant | microservice boundaries cần tránh sai lệch consistency và xác định boundary rõ. citeturn3search1turn3search22 |
| Event ingestion | event-stream-service | tách rõ “data plane” ingest/consume; scale theo throughput | event streaming platform giúp các chức năng phản ứng realtime. citeturn3search37turn3search2 |
| Agent orchestration | agent-orchestrator-service | đây là “trái tim” swarm; tách để tiến hóa nhanh mô hình agent | nhiều framework nhấn mạnh orchestration cho workflow stateful/long-running. citeturn1search4turn1search5 |
| AI brain (LLM/tools/router) | ai-brain-service | tách riêng để đổi model/provider, tối ưu prompt/tool, kiểm soát cost | mô tả agent như lớp orchestrate model + KB + APIs. citeturn1search16turn1search34 |
| Workflow | workflow-service | chỗ đặt SLA, approval chain, task state | durable workflow giúp đơn giản hóa logic chịu lỗi. citeturn2search15turn2search36 |
| Policy & rules | rules-policy-service | guardrails + compliance; giảm “excessive agency” | Gartner & OWASP đều coi risk/guardrail là trọng yếu. citeturn4view0turn7view0 |
| Audit & tracing | audit-service | bắt buộc cho enterprise; tạo “explainability timeline” | Bedrock Agents mô tả trace gồm rationale/actions/observations để hiểu agent. citeturn1search24 |

Các nguyên tắc dữ liệu khi tách: **mỗi service sở hữu dữ liệu của mình**, không cho service khác query trực tiếp; thay vào đó dùng API hoặc event. Đây là “database per service” và “data sovereignty per microservice” để giữ loose coupling. citeturn3search8turn3search11turn3search14

image_group{"layout":"carousel","aspect_ratio":"16:9","query":["event-driven microservices architecture diagram kafka workflow","AI agent architecture tools actions trace audit diagram","workflow orchestration Temporal architecture diagram","multi-tenant SaaS microservices architecture diagram"],"num_per_query":1}

### Nhận xét về polyglot microservices (Python + Go + Java + C#)

Hướng polyglot “đẹp portfolio” nhưng sẽ phát sinh chi phí vận hành: build pipeline, observability, security patching, và chuẩn hóa contract. Vì vậy, để giữ tính “thực chiến”, nên chuẩn hóa:

- **Contract**: ưu tiên gRPC/Protobuf cho service-to-service, REST cho external API (API Gateway).  
- **Telemetry**: trace id xuyên chuỗi (correlation id) và “agent run id” để audit.  
- **Policy**: mọi tool/action phải qua policy layer trước khi thực thi (giảm rủi ro Excessive Agency). citeturn7view0turn3search0turn3search1

## Governance, security, compliance: điều kiện bắt buộc để agent “được phép” tự hành động

Điểm khác biệt giữa agent demo và agent enterprise là **security & governance**. Gartner nêu rõ MAS tạo ra rủi ro mới (security, cost unpredictability, compounded errors). citeturn4view0  
OWASP Top 10 for LLM Applications liệt kê trực diện các rủi ro kiểu enterprise sẽ hỏi ngay: **Prompt Injection**, **Insecure Output Handling**, **Supply Chain Vulnerabilities**, **Sensitive Information Disclosure**, và đặc biệt **Excessive Agency** (cấp quá nhiều quyền tự hành động) và **Overreliance** (tin output mà không kiểm chứng). citeturn7view0

### Guardrail blueprint cho SentinelFlow (thiết kế theo “default safe”)

Một blueprint thực dụng là “**permissioned autonomy**”:

- **Tool allowlist + scoped credentials**: agent chỉ gọi được các actions đã đăng ký; mỗi action chạy dưới một service account giới hạn quyền theo tenant/module. (Đây là cách giải bài toán “Excessive Agency”.) citeturn7view0  
- **Human-in-the-loop theo ngưỡng rủi ro**: low-risk auto; medium-risk yêu cầu approve; high-risk bắt buộc dual approval. Tinh thần “augment human work” thay vì thay thế hoàn toàn người là nhất quán với khuyến nghị về multi-agent. citeturn4view0  
- **Trace/Audit bắt buộc**: lưu “agent rationale → actions → observations → outcome” theo từng run để điều tra và cải tiến. Bedrock Agents mô tả trace có cả prompt, rationale, action calls và outputs ở mỗi bước. citeturn1search24turn1search16  
- **Budget & rate controls**: giới hạn token/cost theo tenant, theo workflow, theo burst; vì Gartner cảnh báo “unpredictable costs”. citeturn4view0  

### Neo theo khung quản trị rủi ro chuẩn hóa

Hai khung có thể dùng để “nói chuyện với enterprise” (đặc biệt khi bán vào thị trường có yêu cầu tuân thủ):

- entity["organization","NIST","us standards institute"] AI RMF 1.0 là khung quản trị rủi ro AI theo vòng đời, nhấn mạnh quản trị để tăng trustworthiness và quản lý tác động tiêu cực/không mong đợi. citeturn1search3turn1search9  
- entity["organization","ISO","standards body"] ISO/IEC 42001 định nghĩa yêu cầu và hướng dẫn để thiết lập, vận hành và cải tiến **AI management system** trong tổ chức, phù hợp để đóng gói SentinelFlow như “enterprise-ready”. citeturn2search1  

Nếu nhắm thị trường châu Âu hoặc khách hàng chịu ảnh hưởng quy định EU, entity["organization","European Union","political union"] AI Act được mô tả là khung pháp lý AI theo cách tiếp cận dựa trên mức độ rủi ro và có các nghĩa vụ minh bạch (transparency) cho một số trường hợp sử dụng. citeturn2search0turn2search16  

## Roadmap triển khai MVP 3 tháng và mở rộng 6 tháng

Gartner mô tả rõ “agentic AI journey” theo giai đoạn; vì vậy roadmap nên theo chiến lược **thin-slice end-to-end**: chọn 1–2 use case có event → quyết định → workflow → audit → ROI dashboard chạy thật. citeturn4view1turn4view0  

### MVP 3 tháng: demo “đã thấy operating system”

MVP nên cố tình bám vào thứ khiến enterprise tin tưởng: **control + audit + workflow**, không chỉ model.

| Thành phần MVP | Cốt lõi cần có | Lý do đưa vào MVP |
|---|---|---|
| Event ingestion (ticket/transaction/log mẫu) | event-stream-service + schema chuẩn + replay | Realtime + replay để debug & audit; phù hợp mô hình event streaming. citeturn3search2turn3search3 |
| Agent swarm tối thiểu | Watcher → Analyst → Decision → Action + Audit | Multi-agent giúp chia nhiệm vụ; đúng mô tả MAS: agent chuyên biệt cho từng bước. citeturn4view0 |
| Workflow board + approvals | tạo task/escalation/approval chain | “Hành động có kiểm soát” là điểm khác biệt so với copilot. citeturn2search15turn6view1 |
| Audit timeline + trace | run history, inputs/outputs, quyết định, ai approve | Đây là yêu cầu then chốt để scale; thị trường nói thẳng “visibility & control”. citeturn6view3turn1search24 |
| ROI dashboard v1 | số ticket được triage, SLA risk prevented, time saved | Các vendor đang đẩy ROI/observability thành trung tâm. citeturn0news42turn6view3turn5search23 |

Demo kịch bản nên chọn đúng “cú wow” mà vẫn thực tế: ticket có nguy cơ cháy SLA → agent triage, chấm urgency, đối chiếu policy SLA, tạo escalation task, gửi notification, ghi audit trail. Câu chuyện này ăn khớp các mô-típ “agentic workforce” và “AI control tower” mà thị trường đang quảng bá. citeturn6view1turn6view0turn4view1  

### Mở rộng 6 tháng: từ demo thành SaaS module hóa

Sau khi MVP chạy end‑to‑end, 6 tháng tiếp theo tập trung vào “tính bán được”:

| Cụm mục tiêu | Nâng cấp cụ thể | Giá trị thương mại |
|---|---|---|
| Multi-tenancy & packaging | quota theo tenant, module on/off, usage metering | Bật/tắt agent theo nhu cầu → đúng mô hình “task-specific agents” tăng nhanh. citeturn4view1 |
| Integration depth | connector phổ biến (Zendesk/Jira/Stripe-like/payments/logs), webhook/CDC | Càng nhiều nguồn event, SentinelFlow càng giống “operating system” hơn chatbot. citeturn3search2turn1search16 |
| Policy & compliance hardening | rule engine mạnh, approval matrix, retention/audit policies | Giải rủi ro OWASP + yêu cầu quản trị theo NIST/ISO. citeturn7view0turn1search3turn2search1 |
| Agent observability nâng cao | agent evaluation, drift theo thời gian, cost guardrails, replay/sandbox | Thị trường coi “visibility & control” là blocker lớn nhất khi scale. citeturn6view3turn5search23 |

Nếu phải chốt “tuyên bố khác biệt” cho roadmap: **SentinelFlow không cạnh tranh bằng số lượng agent**, mà cạnh tranh bằng **khả năng vận hành agent an toàn, đo được ROI, audit được, và tích hợp đa nguồn theo realtime** — đúng các mối quan tâm Gartner nêu ra cho MAS và đúng những gì các platform lớn đang tập trung để vượt qua giai đoạn “pilot-to-production”. citeturn4view0turn4view2turn6view3turn7view0