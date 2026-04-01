# rules-policy-service

## Overview

`rules-policy-service` la Java Spring Boot control-plane service dong vai tro policy decision point cho SLA, routing va risky actions.

## Responsibilities

- evaluate SLA deadlines theo priority, tier, queue
- xac dinh approval requirement
- enforce action allowlist or denylist
- evaluate routing hints neu can
- cung cap policy versioning va explainability

## Non-Responsibilities

- khong trigger workflow side effects thay cho orchestrator
- khong own authz permissions
- khong own task state
- khong call notification providers

## Dependencies

- PostgreSQL `policy_db`
- optional rule engine hoac policy-as-code engine
- gRPC server stack

## Data Ownership

### Main Tables

- `sla_policies`
- `routing_policies`
- `action_policies`
- `policy_evaluations`

## Contracts

### gRPC

- `EvaluateSla`
- `EvaluateActionPolicy`
- `EvaluateRouting`
- `GetActivePolicySet`

### REST via Gateway

- `GET /api/v1/admin/policies`
- `POST /api/v1/admin/policies/sla`
- `POST /api/v1/admin/policies/action`
- `POST /api/v1/admin/policies/publish`

### Events

- publish `sf.policy.evaluated.v1`
- publish `sf.policy.version.published.v1`

## Boundary Rules

- policy definition va evaluation ownership phai nam tai day
- orchestrator va workflow chi consume decision, khong duplicate rule
- response phai include `policy_version`, `decision_reason`, `approval_required`

## Folder Layout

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

## Local Setup

1. Scaffold Spring Boot project.
2. Add policy repository va migrations.
3. Tao evaluator abstraction.
4. Add gRPC surface.
5. Seed one MVP SLA policy set.
6. Add explain payload tests.

## Environment Variables

- `SPRING_PROFILES_ACTIVE`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `GRPC_PORT`
- `POLICY_CACHE_TTL`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- log policy decisions voi `policy_version`, `decision_code`, `tenant_id`
- metrics:
  - evaluation latency
  - approval_required ratio
  - policy cache hit ratio

## MVP TODO

- priority-based SLA deadline
- approval threshold by risk score
- explain decision payload
- active policy set lookup

## Risks To Avoid

- hardcode policy rules trong orchestrator
- change policy khong versioning
- silent fallback khi khong tim thay policy
