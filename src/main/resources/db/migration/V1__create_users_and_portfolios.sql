CREATE TABLE app_user (
    id UUID PRIMARY KEY,
    email VARCHAR(254) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT uq_app_user_email UNIQUE (email),
    CONSTRAINT ck_app_user_role CHECK (role IN ('USER'))
);

CREATE TABLE portfolio (
    id UUID PRIMARY KEY,
    owner_user_id UUID NOT NULL,
    name VARCHAR(80) NOT NULL,
    base_currency VARCHAR(3) NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    CONSTRAINT fk_portfolio_owner FOREIGN KEY (owner_user_id) REFERENCES app_user(id),
    CONSTRAINT ck_portfolio_status CHECK (status IN ('ACTIVE', 'ARCHIVED')),
    CONSTRAINT ck_portfolio_currency CHECK (base_currency ~ '^[A-Z]{3}$')
);

CREATE INDEX ix_portfolio_owner_status_created
    ON portfolio(owner_user_id, status, created_at);
