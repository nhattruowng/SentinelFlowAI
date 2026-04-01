# SentinelFlow AI

SentinelFlow AI la mono-repo cho nen tang multi-agent AI theo kien truc microservice, event-driven, phuc vu bai toan AI Support + SLA Control.

## Muc tieu MVP

- Nhan ticket event tu external systems
- Triage bang AI agent
- Evaluate policy + SLA truoc action rui ro
- Tao workflow escalation
- Gui notification
- Ghi audit trail bat buoc
- Hien thi dashboard va realtime status qua frontend

## Stack chinh

- Frontend: React + TailwindCSS
- Go: gateway, event-stream, notification
- Java: identity, rules-policy, audit
- C#: agent-orchestrator, workflow
- Python: ai-brain
- PostgreSQL, Redis, NATS JetStream, Keycloak
- gRPC + Protobuf noi bo, REST cho external/frontend
- OpenTelemetry + Prometheus + Grafana
- Docker + Docker Compose

## Diem bat dau

- Blueprint trien khai day du: [docs/blueprints/sentinelflow-implementation-blueprint.md](/D:/SentinelFlowAI/docs/blueprints/sentinelflow-implementation-blueprint.md)
- Compose infra local: [infra/compose/docker-compose.yml](/D:/SentinelFlowAI/infra/compose/docker-compose.yml)
- Proto conventions: [proto/README.md](/D:/SentinelFlowAI/proto/README.md)
- Database organization: [db/README.md](/D:/SentinelFlowAI/db/README.md)

## Local next step

1. Khoi dong infra bang Docker Compose.
2. Tao proto contracts `common`, `ai`, `policy`, `workflow`, `identity`.
3. Scaffold `event-stream-service`, `agent-orchestrator-service`, `workflow-service`, `gateway-service` truoc.
4. Mock `identity-service` va `notification-service` de demo luong ticket -> triage -> task -> notify.
