CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE model_providers (
    provider_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL UNIQUE,
    provider_type VARCHAR(50) NOT NULL,
    endpoint TEXT,
    credential_ref VARCHAR(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE model_configs (
    model_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    provider_id UUID NOT NULL REFERENCES model_providers(provider_id),
    model_name VARCHAR(150) NOT NULL,
    params_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    cost_limits_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (provider_id, model_name)
);

CREATE TABLE prompt_templates (
    prompt_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(120) NOT NULL,
    version INTEGER NOT NULL,
    use_case VARCHAR(80) NOT NULL,
    system_prompt TEXT NOT NULL,
    user_prompt_template TEXT,
    tools_json JSONB NOT NULL DEFAULT '[]'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (name, version)
);

CREATE TABLE ticket_inferences (
    inference_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    ticket_id VARCHAR(120) NOT NULL,
    model_id UUID REFERENCES model_configs(model_id),
    prompt_id UUID REFERENCES prompt_templates(prompt_id),
    input_hash VARCHAR(128) NOT NULL,
    inference_type VARCHAR(50) NOT NULL,
    output_json JSONB NOT NULL,
    latency_ms INTEGER NOT NULL DEFAULT 0,
    token_usage_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    confidence NUMERIC(5,4),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_ticket_inferences_ticket_id_created_at ON ticket_inferences (ticket_id, created_at DESC);
CREATE INDEX idx_ticket_inferences_tenant_id_created_at ON ticket_inferences (tenant_id, created_at DESC);

