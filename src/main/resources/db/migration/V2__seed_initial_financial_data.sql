INSERT INTO customers (id, first_name, last_name, email, phone_number, status, created_at)
VALUES
    ('cust-1001', 'Ada', 'Okafor', 'ada.okafor@example.com', '+2348011111001', 'ACTIVE', '2026-01-10T09:00:00Z'),
    ('cust-1002', 'Chidi', 'Nwosu', 'chidi.nwosu@example.com', '+2348011111002', 'ACTIVE', '2026-01-11T10:30:00Z'),
    ('cust-1003', 'Zainab', 'Bello', 'zainab.bello@example.com', '+2348011111003', 'ACTIVE', '2026-01-12T12:15:00Z');

INSERT INTO wallets (id, customer_id, wallet_reference, currency, balance, status, created_at)
VALUES
    ('wlt-2001', 'cust-1001', 'WLT-ADA-NGN-001', 'NGN', 749.60, 'ACTIVE', '2026-01-10T09:05:00Z'),
    ('wlt-2002', 'cust-1002', 'WLT-CHIDI-NGN-001', 'NGN', 0.30000000000000004, 'ACTIVE', '2026-01-11T10:35:00Z'),
    ('wlt-2003', 'cust-1003', 'WLT-ZAINAB-USD-001', 'USD', 3749.55, 'ACTIVE', '2026-01-12T12:20:00Z');

INSERT INTO transaction_history (id, transaction_reference, wallet_id, transaction_type, amount, currency, status, description, created_at)
VALUES
    ('txn-3001', 'TXN-SEED-0001', 'wlt-2001', 'CREDIT', 1000.35, 'NGN', 'SUCCESSFUL', 'Initial wallet funding', '2026-01-10T09:10:00Z'),
    ('txn-3002', 'TXN-SEED-0002', 'wlt-2001', 'DEBIT', 250.75, 'NGN', 'SUCCESSFUL', 'Merchant checkout payment', '2026-01-10T11:20:00Z'),
    ('txn-3003', 'TXN-SEED-0003', 'wlt-2002', 'CREDIT', 0.10, 'NGN', 'SUCCESSFUL', 'Micro-deposit 1', '2026-01-11T10:40:00Z'),
    ('txn-3004', 'TXN-SEED-0004', 'wlt-2002', 'CREDIT', 0.20, 'NGN', 'SUCCESSFUL', 'Micro-deposit 2', '2026-01-11T10:45:00Z'),
    ('txn-3005', 'TXN-SEED-0005', 'wlt-2003', 'CREDIT', 5000.00, 'USD', 'SUCCESSFUL', 'Settlement inflow', '2026-01-12T12:25:00Z'),
    ('txn-3006', 'TXN-SEED-0006', 'wlt-2003', 'DEBIT', 1250.45, 'USD', 'SUCCESSFUL', 'Supplier payout', '2026-01-12T14:00:00Z');

INSERT INTO wallet_history (id, wallet_id, transaction_id, activity_type, amount, balance_before, balance_after, currency, narration, created_at)
VALUES
    ('wh-4001', 'wlt-2001', 'txn-3001', 'CREDIT', 1000.35, 0.00, 1000.35, 'NGN', 'Initial wallet funding', '2026-01-10T09:10:00Z'),
    ('wh-4002', 'wlt-2001', 'txn-3002', 'DEBIT', 250.75, 1000.35, 749.60, 'NGN', 'Merchant checkout payment', '2026-01-10T11:20:00Z'),
    ('wh-4003', 'wlt-2002', 'txn-3003', 'CREDIT', 0.10, 0.00, 0.10, 'NGN', 'Micro-deposit 1', '2026-01-11T10:40:00Z'),
    ('wh-4004', 'wlt-2002', 'txn-3004', 'CREDIT', 0.20, 0.10, 0.30000000000000004, 'NGN', 'Micro-deposit 2', '2026-01-11T10:45:00Z'),
    ('wh-4005', 'wlt-2003', 'txn-3005', 'CREDIT', 5000.00, 0.00, 5000.00, 'USD', 'Settlement inflow', '2026-01-12T12:25:00Z'),
    ('wh-4006', 'wlt-2003', 'txn-3006', 'DEBIT', 1250.45, 5000.00, 3749.55, 'USD', 'Supplier payout', '2026-01-12T14:00:00Z');
