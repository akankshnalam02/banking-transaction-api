# Banking Transaction REST API

**Maintained and extended by Akanksh Nalam**

A Java-based REST API for banking operations, built using Spring Boot, Spring Data JPA, Hibernate and MySQL.

## Features

- Create and retrieve bank accounts
- Deposit and withdraw funds
- Transfer funds between accounts
- View transaction history
- Validate account balances and transaction limits
- Handle application exceptions with structured JSON responses
- Maintain transactional consistency during fund transfers

## Technology Stack

- Java 17
- Spring Boot 4
- Spring Data JPA and Hibernate
- MySQL 8
- Maven
- REST Assured
- JUnit

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create an account |
| GET | `/api/accounts` | Retrieve all accounts |
| GET | `/api/accounts/{id}` | Retrieve an account |
| POST | `/api/accounts/{id}/deposit?amount=` | Deposit funds |
| POST | `/api/accounts/{id}/withdraw?amount=` | Withdraw funds |
| POST | `/api/transfer?fromId=&toId=&amount=` | Transfer funds |
| GET | `/api/transactions/{accountId}` | View transaction history |

## Run Locally

### Prerequisites

- Java 17 or later
- MySQL 8
- Git

### 1. Clone this repository

```bash
git clone https://github.com/akankshnalam02/banking-transaction-api.git
cd banking-transaction-api
```

### 2. Create the database

```sql
CREATE DATABASE banking_db;
```

### 3. Configure database credentials

Copy `src/main/resources/application.properties.example` to `src/main/resources/application.properties`.

Update your local MySQL username and password in the new file.

Do not commit your actual database credentials.

### 4. Run the application

```powershell
.\mvnw.cmd spring-boot:run
```

The application starts at `http://localhost:8080`.

## API Testing

REST Assured tests are included in the project.

Run the API test class:

```powershell
.\mvnw.cmd -Dtest=AccountApiTest test
```

Run the complete test suite:

```powershell
.\mvnw.cmd test
```

### Verified Test Results

- REST Assured API tests: 10 passed
- Spring Boot application context test: 1 passed
- Total: 11 passed
- Failures: 0
- Errors: 0

## Contributions and Project Background

This repository is maintained and extended by **Akanksh Nalam**.

My work on this repository includes:
- Updating the Java package namespace and Maven group ID.
- Adding REST Assured API automation tests.
- Testing account operations, deposits, withdrawals, transfers and validation scenarios.
- Running and verifying the complete Maven test suite.

The original application was based on the public project by **Gayatri Edigar**. The existing implementation has been adapted and extended; original authorship is not claimed for code that was reused.

## Maintainer

**Akanksh Nalam**

GitHub: https://github.com/akankshnalam02
