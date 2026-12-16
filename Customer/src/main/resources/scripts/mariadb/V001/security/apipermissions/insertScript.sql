INSERT INTO api_permissions
(module, api_endpoint, permission, active,
 created_by, created_date, deleteflag)
VALUES
('CUSTOMER', '/api/customers/**', 'GET', TRUE,
 1, NOW(6), 0),

('CUSTOMER', '/api/customers/**', 'POST', TRUE,
 1, NOW(6), 0),

('CUSTOMER', '/api/customers/**', 'DELETE', TRUE,
 1, NOW(6), 0);

 -- GET: ADMIN and USER
 INSERT INTO api_permission_roles
 (api_permission_id, role_id)
 VALUES
 (1, 1),
 (1, 2);

 -- POST: ADMIN only
 INSERT INTO api_permission_roles
 (api_permission_id, role_id)
 VALUES
 (2, 1);

 -- DELETE: ADMIN only
 INSERT INTO api_permission_roles
 (api_permission_id, role_id)
 VALUES
 (3, 1);