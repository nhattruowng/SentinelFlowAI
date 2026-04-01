# Database Organization

Moi service so huu logical database rieng:

- `identity_db`
- `ingest_db`
- `ai_db`
- `orchestrator_db`
- `policy_db`
- `workflow_db`
- `notify_db`
- `audit_db`

Quy uoc migration:

- `db/<logical_db>/migrations/000001_init_schema.sql`
- `db/<logical_db>/migrations/000002_add_<feature>.sql`
- `db/<logical_db>/seeds/seed_dev.sql`
- `db/<logical_db>/seeds/seed_demo.sql`

Nguyen tac:

- Khong join cross-service DB
- Cross-service data exchange chi qua event, gRPC, REST facade
- Event publish tu DB change phai di qua outbox pattern
- Consumer phai co `processed_events` hoac idempotency key store
