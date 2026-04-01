# notification-service

## Overview

`notification-service` la Go service chuyen workflow events thanh delivery actions qua email, Slack, webhook hoac channel khac.

## Responsibilities

- consume workflow events can notify
- render templates theo channel
- route den provider adapter phu hop
- retry va theo doi delivery attempts
- publish delivery result events

## Non-Responsibilities

- khong decide escalation co can ton tai hay khong
- khong own workflow state
- khong own user authz
- khong doc truc tiep `workflow_db`

## Dependencies

- PostgreSQL `notify_db`
- NATS JetStream
- SMTP hoac Slack webhook provider
- optional secret store

## Data Ownership

### Main Tables

- `channels`
- `templates`
- `notification_requests`
- `delivery_attempts`
- `processed_events`

## Contracts

### Consumed Events

- `sf.workflow.task.created.v1`
- `sf.workflow.approval.required.v1`
- `sf.workflow.escalated.v1`

### Published Events

- `sf.notification.delivered.v1`
- `sf.notification.failed.v1`

### Optional Admin APIs

- `POST /internal/notifications/preview`
- `POST /internal/notifications/test`

## Boundary Rules

- service nay chi chiu trach nhiem delivery
- idempotency phai dua tren business event id
- template rendering logic ownership nam tai day
- provider response chi luu summary, khong luu secrets

## Folder Layout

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

## Local Setup

1. Tao `go.mod`.
2. Add JetStream consumer.
3. Tao template engine.
4. Tao one mock email provider va one Slack adapter.
5. Add DB schema cho requests va attempts.
6. Add retry worker.

## Environment Variables

- `NOTIFICATION_HTTP_PORT`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `NATS_URL`
- `SMTP_HOST`
- `SMTP_USERNAME`
- `SMTP_PASSWORD`
- `SLACK_WEBHOOK_URL`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- log delivery result voi `request_id`, `channel`, `provider`, `correlation_id`
- metrics:
  - delivery success rate
  - retry count
  - provider latency
  - dead-letter count

## MVP TODO

- preview template endpoint
- log-only provider cho local dev
- email mock sender
- delivery result events

## Risks To Avoid

- duplicate sends khi redelivery
- provider-specific payload leak vao domain model
- khong version templates
