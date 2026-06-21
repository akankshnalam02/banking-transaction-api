# 🏦 Banking Transaction REST API

A RESTful API built with **Java** and **Spring Boot** that handles bank account management, deposits, withdrawals, and fund transfers — backed by **MySQL** with full transaction safety using `@Transactional`.

---

## 📌 Overview

This project simulates core banking operations through a clean REST API. It demonstrates a production-style 3-layer architecture (Controller → Service → Repository), business rule enforcement, and data integrity during multi-step operations like fund transfers.

---

## ✨ Features

- **Account Management** — create accounts with auto-generated unique account numbers
- **Deposits & Withdrawals** — with business rule validation
- **Fund Transfers** — atomic, all-or-nothing transfers between accounts using `@Transactional`
- **Transaction History** — full audit trail of every deposit, withdrawal, and transfer (including failed attempts)
- **Global Exception Handling** — consistent, clean JSON error responses across all endpoints
- **Business Rule Enforcement**:
    - Minimum opening balance: ₹500
    - Minimum balance must always be maintained: ₹500
    - Maximum single deposit: ₹1,00,000
    - Cannot withdraw more than available balance
    - Cannot transfer to the same account
    - Inactive accounts cannot transact

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.0 |
| Database | MySQL 8.0 |
| ORM | Spring Data JPA + Hibernate |
| Build Tool | Maven |
| API Testing | Postman |

---

## 🏗️ Architecture

```
Client (Postman / React)
        │
        ▼
┌───────────────────┐
│   Controller       │  ← handles HTTP requests, returns JSON
└─────────┬──────────┘
          ▼
┌───────────────────┐
│   Service          │  ← business rules, @Transactional logic
└─────────┬──────────┘
          ▼
┌───────────────────┐
│   Repository       │  ← Spring Data JPA, talks to MySQL
└─────────┬──────────┘
          ▼
      MySQL Database
```

**Project structure:**

```
src/main/java/com/gayatri/banking_api/
├── model/
│   ├── Account.java
│   ├── Transaction.java
│   ├── AccountType.java
│   ├── TransactionType.java
│   └── TransactionStatus.java
├── repository/
│   ├── AccountRepository.java
│   └── TransactionRepository.java
├── service/
│   └── AccountService.java
├── exception/
│   └── GlobalExceptionHandler.java
├── controller/
│   └── AccountController.java
└── BankingApiApplication.java
```

---

## 🔌 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/accounts` | Create a new account |
| `GET` | `/api/accounts` | Get all active accounts |
| `GET` | `/api/accounts/{id}` | Get account by ID |
| `POST` | `/api/accounts/{id}/deposit?amount=` | Deposit money |
| `POST` | `/api/accounts/{id}/withdraw?amount=` | Withdraw money |
| `POST` | `/api/transfer?fromId=&toId=&amount=` | Transfer between accounts |
| `GET` | `/api/transactions/{accountId}` | Get transaction history |

---

## 📋 Sample Requests

**Create an account:**
```http
POST /api/accounts
Content-Type: application/json

{
    "ownerName": "Gayatri",
    "balance": 10000,
    "accountType": "SAVINGS"
}
```

**Response:**
```json
{
    "id": 1,
    "accountNumber": "ACC-1717580200000",
    "ownerName": "Gayatri",
    "balance": 10000.0,
    "accountType": "SAVINGS",
    "active": true,
    "createdAt": "2026-06-08T10:30:00"
}
```

**Deposit money:**
```http
POST /api/accounts/1/deposit?amount=5000
```

**Transfer money:**
```http
POST /api/transfer?fromId=1&toId=2&amount=3000
```

**Error response example:**
```json
{
    "success": false,
    "message": "Insufficient balance. Available: ₹2000.0",
    "timestamp": "2026-06-08T10:35:12"
}
```

---

## ⚙️ Setup & Run Locally

### Prerequisites
- Java 17+
- MySQL 8.0+
- Maven

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/EDIGARGAYATRI/banking-transaction-api.git
   cd banking-transaction-api
   ```

2. **Create the database**
   ```sql
   CREATE DATABASE banking_db;
   ```

3. **Configure `application.properties`**
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
   spring.datasource.username=root
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Test with Postman**
   API runs on `http://localhost:8080`

---

## 🔑 Key Technical Highlights

- **`@Transactional` for data safety** — during a fund transfer, 4 database operations (debit sender, credit receiver, 2 transaction records) either *all* succeed or *all* roll back, guaranteeing no money is ever lost mid-transfer.
- **Spring Data JPA method-name queries** — e.g. `findByAccountIdOrderByCreatedAtDesc()` auto-generates SQL without writing a single query manually.
- **Custom JPQL** for aggregations like total deposits/withdrawals per account.
- **Centralized exception handling** via `@RestControllerAdvice` — every error returns the same clean JSON shape (`success`, `message`, `timestamp`) instead of Spring's default stack-trace response.
- **Soft delete pattern** — accounts are never physically deleted, only marked `active = false`, preserving full audit history (standard banking practice).

---

## 🚀 Future Improvements

- [ ] Add Spring Security with JWT authentication
- [ ] Add pagination for transaction history
- [ ] Connect a React frontend for a full-stack demo
- [ ] Add unit tests with JUnit + Mockito
- [ ] Dockerize the application

---

## 👩‍💻 Author

**Gayatri Edigar**
Junior Full Stack Developer | I-Exceed Technology Solutions

- GitHub: [@EDIGARGAYATRI](https://github.com/EDIGARGAYATRI)
- LinkedIn: [gayatri-edigar](https://linkedin.com/in/gayatri-edigar-352316234)