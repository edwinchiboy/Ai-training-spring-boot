# wallet-ledger-service

Lightweight Spring Boot financial wallet and ledger application configured with PostgreSQL and Flyway as the baseline starter project for safe database schema migration exercises.

## Stack

- **Java 11**
- **Spring Boot 2.7.0** (Web, Data JPA, Validation)
- **PostgreSQL 14**
- **Flyway** (`flyway-core`)
- **Gradle**
- **Lombok**

## Domain Modules

Located under `com.zilla.wallet_ledger.core`:

- `customer` — `Customer`, `CustomerRepository`, `CustomerService`, `CustomerController` (`/api/v1/customers`)
- `wallet` — `Wallet`, `WalletRepository`, `WalletService`, `WalletController` (`/api/v1/wallets`)
- `wallethistory` — `WalletHistory`, `WalletHistoryRepository`, `WalletHistoryService`, `WalletHistoryController` (`/api/v1/wallet-histories`)
- `transaction` — `Transaction`, `TransactionRepository`, `TransactionService`, `TransactionController` (`/api/v1/transactions`)

## Intentional Baseline Weakness (For Migration Exercise)

In `V1__create_initial_schema.sql` and the corresponding JPA entities, monetary columns (`wallets.balance`, `transactions.amount`, `wallet_history.amount`, `wallet_history.balance_before`, `wallet_history.balance_after`) use floating-point `DOUBLE PRECISION` (`Double` in Java) rather than exact fixed-point `NUMERIC(19, 4)` (`BigDecimal` in Java). Seed data in `V2__seed_initial_financial_data.sql` includes decimal micro-transactions illustrating IEEE-754 precision drift.

## Running Locally

### 1. Start PostgreSQL

```bash
docker compose up -d
```

### 2. Run Tests

```bash
./gradlew test
```

### 3. Run the Application

```bash
./gradlew bootRun
```

Flyway applies `V1__create_initial_schema.sql` and `V2__seed_initial_financial_data.sql`, and Hibernate (`ddl-auto: validate`) validates entity mappings against PostgreSQL.

## API Endpoints

- `POST /api/v1/customers` | `GET /api/v1/customers` | `GET /api/v1/customers/{id}`
- `POST /api/v1/wallets` | `GET /api/v1/wallets` | `GET /api/v1/wallets/{id}` | `GET /api/v1/wallets/customer/{customerId}`
- `POST /api/v1/wallets/{id}/credit` | `POST /api/v1/wallets/{id}/debit`
- `POST /api/v1/transactions` | `GET /api/v1/transactions` | `GET /api/v1/transactions/{id}` | `GET /api/v1/transactions/reference/{reference}` | `GET /api/v1/transactions/wallet/{walletId}`
- `GET /api/v1/wallet-histories` | `GET /api/v1/wallet-histories/{id}` | `GET /api/v1/wallet-histories/wallet/{walletId}` | `GET /api/v1/wallet-histories/transaction/{transactionId}`
