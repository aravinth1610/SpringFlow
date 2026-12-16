CREATE TABLE IF NOT EXISTS api_permissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    module VARCHAR(100) NOT NULL,
    api_endpoint VARCHAR(255) NOT NULL,
    permission VARCHAR(100) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_by BIGINT NOT NULL,
    created_date DATETIME(6) NOT NULL,
    last_modified_by BIGINT,
    last_modified_date DATETIME(6),
    deleteflag BIGINT DEFAULT 0,
    ipaddress VARCHAR(100),
    useripaddress VARCHAR(100),
    org_id BIGINT
);

CREATE TABLE IF NOT EXISTS api_permission_roles (
    api_permission_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,

    PRIMARY KEY (api_permission_id, role_id),

    CONSTRAINT fk_permission_role_permission
        FOREIGN KEY (api_permission_id)
        REFERENCES api_permissions(id),

    CONSTRAINT fk_permission_role_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
);