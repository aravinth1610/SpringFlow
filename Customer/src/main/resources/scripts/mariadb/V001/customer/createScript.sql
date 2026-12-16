-- =====================================
-- 1. CODE TABLE
-- =====================================

CREATE TABLE IF NOT EXISTS code (
                                    code_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                    code VARCHAR(50) NOT NULL UNIQUE,
    code_name VARCHAR(150) NOT NULL,
    code_description VARCHAR(255),
    code_type VARCHAR(50) NOT NULL,
    parent_code_id BIGINT,

    -- Audit columns
    CREATED_BY BIGINT NOT NULL,
    CREATED_DATE DATETIME(6) NOT NULL,
    LAST_MODIFIED_BY BIGINT,
    LAST_MODIFIED_DATE DATETIME(6),
    DELETEFLAG BIGINT DEFAULT 0,
    IPADDRESS VARCHAR(45),
    USERIPADDRESS VARCHAR(45),
    ORG_ID BIGINT,

    CONSTRAINT fk_code_parent
    FOREIGN KEY (parent_code_id)
    REFERENCES code(code_id)
    );

-- =====================================
-- 2. CUSTOMER TABLE
-- =====================================

CREATE TABLE IF NOT EXISTS customer (
                                        customer_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        customer_name VARCHAR(150) NOT NULL,
    email VARCHAR(150),
    mobile VARCHAR(20),

    -- Audit columns
    CREATED_BY BIGINT NOT NULL,
    CREATED_DATE DATETIME(6) NOT NULL,
    LAST_MODIFIED_BY BIGINT,
    LAST_MODIFIED_DATE DATETIME(6),
    DELETEFLAG BIGINT DEFAULT 0,
    IPADDRESS VARCHAR(45),
    USERIPADDRESS VARCHAR(45),
    ORG_ID BIGINT
    );

-- =====================================
-- 3. ADDRESS TABLE
-- =====================================

CREATE TABLE IF NOT EXISTS address (
    address_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    address_line1 VARCHAR(255),
    address_line2 VARCHAR(255),
    city VARCHAR(100),
    pincode VARCHAR(20),

    customer_id BIGINT NOT NULL,
    state_id BIGINT NOT NULL,
    country_id BIGINT NOT NULL,

    -- Audit columns
    CREATED_BY BIGINT NOT NULL,
    CREATED_DATE DATETIME(6) NOT NULL,
    LAST_MODIFIED_BY BIGINT,
    LAST_MODIFIED_DATE DATETIME(6),
    DELETEFLAG BIGINT DEFAULT 0,
    IPADDRESS VARCHAR(45),
    USERIPADDRESS VARCHAR(45),
    ORG_ID BIGINT,

    CONSTRAINT fk_address_customer
    FOREIGN KEY (customer_id)
    REFERENCES customer(customer_id),

    CONSTRAINT fk_address_state
    FOREIGN KEY (state_id)
    REFERENCES code(code_id),

    CONSTRAINT fk_address_country
    FOREIGN KEY (country_id)
    REFERENCES code(code_id)
    );

