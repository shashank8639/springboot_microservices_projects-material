CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT PRIMARY KEY,
    holder_name VARCHAR(100) NOT NULL,
    balance DECIMAL(15,2) NOT NULL CHECK (balance >= 0)
);
