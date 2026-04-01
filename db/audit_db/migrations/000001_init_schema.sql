CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE audit_events (
    audit_id UUID NOT NULL DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    actor_type VARCHAR(32) NOT NULL,
    actor_id VARCHAR(120) NOT NULL,
    action VARCHAR(120) NOT NULL,
    resource_type VARCHAR(80) NOT NULL,
    resource_id VARCHAR(120) NOT NULL,
    correlation_id VARCHAR(120) NOT NULL,
    trace_id VARCHAR(120),
    event_type VARCHAR(150),
    payload_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    PRIMARY KEY (audit_id, created_at)
) PARTITION BY RANGE (created_at);

CREATE TABLE audit_events_default PARTITION OF audit_events DEFAULT;

CREATE TABLE audit_export_jobs (
    export_job_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    requested_by VARCHAR(120) NOT NULL,
    export_format VARCHAR(20) NOT NULL DEFAULT 'csv',
    filter_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    file_uri TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    completed_at TIMESTAMPTZ
);

CREATE INDEX idx_audit_events_tenant_created_at ON audit_events (tenant_id, created_at DESC);
CREATE INDEX idx_audit_events_correlation_id ON audit_events (correlation_id);
CREATE INDEX idx_audit_events_resource ON audit_events (resource_type, resource_id);
CREATE INDEX idx_audit_export_jobs_status_created_at ON audit_export_jobs (status, created_at DESC);

