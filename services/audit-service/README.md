# audit-service

## Overview

`audit-service` la Java Spring Boot control-plane service luu append-only audit trail cho moi action quan trong trong SentinelFlow AI.

## Responsibilities

- consume business events quan trong
- map event thanh audit record
- query timeline theo ticket, case, correlation id, resource
- export audit data cho compliance hoac investigation
- enforce retention va partition strategy

## Non-Responsibilities

- khong tro thanh event bus
- khong tro thanh analytics warehouse tong quat
- khong own workflow state
- khong sua doi business records nguon

## Dependencies

- PostgreSQL `audit_db`
- NATS JetStream
- Spring Boot query APIs
- optional object storage cho large exports

## Data Ownership

### Main Tables

- `audit_events`
- `audit_export_jobs`

## Contracts

### Consumed Events

- `sf.ticket.created.v1`
- `sf.ticket.triaged.v1`
- `sf.policy.evaluated.v1`
- `sf.workflow.*.v1`
- `sf.notification.*.v1`

### Query APIs

- `ListAuditEvents`
- `GetResourceTimeline`
- `ExportAudit`

### Optional Events

- publish `sf.audit.export.ready.v1`

## Boundary Rules

- audit record la append-only
- khong cho cap nhat record sau khi ghi
- query phai optimize theo `tenant_id`, `correlation_id`, `time`
- audit payload phai den du de explain, nhung khong luu secrets

## Folder Layout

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

## Local Setup

1. Scaffold Spring Boot project.
2. Add partition-friendly migration schema.
3. Add generic CloudEvent consumer.
4. Tao audit mapper abstraction.
5. Add query APIs cho timeline.
6. Add CSV export job placeholder.

## Environment Variables

- `SPRING_PROFILES_ACTIVE`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `NATS_URL`
- `GRPC_PORT`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- log ingest mapping errors voi event type va event id
- metrics:
  - audit write throughput
  - query latency
  - export job count
  - consumer lag

## MVP TODO

- query theo correlation id
- resource timeline endpoint
- CSV export
- monthly partition strategy

## Risks To Avoid

- luu payload qua lon khong retention
- cho phep update hoac delete audit rows
- bien audit-service thanh dashboard read model tong hop
