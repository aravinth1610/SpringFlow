-- =====================================
-- 1. CODE TABLE
-- =====================================

-- Countries
INSERT INTO code
(code_id, code, code_name, code_description, code_type, parent_code_id)
VALUES
    (1, 'IN', 'India', 'Republic of India', 'COUNTRY', NULL),
    (2, 'US', 'United States', 'United States of America', 'COUNTRY', NULL);

-- States
INSERT INTO code
(code_id, code, code_name, code_description, code_type, parent_code_id)
VALUES
    (3, 'TN', 'Tamil Nadu', 'Tamil Nadu State', 'STATE', 1),
    (4, 'KL', 'Kerala', 'Kerala State', 'STATE', 1),
    (5, 'KA', 'Karnataka', 'Karnataka State', 'STATE', 1),
    (6, 'MH', 'Maharashtra', 'Maharashtra State', 'STATE', 1),
    (7, 'CA', 'California', 'California State', 'STATE', 2),
    (8, 'NY', 'New York', 'New York State', 'STATE', 2);


-- =====================================
-- 2. CUSTOMER TABLE
-- =====================================

INSERT INTO customer
(customer_id, customer_name, email, mobile)
VALUES
    (1, 'Aravinth', 'aravinth@gmail.com', '9876543210'),
    (2, 'Kumar', 'kumar@gmail.com', '9876543211');


-- =====================================
-- 3. ADDRESS TABLE
-- =====================================

INSERT INTO address
(address_id, address_line1, address_line2, city, pincode,
 customer_id, state_id, country_id)
VALUES
    (1, 'Anna Nagar', 'Near Bus Stand', 'Chennai', '600040',
     1, 3, 1),

    (2, 'RS Puram', 'Near Main Road', 'Coimbatore', '641002',
     1, 3, 1),

    (3, 'Kochi Main Road', 'Near Metro', 'Kochi', '682001',
     2, 4, 1),

    (4, 'Los Angeles Street', 'Downtown', 'Los Angeles', '90001',
     2, 7, 2);


