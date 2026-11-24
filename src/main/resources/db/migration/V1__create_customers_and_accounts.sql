CREATE TABLE customers (
                           id          VARCHAR(40)  PRIMARY KEY,
                           name        VARCHAR(200) NOT NULL,
                           email       VARCHAR(320) NOT NULL UNIQUE,
                           status      VARCHAR(20)  NOT NULL,
                           version     BIGINT       NOT NULL DEFAULT 0,
                           created_at  TIMESTAMPTZ  NOT NULL,
                           updated_at  TIMESTAMPTZ  NOT NULL
);

CREATE TABLE accounts (
                          id           VARCHAR(40)  PRIMARY KEY,
                          customer_id  VARCHAR(40)  NOT NULL REFERENCES customers(id),
                          currency     CHAR(3)      NOT NULL,
                          balance      BIGINT       NOT NULL DEFAULT 0,
                          status       VARCHAR(20)  NOT NULL,
                          version      BIGINT       NOT NULL DEFAULT 0,
                          created_at   TIMESTAMPTZ  NOT NULL,
                          updated_at   TIMESTAMPTZ  NOT NULL
);

CREATE INDEX idx_accounts_customer_id ON accounts(customer_id);