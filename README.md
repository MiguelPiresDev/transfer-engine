# Transfer Engine

A REST API for managing bank-style accounts and transferring money between them, built with **Java 21** and **Spring Boot**. The focus is on correct, atomic money movement and a clean layered architecture.

## Features

- Create, fetch and delete accounts
- Transfer money between two accounts: the debit, the credit and the transaction record happen together or not at all
- List an account's transactions: all, sent only, or received only
- Business rules enforced in the domain model (positive amounts, no overdraft, minimum opening balance)
- Centralised error handling with a global exception handler

## Tech stack

| Area        | Technology |
|-------------|---|
| Language    | Java 21 |
| Framework   | Spring Boot (Web MVC, Data JPA, Validation) |
| Database    | H2 (in-memory) |
| Build       | Gradle (wrapper included) |
| Boilerplate | Lombok |
| Tests       | JUnit 5, Spring Boot Test |

## Architecture

```
src/main/java/com/miguelpires/wallet
├── TransferEngineApplication.java
├── controller/    REST endpoints, HTTP in and out only
├── dto/           request and response records, separate from the entities
├── service/       use cases and transaction boundaries
├── entity/        JPA entities with the business rules (Account, Transaction)
├── repository/    Spring Data JPA repositories
└── exception/     global exception handler
```

Requests flow `controller -> service -> repository -> database`. Controllers never contain business logic, and the money rules live inside the `Account` entity (`debit` and `credit`), so they cannot be bypassed by another layer.

## API

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/account` | Create an account |
| `GET` | `/api/account/{id}` | Get an account and its balance |
| `DELETE` | `/api/account/{id}` | Delete an account |
| `POST` | `/api/transaction` | Transfer money between two accounts |
| `GET` | `/api/transaction/myTransactions/{id}` | All transactions of an account (sent and received), newest first |
| `GET` | `/api/transaction/mySentTransactions/{id}` | Transactions sent by an account |
| `GET` | `/api/transaction/myReceivedTransactions/{id}` | Transactions received by an account |

## Roadmap

- [ ] Persist data in PostgreSQL, with Flyway migrations and a `docker-compose.yml` for local setup
- [ ] Handle concurrent transfers on the same account (pessimistic locking or `@Version`, with a consistent lock order to avoid deadlocks)
- [ ] Custom exceptions with proper HTTP status codes (404 account not found, 422 insufficient funds)
- [ ] Request validation with `@Valid` (`@NotNull`, `@NotBlank`, `@Positive`)
- [ ] Reject transfers where source and target are the same account
- [ ] Unit tests for `Account` and `TransactionService`, integration tests with Testcontainers
- [ ] Return DTOs from every endpoint and use REST-style routes (`/api/accounts/{id}/transactions`)
- [ ] OpenAPI documentation with springdoc

## Author

Miguel Pires - [GitHub](https://github.com/MiguelPiresDev)
