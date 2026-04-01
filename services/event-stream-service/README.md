# event-stream-service

## Overview

`event-stream-service` la Go execution-plane service chiu trach nhiem nhan ticket events tu external systems, normalize thanh CloudEvents va publish len NATS JetStream.

## Responsibilities

- nhan webhook hoac API ingest
- validate payload va authenticate inbound source
- normalize ve event schema noi bo
- luu raw event + outbox trong `ingest_db`
- publish event len NATS JetStream
- xu ly dedupe, retry, DLQ handoff

## Non-Responsibilities

- khong evaluate SLA
- khong goi AI
- khong tao workflow tasks
- khong thuc hien notification

## Dependencies

- PostgreSQL `ingest_db`
- NATS JetStream
- JSON schema validators
- optional secret store cho inbound webhook secrets

## Data Ownership

### Main Tables

- `ingest_sources`
- `ingest_endpoints`
- `ingest_events_raw`
- `outbox_events`
- `publish_attempts`

## Contracts

### Inbound REST

- `POST /internal/ingest/tickets`
- `POST /internal/ingest/webhooks/{source}`
- `POST /internal/replay/{rawId}`

### Published Events

- `sf.ticket.created.v1`
- `sf.ticket.updated.v1`
- `sf.ticket.comment.added.v1`
- `sf.ingest.dlq.raised.v1`

## Boundary Rules

- raw payload la external concern, normalized payload la internal contract
- moi publish tu DB state phai di qua outbox
- event `type` va payload schema phai versioned
- khong truyen payload external nguyen ban cho downstream services

## Folder Layout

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

## Local Setup

1. Tao `go.mod`.
2. Add HTTP server va source auth middleware.
3. Tao DB schema cho raw events + outbox.
4. Add CloudEvent builder.
5. Add outbox publisher worker.
6. Tao durable publisher toi JetStream.

## Environment Variables

- `EVENT_STREAM_HTTP_PORT`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `NATS_URL`
- `NATS_STREAM_TICKETS`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- log raw ingest result voi `source`, `dedupe_key`, `event_id`
- metrics:
  - ingest request rate
  - publish success/failure
  - outbox lag
  - DLQ count

## MVP TODO

- one source adapter demo
- CloudEvents envelope generation
- outbox relay worker
- replay endpoint cho failed raw events
- DLQ subject strategy

## Risks To Avoid

- publish len bus truoc khi DB commit
- khong co idempotency key
- schema normalized thay doi ma khong versioning
