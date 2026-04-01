INSERT INTO tenants (tenant_id, name, plan, status)
VALUES ('11111111-1111-1111-1111-111111111111', 'tenant-demo', 'enterprise', 'active')
ON CONFLICT (name) DO NOTHING;

INSERT INTO permissions (code, description)
VALUES
    ('dashboard.view', 'View dashboard summary and queues'),
    ('cases.view', 'View cases'),
    ('tasks.approve', 'Approve workflow tasks'),
    ('audit.view', 'View audit timeline'),
    ('policy.manage', 'Manage policy sets')
ON CONFLICT (code) DO NOTHING;

