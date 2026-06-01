-- TrustCart PostgreSQL Schema
-- Use this only if your instructor requires a visible database script.
-- The Spring Boot app can also auto-create these tables using JPA/Hibernate.

DROP TABLE IF EXISTS refund_request CASCADE;
DROP TABLE IF EXISTS order_item CASCADE;
DROP TABLE IF EXISTS customer_orders CASCADE;
DROP TABLE IF EXISTS product CASCADE;
DROP TABLE IF EXISTS seller CASCADE;

CREATE TABLE seller (
    id BIGSERIAL PRIMARY KEY,
    store_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE,
    phone VARCHAR(50),
    business_type VARCHAR(255),
    sustainability_badge VARCHAR(255),
    reliability_score INTEGER NOT NULL DEFAULT 0,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE product (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(1000),
    category VARCHAR(80),
    price NUMERIC(12,2) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0,
    eco_friendly BOOLEAN NOT NULL DEFAULT FALSE,
    sustainability_tag VARCHAR(255),
    trust_score INTEGER NOT NULL DEFAULT 0,
    review_summary VARCHAR(1000),
    image_url VARCHAR(255),
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    seller_id BIGINT NOT NULL REFERENCES seller(id)
);

CREATE TABLE customer_orders (
    id BIGSERIAL PRIMARY KEY,
    order_code VARCHAR(255) UNIQUE,
    full_name VARCHAR(255),
    email VARCHAR(255),
    phone VARCHAR(50),
    shipping_address VARCHAR(1000),
    payment_method VARCHAR(80),
    payment_status VARCHAR(100),
    order_status VARCHAR(80) NOT NULL DEFAULT 'PLACED',
    eco_packaging BOOLEAN NOT NULL DEFAULT FALSE,
    subtotal NUMERIC(12,2) DEFAULT 0,
    shipping_fee NUMERIC(12,2) DEFAULT 0,
    eco_packaging_fee NUMERIC(12,2) DEFAULT 0,
    discount NUMERIC(12,2) DEFAULT 0,
    total NUMERIC(12,2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE order_item (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES customer_orders(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES product(id),
    product_name VARCHAR(255),
    seller_name VARCHAR(255),
    quantity INTEGER NOT NULL,
    unit_price NUMERIC(12,2),
    line_total NUMERIC(12,2)
);

CREATE TABLE refund_request (
    id BIGSERIAL PRIMARY KEY,
    order_code VARCHAR(255),
    email VARCHAR(255),
    reason VARCHAR(1500),
    evidence_url VARCHAR(255),
    status VARCHAR(80) NOT NULL DEFAULT 'SUBMITTED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    order_id BIGINT REFERENCES customer_orders(id)
);
