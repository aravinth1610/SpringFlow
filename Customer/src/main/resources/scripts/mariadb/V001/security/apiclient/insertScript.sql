INSERT INTO api_clients (
    client_id,
    client_secret,
    role_id,
    enabled,
    created_by,
    created_date,
    deleteflag
)
SELECT
    'springflow',
    '$2a$10$OU7aUVw0.HYSQ4pskzm0EOhRGbIzH0brul6WpbHAKsrhG/ZDhBM.a',
    1,
    TRUE,
    1,
    NOW(6),
    0
WHERE NOT EXISTS (
    SELECT 1
    FROM api_clients
    WHERE client_id = 'springflow'
);