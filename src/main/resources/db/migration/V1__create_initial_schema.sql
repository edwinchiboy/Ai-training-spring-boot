CREATE TABLE customers (
    id           VARCHAR(64)  NOT NULL,
    first_name   VARCHAR(100) NOT NULL,
    last_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(255) NOT NULL,
    phone_number VARCHAR(32)  NOT NULL,
    status       VARCHAR(20)  NOT NULL,
    created_at   TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMPTZ,

    CONSTRAINT pk_customers PRIMARY KEY (id),
    CONSTRAINT uk_customers_email UNIQUE (email),
    CONSTRAINT chk_customers_status CHECK (status IN ('ACTIVE', 'INACTIVE', 'SUSPENDED'))
);

CREATE TABLE wallets (
    id               VARCHAR(64)      NOT NULL,
    customer_id      VARCHAR(64)      NOT NULL,
    wallet_reference VARCHAR(64)      NOT NULL,
    currency         VARCHAR(3)       NOT NULL DEFAULT 'NGN',
    balance          DOUBLE PRECISION NOT NULL DEFAULT 0.0,
    status           VARCHAR(20)      NOT NULL,
    created_at       TIMESTAMPTZ      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       TIMESTAMPTZ,

    CONSTRAINT pk_wallets PRIMARY KEY (id),
    CONSTRAINT uk_wallets_wallet_reference UNIQUE (wallet_reference),
    CONSTRAINT fk_wallets_customer FOREIGN KEY (customer_id) REFERENCES customers (id),
    CONSTRAINT chk_wallets_currency CHECK (char_length(currency) = 3 AND currency = UPPER(currency)),
    CONSTRAINT chk_wallets_balance_non_negative CHECK (balance >= 0),
    CONSTRAINT chk_wallets_status CHECK (status IN ('ACTIVE', 'FROZEN', 'CLOSED'))
);

CREATE INDEX idx_wallets_customer_id ON wallets (customer_id);
CREATE INDEX idx_wallets_status ON wallets (status);

CREATE TABLE transaction_history (
    id                    VARCHAR(64)      NOT NULL,
    transaction_reference VARCHAR(64)      NOT NULL,
    wallet_id             VARCHAR(64)      NOT NULL,
    transaction_type      VARCHAR(20)      NOT NULL,
    amount                DOUBLE PRECISION NOT NULL,
    currency              VARCHAR(3)       NOT NULL,
    status                VARCHAR(20)      NOT NULL,
    description           VARCHAR(500),
    created_at            TIMESTAMPTZ      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMPTZ,

    CONSTRAINT pk_transaction_history PRIMARY KEY (id),
    CONSTRAINT uk_transaction_history_reference UNIQUE (transaction_reference),
    CONSTRAINT fk_transaction_history_wallet FOREIGN KEY (wallet_id) REFERENCES wallets (id),
    CONSTRAINT chk_transaction_history_type CHECK (transaction_type IN ('CREDIT', 'DEBIT')),
    CONSTRAINT chk_transaction_history_amount_positive CHECK (amount > 0),
    CONSTRAINT chk_transaction_history_currency CHECK (char_length(currency) = 3 AND currency = UPPER(currency)),
    CONSTRAINT chk_transaction_history_status CHECK (status IN ('PENDING', 'SUCCESSFUL', 'FAILED', 'REVERSED'))
);

CREATE INDEX idx_transaction_history_wallet_id ON transaction_history (wallet_id);
CREATE INDEX idx_transaction_history_status ON transaction_history (status);
CREATE INDEX idx_transaction_history_created_at ON transaction_history (created_at);

CREATE TABLE wallet_history (
    id             VARCHAR(64)      NOT NULL,
    wallet_id      VARCHAR(64)      NOT NULL,
    transaction_id VARCHAR(64)      NOT NULL,
    activity_type  VARCHAR(20)      NOT NULL,
    amount         DOUBLE PRECISION NOT NULL,
    balance_before DOUBLE PRECISION NOT NULL,
    balance_after  DOUBLE PRECISION NOT NULL,
    currency       VARCHAR(3)       NOT NULL,
    narration      VARCHAR(255),
    created_at     TIMESTAMPTZ      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at     TIMESTAMPTZ,

    CONSTRAINT pk_wallet_history PRIMARY KEY (id),
    CONSTRAINT fk_wallet_history_wallet FOREIGN KEY (wallet_id) REFERENCES wallets (id),
    CONSTRAINT fk_wallet_history_transaction FOREIGN KEY (transaction_id) REFERENCES transaction_history (id),
    CONSTRAINT chk_wallet_history_activity_type CHECK (activity_type IN ('CREDIT', 'DEBIT')),
    CONSTRAINT chk_wallet_history_amount_positive CHECK (amount > 0),
    CONSTRAINT chk_wallet_history_currency CHECK (char_length(currency) = 3 AND currency = UPPER(currency)),
    CONSTRAINT chk_wallet_history_balance_before_non_negative CHECK (balance_before >= 0),
    CONSTRAINT chk_wallet_history_balance_after_non_negative CHECK (balance_after >= 0)
);

CREATE INDEX idx_wallet_history_wallet_id ON wallet_history (wallet_id);
CREATE INDEX idx_wallet_history_transaction_id ON wallet_history (transaction_id);
CREATE INDEX idx_wallet_history_wallet_created_at ON wallet_history (wallet_id, created_at);
