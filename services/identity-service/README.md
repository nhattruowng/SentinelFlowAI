# identity-service

## Overview

`identity-service` la Java Spring Boot control-plane service, so huu tenant, RBAC, principal mapping va authz checks cho toan he thong.

## Responsibilities

- quan ly tenants, users, roles, permissions
- map user va service client vao app-level permissions
- cung cap authz decision qua gRPC
- dong bo metadata identity voi Keycloak neu can
- expose admin APIs qua gateway

## Non-Responsibilities

- khong lam IdP thay cho Keycloak
- khong triage ticket
- khong evaluate SLA/policy
- khong so huu workflow approval business logic

## Dependencies

- PostgreSQL `identity_db`
- Keycloak admin API hoac OIDC metadata
- Spring Security
- gRPC server stack

## Data Ownership

### Main Tables

- `tenants`
- `users`
- `roles`
- `permissions`
- `user_roles`
- `role_permissions`
- `oidc_identities`
- `api_clients`

## Contracts

### gRPC

- `CheckPermission`
- `GetUserProfile`
- `ListTenantRoles`
- `ListTenantUsers`

### REST via Gateway

- `GET /api/v1/auth/me`
- `GET /api/v1/admin/tenants`
- `POST /api/v1/admin/roles`
- `POST /api/v1/admin/users/{userId}/roles`

### Events

- publish `sf.identity.role.updated.v1`
- publish `sf.identity.user.synced.v1`

## Boundary Rules

- authn token validation co the o gateway, nhung authz ownership phai o service nay
- service khac khong duoc parse role mapping rieng roi tu quyen
- moi permission matrix phai duoc versioning hoac traceable

## Folder Layout

```text
services/identity-service/
  src/main/java/com/sentinelflow/identity/
    config/
    controller/
    grpc/
    domain/
    application/
    infrastructure/
    repository/
    security/
  src/main/resources/
    application.yml
    db/migration/
  src/test/java/com/sentinelflow/identity/
  deployments/docker/
  docs/
  build.gradle
  Dockerfile
  README.md
```

## Local Setup

1. Scaffold Spring Boot project.
2. Cau hinh Flyway hoac Liquibase.
3. Tao domain models cho tenant, role, permission.
4. Tao gRPC server cho authz checks.
5. Add Keycloak client adapter.
6. Seed dev tenant + admin role.

## Environment Variables

- `SPRING_PROFILES_ACTIVE`
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `KEYCLOAK_BASE_URL`
- `KEYCLOAK_REALM`
- `KEYCLOAK_CLIENT_ID`
- `KEYCLOAK_CLIENT_SECRET`
- `GRPC_PORT`
- `OTEL_EXPORTER_OTLP_ENDPOINT`

## Observability

- structured logs voi `tenant_id`, `principal_id`, `correlation_id`
- metrics:
  - authz request latency
  - permission cache hit ratio
  - sync failure count

## MVP TODO

- tenant bootstrap flow
- role-permission CRUD
- `CheckPermission` gRPC
- user profile lookup
- seed demo roles `sf-admin`, `sf-operator`, `sf-auditor`

## Risks To Avoid

- de authz logic bi duplicate o gateway hoac workflow
- dong bo Keycloak 2 chieu qua som lam tang complexity
- hardcode tenant roles trong code
