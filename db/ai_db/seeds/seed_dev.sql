INSERT INTO model_providers (provider_id, name, provider_type, endpoint, credential_ref)
VALUES (
    '22222222-2222-2222-2222-222222222222',
    'mock-provider',
    'mock',
    'http://localhost/mock',
    'dev/mock-provider'
)
ON CONFLICT (name) DO NOTHING;

INSERT INTO model_configs (model_id, provider_id, model_name, params_json, cost_limits_json, status)
VALUES (
    '33333333-3333-3333-3333-333333333333',
    '22222222-2222-2222-2222-222222222222',
    'mock-triage-v1',
    '{"temperature":0.0}'::jsonb,
    '{"daily_limit_usd":10}'::jsonb,
    'active'
)
ON CONFLICT (provider_id, model_name) DO NOTHING;

INSERT INTO prompt_templates (prompt_id, name, version, use_case, system_prompt, user_prompt_template, tools_json, status)
VALUES (
    '44444444-4444-4444-4444-444444444444',
    'ticket-triage',
    1,
    'triage',
    'You are SentinelFlow AI triage assistant. Return structured output only.',
    'Summarize and classify the ticket.',
    '[]'::jsonb,
    'active'
)
ON CONFLICT (name, version) DO NOTHING;
