INSERT INTO sla_policies (tenant_id, name, version, calendar_json, rules_json, status, published_at)
VALUES (
    'tenant-demo',
    'default-sla',
    1,
    '{"timezone":"Asia/Saigon","business_hours":["mon-fri:08:00-18:00"]}'::jsonb,
    '{"priorities":{"P1":"15m","P2":"60m","P3":"240m"}}'::jsonb,
    'published',
    NOW()
)
ON CONFLICT (tenant_id, name, version) DO NOTHING;

INSERT INTO action_policies (tenant_id, name, version, allowlist_json, approval_matrix_json, status, published_at)
VALUES (
    'tenant-demo',
    'default-actions',
    1,
    '["create_case","create_task","request_approval","notify_channel"]'::jsonb,
    '{"high_risk_requires_approval":true,"approval_threshold":0.80}'::jsonb,
    'published',
    NOW()
)
ON CONFLICT (tenant_id, name, version) DO NOTHING;

