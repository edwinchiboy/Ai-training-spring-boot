ALTER TABLE wallets
    ALTER COLUMN balance DROP DEFAULT,
    ALTER COLUMN balance TYPE NUMERIC(19, 4) USING ROUND(balance::numeric, 4),
    ALTER COLUMN balance SET DEFAULT 0.0000;

ALTER TABLE wallet_history
    ALTER COLUMN amount TYPE NUMERIC(19, 4) USING ROUND(amount::numeric, 4),
    ALTER COLUMN balance_before TYPE NUMERIC(19, 4) USING ROUND(balance_before::numeric, 4),
    ALTER COLUMN balance_after TYPE NUMERIC(19, 4) USING ROUND(balance_after::numeric, 4);
