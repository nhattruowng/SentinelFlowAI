CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE sla_policies (
    policy_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    name VARCHAR(120) NOT NULL,
    version INTEGER NOT NULL,
    calendar_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    rules_json JSONB NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'draft',
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name, version)
);

CREATE TABLE routing_policies (
    policy_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    name VARCHAR(120) NOT NULL,
    version INTEGER NOT NULL,
    rules_json JSONB NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'draft',
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name, version)
);

CREATE TABLE action_policies (
    policy_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    name VARCHAR(120) NOT NULL,
    version INTEGER NOT NULL,
    allowlist_json JSONB NOT NULL DEFAULT '[]'::JSONB,
    approval_matrix_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'draft',
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name, version)
);

CREATE TABLE policy_evaluations (
    evaluation_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    policy_domain VARCHAR(32) NOT NULL,
    policy_id UUID,
    policy_version INTEGER,
    input_hash VARCHAR(128) NOT NULL,
    decision_json JSONB NOT NULL,
    evaluated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_policy_evaluations_tenant_domain_time ON policy_evaluations (tenant_id, policy_domain, evaluated_at DESC);

