CREATE TABLE IF NOT EXISTS api_clients (
    id BIGINT NOT NULL AUTO_INCREMENT,

    client_id VARCHAR(255) NOT NULL,
    client_secret VARCHAR(255) NOT NULL,

    role_id BIGINT NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,

    created_by BIGINT NOT NULL,
    created_date DATETIME(6) NOT NULL,

    last_modified_by BIGINT NULL,
    last_modified_date DATETIME(6) NULL,

    deleteflag BIGINT DEFAULT 0,
    ipaddress VARCHAR(255) NULL,
    useripaddress VARCHAR(255) NULL,
    org_id BIGINT NULL,

    PRIMARY KEY (id),

    CONSTRAINT uk_api_clients_client_id UNIQUE (client_id),

    CONSTRAINT fk_api_clients_role
        FOREIGN KEY (role_id)
        REFERENCES roles(id)
);