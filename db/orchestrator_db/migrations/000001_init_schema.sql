CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE agent_runs (
    run_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tenant_id VARCHAR(64) NOT NULL,
    trigger_event_id VARCHAR(150) NOT NULL,
    ticket_id VARCHAR(120) NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    current_step VARCHAR(80),
    risk_level VARCHAR(32),
    correlation_id VARCHAR(120) NOT NULL,
    started_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    finished_at TIMESTAMPTZ,
    UNIQUE (trigger_event_id)
);

CREATE TABLE agent_steps (
    step_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    run_id UUID NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
    step_name VARCHAR(100) NOT NULL,
    step_type VARCHAR(50) NOT NULL,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    input_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    output_json JSONB,
    error_message TEXT,
    started_at TIMESTAMPTZ,
    finished_at TIMESTAMPTZ
);

CREATE TABLE tool_calls (
    call_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    run_id UUID NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
    step_id UUID REFERENCES agent_steps(step_id) ON DELETE SET NULL,
    tool_name VARCHAR(100) NOT NULL,
    request_json JSONB NOT NULL DEFAULT '{}'::JSONB,
    response_json JSONB,
    status VARCHAR(32) NOT NULL DEFAULT 'pending',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE run_artifacts (
    artifact_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    run_id UUID NOT NULL REFERENCES agent_runs(run_id) ON DELETE CASCADE,
    artifact_type VARCHAR(80) NOT NULL,
    content_json JSONB NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE processed_events (
    event_id VARCHAR(150) PRIMARY KEY,
    consumer_name VARCHAR(120) NOT NULL,
    processed_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_agent_runs_ticket_id ON agent_runs (ticket_id);
CREATE INDEX idx_agent_runs_tenant_id_started_at ON agent_runs (tenant_id, started_at DESC);
CREATE INDEX idx_agent_steps_run_id ON agent_steps (run_id);
CREATE INDEX idx_tool_calls_run_id ON tool_calls (run_id);

