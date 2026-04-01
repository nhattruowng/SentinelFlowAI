CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE channels (
    channel_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    channel_type VARCHAR(32) NOT NULL,
    name VARCHAR(120) NOT NULL,
    config_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name)
);

CREATE TABLE templates (
    template_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    name VARCHAR(120) NOT NULL,
    version INTEGER NOT NULL DEFAULT 1,
    channel_type VARCHAR(32) NOT NULL,
    subject_template TEXT,
    body_template TEXT NOT NULL,
    variables_json JSONB NOT NULL DEFAULT '[]'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name, version)
);

CREATE TABLE notification_requests (
    request_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    source_event_id VARCHAR(150) NOT NULL,
    channel_id UUID REFERENCES channels(channel_id),
    template_id UUID REFERENCES templates(template_id),
    idempotency_key VARCHAR(180) NOT NULL,
    recipients_json JSONB NOT NULL DEFAULT '[]'::JSONB,
    payload_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (idempotency_key)
);

CREATE TABLE delivery_attempts (
    attempt_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    request_id UUID NOT NULL REFERENCES notification_requests(request_id) ON DELETE CASCADE,
    attempt_no INTEGER NOT NULL,
    provider VARCHAR(80) NOT NULL,
    status VARCHAR(32) NOT NULL,
    provider_response JSONB NOT NULL DEFAULT '{}'::JSONB,
    attempted_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (request_id, attempt_no)
);

CREATE TABLE processed_events (
    event_id VARCHAR(150) PRIMARY KEY,
    consumer_name VARCHAR(120) NOT NULL,
    processed_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_notification_requests_status_created_at ON notification_requests (status, created_at);
CREATE INDEX idx_delivery_attempts_request_id ON delivery_attempts (request_id);

