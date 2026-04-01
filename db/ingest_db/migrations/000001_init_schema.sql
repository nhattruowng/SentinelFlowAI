CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE ingest_sources (
    source_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    source_type VARCHAR(64) NOT NULL,
    name VARCHAR(150) NOT NULL,
    config_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (tenant_id, name)
);

CREATE TABLE ingest_endpoints (
    endpoint_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    source_id UUID NOT NULL REFERENCES ingest_sources(source_id) ON DELETE CASCADE,
    auth_type VARCHAR(32) NOT NULL DEFAULT 'hmac',
    secret_hash TEXT,
    rate_limit_per_minute INTEGER NOT NULL DEFAULT 60,
    status VARCHAR(32) NOT NULL DEFAULT 'active',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE ingest_events_raw (
    raw_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    source_id UUID REFERENCES ingest_sources(source_id),
    external_event_id VARCHAR(150),
    dedupe_key VARCHAR(255),
    headers_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    payload_json JSONB NOT NULL,
    received_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    status VARCHAR(32) NOT NULL DEFAULT 'received',
    error_message TEXT
);

CREATE TABLE outbox_events (
    outbox_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    aggregate_type VARCHAR(100) NOT NULL,
    aggregate_id VARCHAR(150) NOT NULL,
    event_type VARCHAR(150) NOT NULL,
    payload_json JSONB NOT NULL,
    headers_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    available_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    published_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE publish_attempts (
    attempt_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    raw_id UUID REFERENCES ingest_events_raw(raw_id) ON DELETE SET NULL,
    outbox_id UUID REFERENCES outbox_events(outbox_id) ON DELETE SET NULL,
    bus_subject VARCHAR(150) NOT NULL,
    status VARCHAR(32) NOT NULL,
    error_message TEXT,
    attempted_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE UNIQUE INDEX uq_ingest_events_raw_dedupe_key
    ON ingest_events_raw (dedupe_key)
    WHERE dedupe_key IS NOT NULL;

CREATE INDEX idx_ingest_events_raw_source_received_at ON ingest_events_raw (source_id, received_at DESC);
CREATE INDEX idx_outbox_events_status_available_at ON outbox_events (status, available_at);
CREATE INDEX idx_publish_attempts_outbox_id ON publish_attempts (outbox_id);

