-- Insert roles

INSERT INTO roles (
    name,
    CREATED_BY,
    CREATED_DATE,
    DELETEFLAG
)
VALUES
    ('USER', 1, CURRENT_TIMESTAMP, 0),
    ('ADMIN', 1, CURRENT_TIMESTAMP, 0);


-- Insert admin user

INSERT INTO users (
    name,
    email,
    password_hash,
    role_id,
    customer_id,
    CREATED_BY,
    CREATED_DATE,
    DELETEFLAG
)
VALUES (
    'Admin',
    'admin@gmail.com',
    '$2a$10$OU7aUVw0.HYSQ4pskzm0EOhRGbIzH0brul6WpbHAKsrhG/ZDhBM.a',
    (SELECT id FROM roles WHERE name = 'ADMIN'),
    NULL,
    1,
    CURRENT_TIMESTAMP,
    0
);
