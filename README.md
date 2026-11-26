# Banking Transaction REST API

**Maintained and extended by Akanksh Nalam**

A beginner-friendly banking backend application built with Java, Spring Boot, Spring Data JPA, Hibernate, and MySQL.

This project simulates basic banking operations. You can create bank accounts, check balances, deposit money, withdraw money, transfer money between accounts, and view transaction history.

> **Note:** This is a learning and demonstration project. It is not connected to a real bank or payment network and must not be used for real financial transactions.

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Technologies Used](#2-technologies-used)
3. [How the Application Works](#3-how-the-application-works)
4. [Download the Project](#4-download-the-project)
5. [Install Prerequisites](#5-install-prerequisites)
6. [Create the MySQL Database](#6-create-the-mysql-database)
7. [Configure the Application](#7-configure-the-application)
8. [Run the Application](#8-run-the-application)
9. [Test the API Manually](#9-test-the-api-manually)
10. [Complete Banking Example](#10-complete-banking-example)
11. [Run Automated Tests](#11-run-automated-tests)
12. [Detailed Test Case Explanations](#12-detailed-test-case-explanations)
13. [Banking Rules and Validations](#13-banking-rules-and-validations)
14. [API Endpoint Reference](#14-api-endpoint-reference)
15. [Project Structure](#15-project-structure)
16. [Troubleshooting](#16-troubleshooting)
17. [Project Background and Maintainer](#17-project-background-and-maintainer)

---

## 1. Project Overview

Imagine a small bank where customers can open accounts and perform everyday banking operations.

This application provides the backend functionality for those operations.

### What can you do with this project?

| Operation | Example |
|---|---|
| Create an account | Open a savings account with ₹5,000 |
| View an account | Check account details and current balance |
| View all accounts | Retrieve all active accounts |
| Deposit money | Add ₹1,000 to an account |
| Withdraw money | Withdraw ₹500 from an account |
| Transfer money | Send ₹1,000 from one account to another |
| Transaction history | View previous deposits, withdrawals, and transfers |

### Example banking scenario

Suppose you create an account with ₹5,000.

1. You create a savings account.
2. The application generates an account number.
3. You deposit ₹1,000.
4. Your balance becomes ₹6,000.
5. You withdraw ₹500.
6. Your balance becomes ₹5,500.
7. You transfer ₹1,000 to another account.
8. Your balance becomes ₹4,500.

Every successful deposit, withdrawal, and transfer is recorded in the transaction history.

---

## 2. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| Spring Boot | Builds and runs the backend application |
| Spring Web MVC | Handles HTTP requests and API endpoints |
| Spring Data JPA | Communicates with the database |
| Hibernate | Maps Java objects to database tables |
| MySQL 8 | Stores accounts and transactions |
| Maven | Builds the project and manages dependencies |
| JUnit | Runs automated tests |
| REST Assured | Sends API requests and validates responses |
| Lombok | Reduces repetitive Java code |

---

## 3. How the Application Works

The application is divided into different layers. Each layer has a specific responsibility.

### Simple application flow

```text
       User / API Client / Automated Test
                      |
                      v
               AccountController
             Receives API requests
                      |
                      v
                AccountService
          Applies banking rules and logic
                      |
                      v
              Repository Layer
             Communicates with DB
                      |
                      v
                   MySQL
          Stores accounts and transactions
                      |
                      v
               JSON Response
```

### What does each layer do?

**1. Controller**

The controller receives requests from users or API clients.

For example:

- Create a bank account.
- Deposit money.
- Withdraw money.
- Transfer money.

File: `AccountController.java`

**2. Service**

The service contains the actual banking logic.

For example:

- Check whether the account exists.
- Check whether the balance is sufficient.
- Prevent withdrawals below the minimum balance.
- Calculate the new balance.
- Record successful transactions.

File: `AccountService.java`

**3. Repository**

The repository communicates with MySQL.

It saves new accounts, retrieves account information, updates balances, and retrieves transaction records.

Files:

- `AccountRepository.java`
- `TransactionRepository.java`

**4. Model**

Models define the information stored in the database.

The account model contains details such as:

- Account ID
- Account number
- Owner name
- Balance
- Account type
- Active status
- Creation date

The transaction model stores information about banking operations.

**5. Exception Handler**

The global exception handler returns structured error responses when an operation is rejected or an unexpected error occurs.

File: `GlobalExceptionHandler.java`

---

## 4. Download the Project

### Option 1: Download using Git

Open PowerShell and navigate to the folder where you want to save the project.

Run:

```powershell
git clone https://github.com/akankshnalam02/banking-transaction-api.git
```

Move into the project directory:

```powershell
cd banking-transaction-api
```

### Option 2: Download ZIP

1. Open the GitHub repository:
   https://github.com/akankshnalam02/banking-transaction-api
2. Click the green **Code** button.
3. Select **Download ZIP**.
4. Extract the downloaded ZIP file.
5. Open the extracted folder.
6. Open PowerShell inside that folder.

You should see files such as:

```text
pom.xml
mvnw
mvnw.cmd
README.md
src/
```

---

## 5. Install Prerequisites

Before running the project, install the following software.

### Java 17

Download: https://adoptium.net/

Java is required to compile and run the Spring Boot application.

Check the installation:

```powershell
java -version
```

### MySQL 8

Download: https://dev.mysql.com/downloads/mysql/

MySQL stores the account and transaction information.

You can use MySQL Workbench to execute SQL commands.

### Git

Download: https://git-scm.com/downloads

Git is required if you want to clone the repository.

Check the installation:

```powershell
git --version
```

### Maven

The project includes Maven Wrapper files (`mvnw` and `mvnw.cmd`).

You normally do not need to install Maven separately. The wrapper downloads the required Maven version when needed.

---

## 6. Create the MySQL Database

The application needs a database before it can store accounts.

### Step 1: Open MySQL Workbench

Connect to your local MySQL server using your MySQL username and password.

### Step 2: Create the database

Execute:

```sql
CREATE DATABASE banking_db;
```

### Step 3: Verify the database

```sql
SHOW DATABASES;
```

You should see:

```text
banking_db
```

That's it. The application uses Hibernate with `spring.jpa.hibernate.ddl-auto=update` to create or update the required tables when it starts.

You do not need to manually create the account and transaction tables.

---

## 7. Configure the Application

Inside the project, locate:

```text
src/main/resources/application.properties.example
```

This is an example configuration file.

### Step 1: Create your local configuration

From the project root, execute this PowerShell command:

```powershell
Copy-Item .\src\main\resources\application.properties.example .\src\main\resources\application.properties
```

### Step 2: Open application.properties

File location:

```text
src/main/resources/application.properties
```

It contains:

```properties
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=your_password_here

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Step 3: Update your MySQL credentials

Replace:

```properties
spring.datasource.username=root
spring.datasource.password=your_password_here
```

with the username and password you configured during MySQL installation.

For example:

```properties
spring.datasource.username=root
spring.datasource.password=MyActualLocalPassword
```

Use your own local password. The example above is illustrative.

**Security reminder:** Never upload your real database password to GitHub. The local `application.properties` file is ignored by Git. Only the example configuration should be shared.

---

## 8. Run the Application

Open PowerShell in the project root.

Execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Maven will compile the application, download dependencies if necessary, and start Spring Boot.

Wait until the startup logs indicate that the application has started successfully.

The application runs at:

```text
http://localhost:8080
```

**Keep this PowerShell window open.** The application must continue running while you send API requests.

Open a second PowerShell window for the examples below.

---

## 9. Test the API Manually

We will use PowerShell's built-in `Invoke-RestMethod` command.

It allows you to send HTTP requests to the application and see the responses without needing to build a frontend.

### 9.1 Create a Bank Account

Let's create a savings account for a sample user.

Execute:

```powershell
$accountBody = @{
    ownerName   = "Akanksh Test"
    balance     = 5000
    accountType = "SAVINGS"
    active      = $true
} | ConvertTo-Json

$newAccount = Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts" `
    -Method POST `
    -ContentType "application/json" `
    -Body $accountBody

$newAccount
```

**What happens here?**

- `ownerName` specifies the account holder's name.
- `balance` specifies the opening balance.
- `accountType` specifies the account type.
- `active` indicates that the account is active.
- `POST` sends a request to create the account.

The application checks the input and saves the account in MySQL.

It automatically generates an account ID and an account number starting with `ACC-`.

Example response (the actual ID, account number, and timestamp will be generated by your application):

```json
{
  "id": 1,
  "accountNumber": "ACC-...",
  "ownerName": "Akanksh Test",
  "balance": 5000.0,
  "accountType": "SAVINGS",
  "active": true
}
```

Save the generated account ID:

```powershell
$accountId = $newAccount.id
```

You will use this ID for deposits, withdrawals, and account lookups.

### 9.2 View Account Details

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts/$accountId" `
    -Method GET
```

This retrieves the account using its database ID.

You can check:

- Account number
- Owner name
- Current balance
- Account type
- Active status

### 9.3 Deposit Money

Let's deposit ₹1,000.

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts/$accountId/deposit?amount=1000" `
    -Method POST
```

Before deposit:

```text
Balance = ₹5,000
```

Deposit:

```text
Amount = ₹1,000
```

After deposit:

```text
Balance = ₹6,000
```

The application also records the deposit in transaction history.

### 9.4 Withdraw Money

Let's withdraw ₹500.

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts/$accountId/withdraw?amount=500" `
    -Method POST
```

Before withdrawal:

```text
Balance = ₹6,000
```

Withdrawal:

```text
Amount = ₹500
```

After withdrawal:

```text
Balance = ₹5,500
```

The application checks whether the account has enough money and whether the minimum balance requirement is maintained.

### 9.5 View All Accounts

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts" `
    -Method GET
```

This retrieves all active accounts.

### 9.6 View Transaction History

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/transactions/$accountId" `
    -Method GET
```

You can see the transactions recorded for the account, including:

- Deposits
- Withdrawals
- Incoming transfers
- Outgoing transfers

The records are returned with the newest transaction first.

---

## 10. Complete Banking Example

Now let's perform a complete bank transfer.

We will create two accounts:

- Sender: ₹5,000
- Receiver: ₹2,000

Then we will transfer ₹1,000 from the sender to the receiver.

### Step 1: Create the sender account

```powershell
$senderBody = @{
    ownerName   = "Sender Test"
    balance     = 5000
    accountType = "SAVINGS"
    active      = $true
} | ConvertTo-Json

$sender = Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts" `
    -Method POST `
    -ContentType "application/json" `
    -Body $senderBody

$senderId = $sender.id

$sender
```

The application creates the sender account and returns its ID.

### Step 2: Create the receiver account

```powershell
$receiverBody = @{
    ownerName   = "Receiver Test"
    balance     = 2000
    accountType = "SAVINGS"
    active      = $true
} | ConvertTo-Json

$receiver = Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts" `
    -Method POST `
    -ContentType "application/json" `
    -Body $receiverBody

$receiverId = $receiver.id

$receiver
```

Now we have two separate accounts.

### Step 3: Transfer ₹1,000

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/transfer?fromId=$senderId&toId=$receiverId&amount=1000" `
    -Method POST
```

The API receives:

- `fromId`: Sender account ID.
- `toId`: Receiver account ID.
- `amount`: Amount to transfer.

The service checks the accounts and balance before performing the transfer.

### Step 4: Check the sender balance

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts/$senderId" `
    -Method GET
```

Expected calculation:

```text
Initial Balance = ₹5,000
Transfer Amount = ₹1,000

Remaining Balance = ₹4,000
```

### Step 5: Check the receiver balance

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/accounts/$receiverId" `
    -Method GET
```

Expected calculation:

```text
Initial Balance = ₹2,000
Received Amount = ₹1,000

New Balance = ₹3,000
```

### Step 6: Verify both transaction histories

Sender:

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/transactions/$senderId" `
    -Method GET
```

Receiver:

```powershell
Invoke-RestMethod `
    -Uri "http://localhost:8080/api/transactions/$receiverId" `
    -Method GET
```

The sender's history contains a `TRANSFER_OUT` record.

The receiver's history contains a `TRANSFER_IN` record.

A successful transfer therefore updates both balances and records both sides of the transaction.

---

## 11. Run Automated Tests

This project includes automated API tests using REST Assured and JUnit.

Instead of manually sending each request, the automated tests send requests to the application and check whether the responses match the expected results.

### Important before running the API tests

The REST Assured test class sends requests to:

```text
http://localhost:8080
```

Therefore, use two PowerShell windows:

**PowerShell Window 1 — Start the application**

```powershell
.\mvnw.cmd spring-boot:run
```

Keep it running.

**PowerShell Window 2 — Run the tests**

Navigate to the project folder and execute the commands below.

### Run only AccountApiTest

```powershell
.\mvnw.cmd -Dtest=AccountApiTest test
```

This executes the 10 REST Assured API tests.

### Run the complete test suite

```powershell
.\mvnw.cmd test
```

This executes:

- 10 REST Assured API tests.
- 1 Spring Boot application context test.

### What does a successful test mean?

Suppose the application receives a request to create an account.

The automated test checks:

1. Did the application return HTTP status 201?
2. Did the response contain an account ID?
3. Was an account number generated?
4. Was the owner name correct?
5. Was the balance correct?
6. Was the account type correct?

If the actual response does not match the expected result, the test fails.

### Test results verified during development

| Test class | Tests | Result |
|---|---:|---|
| AccountApiTest | 10 | Passed |
| BankingApiApplicationTests | 1 | Passed |
| **Total** | **11** | **11 passed** |

```text
Tests run: 11
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

These are the results obtained during development. Your local results can vary depending on your Java, MySQL, and application configuration.

**Note:** Automated tests create their own sample accounts. They do not require you to create an account manually before running them. Test records may remain in your local database after execution.

---

## 12. Detailed Test Case Explanations

The project contains 10 REST Assured API test cases.

Each test checks a different banking operation or validation rule.

| # | Test method | What the test does | Expected result |
|---:|---|---|---|
| 1 | `verifyCreateAccount` | Creates an account with a name, balance, and account type. Checks the generated ID and account number. | HTTP 201 and correct account details |
| 2 | `verifyGetAllAccounts` | Creates an account and requests the list of active accounts. Checks whether the created account appears in the response. | HTTP 200 and account present |
| 3 | `verifyGetAccountById` | Creates an account and retrieves it using its database ID. | HTTP 200 and correct account |
| 4 | `verifyDeposit` | Creates an account with ₹5,000 and deposits ₹1,000. | Balance becomes ₹6,000 |
| 5 | `verifyWithdraw` | Creates an account with ₹5,000 and withdraws ₹1,000. | Balance becomes ₹4,000 |
| 6 | `verifyTransfer` | Creates two accounts and transfers ₹1,000 from one to the other. Checks both balances. | Sender ₹4,000; receiver ₹3,000 |
| 7 | `verifyTransactionHistory` | Creates an account, makes a deposit, and retrieves the transaction history. | Deposit record is present |
| 8 | `verifyRejectZeroDeposit` | Attempts to deposit ₹0. | HTTP 400 and error response |
| 9 | `verifyRejectInsufficientBalanceWithdrawal` | Attempts to withdraw ₹6,000 from an account containing ₹5,000. | HTTP 400 and error response |
| 10 | `verifyRejectAccountBelowMinimumBalance` | Attempts to create an account with an opening balance of ₹100. | HTTP 400 and error response |

### Test 1: Account Creation

**Objective:** Verify that a new bank account can be created.

The test sends a POST request containing:

```json
{
  "ownerName": "Create Test",
  "balance": 5000,
  "accountType": "SAVINGS",
  "active": true
}
```

It checks:

- HTTP status is 201.
- Account ID is generated.
- Account number starts with `ACC-`.
- Owner name is correct.
- Opening balance is correct.
- Account type is SAVINGS.
- Account is active.

### Test 2: Retrieve All Accounts

**Objective:** Verify that the application returns all active accounts.

The test first creates an account and then sends a GET request.

It checks that the newly created account appears in the returned list.

### Test 3: Retrieve Account by ID

**Objective:** Verify that an individual account can be retrieved.

The test creates an account, captures its ID, and requests:

```text
GET /api/accounts/{id}
```

It checks that the returned ID and owner name match the created account.

### Test 4: Deposit Money

**Objective:** Verify that money is correctly added to an account.

Example:

```text
Initial balance = ₹5,000
Deposit amount  = ₹1,000
Expected balance = ₹6,000
```

The test checks that the API returns the updated balance.

### Test 5: Withdraw Money

**Objective:** Verify that money is correctly deducted from an account.

Example:

```text
Initial balance = ₹5,000
Withdrawal      = ₹1,000
Expected balance = ₹4,000
```

The test checks that the API returns the correct updated balance.

### Test 6: Transfer Money

**Objective:** Verify that money is transferred correctly between two accounts.

Example:

```text
Sender initial balance   = ₹5,000
Receiver initial balance = ₹2,000
Transfer amount          = ₹1,000

Sender final balance     = ₹4,000
Receiver final balance   = ₹3,000
```

The test checks the transfer response and retrieves both accounts to verify their updated balances.

### Test 7: Transaction History

**Objective:** Verify that successful transactions are recorded.

The test:

1. Creates an account.
2. Deposits ₹500.
3. Requests the account's transaction history.
4. Checks that at least one transaction exists.
5. Checks that the transaction type is `DEPOSIT`.

### Test 8: Reject Zero Deposit

**Objective:** Ensure that zero-value deposits are not accepted.

Example:

```text
Deposit amount = ₹0
```

The service rejects the request because the deposit amount must be greater than zero.

Expected result:

```text
HTTP 400 Bad Request
success = false
```

### Test 9: Reject Withdrawal with Insufficient Balance

**Objective:** Prevent users from withdrawing more money than they have.

Example:

```text
Available balance = ₹5,000
Withdrawal amount = ₹6,000
```

The application rejects the withdrawal because the account does not have enough money.

Expected result:

```text
HTTP 400 Bad Request
success = false
```

### Test 10: Reject Account Below Minimum Opening Balance

**Objective:** Verify that an account cannot be opened below the minimum opening balance.

Example:

```text
Requested opening balance = ₹100
Minimum opening balance   = ₹500
```

The application rejects the request.

Expected result:

```text
HTTP 400 Bad Request
success = false
```

### Additional Application Test

The separate `BankingApiApplicationTests` test checks whether the Spring Boot application context can load successfully under the test configuration.

This is different from the 10 REST Assured API tests.

---

## 13. Banking Rules and Validations

The service applies the following rules.

| Operation | Validation |
|---|---|
| Account creation | Owner name is required |
| Account creation | Minimum opening balance is ₹500 |
| Deposit | Amount must be greater than zero |
| Deposit | Maximum single deposit is ₹1,00,000 |
| Deposit | Account must be active |
| Withdrawal | Amount must be greater than zero |
| Withdrawal | Account must be active |
| Withdrawal | Sufficient balance must be available |
| Withdrawal | At least ₹500 must remain |
| Transfer | Sender and receiver cannot be the same account |
| Transfer | Amount must be greater than zero |
| Transfer | Both accounts must be active |
| Transfer | Sender must have sufficient funds |
| Transfer | At least ₹500 must remain in sender's account |

### What happens when validation fails?

The application returns a structured error response.

Example:

```json
{
  "success": false,
  "message": "Deposit amount must be positive",
  "timestamp": "2026-11-26T..."
}
```

The timestamp will be generated when the error occurs.

The current global exception handler maps runtime validation errors to HTTP 400.

### How is a transfer handled?

The transfer service uses Spring's `@Transactional` annotation.

It updates the sender's balance, updates the receiver's balance, and records both transaction entries within a transaction boundary.

This helps keep the related database operations together.

---

## 14. API Endpoint Reference

Base URL:

```text
http://localhost:8080
```

| HTTP method | Endpoint | Description |
|---|---|---|
| POST | `/api/accounts` | Create an account |
| GET | `/api/accounts` | Retrieve all active accounts |
| GET | `/api/accounts/{id}` | Retrieve an account by ID |
| POST | `/api/accounts/{id}/deposit?amount=1000` | Deposit money |
| POST | `/api/accounts/{id}/withdraw?amount=500` | Withdraw money |
| POST | `/api/transfer?fromId=1&toId=2&amount=1000` | Transfer money |
| GET | `/api/transactions/{accountId}` | Retrieve transaction history |

### Account creation request

```json
{
  "ownerName": "Akanksh Test",
  "balance": 5000,
  "accountType": "SAVINGS",
  "active": true
}
```

Supported account types:

```text
SAVINGS
CURRENT
```

### Common HTTP status codes

| Status code | Meaning |
|---:|---|
| 200 | Request completed successfully |
| 201 | Account created successfully |
| 400 | Request rejected because of a validation or business rule |
| 500 | Unexpected server-side error |

---

## 15. Project Structure

```text
banking-transaction-api/
│
├── src/
│   │
│   ├── main/
│   │   │
│   │   ├── java/com/akanksh/banking_api/
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── AccountController.java
│   │   │   │
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── Account.java
│   │   │   │   ├── AccountType.java
│   │   │   │   ├── Transaction.java
│   │   │   │   ├── TransactionStatus.java
│   │   │   │   └── TransactionType.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── AccountRepository.java
│   │   │   │   └── TransactionRepository.java
│   │   │   │
│   │   │   ├── service/
│   │   │   │   └── AccountService.java
│   │   │   │
│   │   │   └── BankingApiApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties.example
│   │
│   └── test/
│       └── java/com/akanksh/banking_api/
│           ├── AccountApiTest.java
│           └── BankingApiApplicationTests.java
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

### Important files

| File | Responsibility |
|---|---|
| `AccountController.java` | Handles API requests |
| `AccountService.java` | Contains banking logic and validations |
| `Account.java` | Defines account information |
| `Transaction.java` | Defines transaction information |
| `AccountRepository.java` | Database operations for accounts |
| `TransactionRepository.java` | Database operations for transactions |
| `GlobalExceptionHandler.java` | Handles application errors |
| `AccountApiTest.java` | REST Assured API tests |
| `BankingApiApplicationTests.java` | Spring application context test |
| `pom.xml` | Maven dependencies and build configuration |

---

## 16. Troubleshooting

### Problem 1: MySQL connection error

Check:

- Is MySQL Server running?
- Did you create `banking_db`?
- Is the username correct?
- Is the password correct?
- Is MySQL listening on port 3306?

### Problem 2: Port 8080 already in use

Another application may already be using port 8080.

Stop the other application or change `server.port` in your local configuration.

If you change the port, also update the `BASE_URL` in `AccountApiTest.java`, because the tests currently use port 8080.

### Problem 3: API returns connection refused

Make sure the application is running:

```powershell
.\mvnw.cmd spring-boot:run
```

Keep the application running while sending requests from another terminal.

### Problem 4: Automated tests fail to connect

Start the application in one terminal first.

Then execute the tests in a second terminal:

```powershell
.\mvnw.cmd -Dtest=AccountApiTest test
```

### Problem 5: Account creation returns HTTP 400

Check:

- Owner name is not empty.
- Opening balance is at least ₹500.
- Account type is `SAVINGS` or `CURRENT`.

### Problem 6: Withdrawal or transfer is rejected

Check:

- The account exists.
- The account is active.
- The amount is positive.
- The sender has sufficient balance.
- At least ₹500 remains after the operation.

### Problem 7: Maven wrapper does not run

Check Java:

```powershell
java -version
```

Check the Maven wrapper:

```powershell
.\mvnw.cmd --version
```

Run these commands from the project root.

---

## 17. Project Background and Maintainer

**Maintained and extended by Akanksh Nalam**

GitHub: https://github.com/akankshnalam02

Repository: https://github.com/akankshnalam02/banking-transaction-api

### Work included in this repository

- Updated the Java package namespace to `com.akanksh.banking_api`.
- Updated the Maven group ID to `com.akanksh`.
- Added REST Assured API automation tests.
- Tested account creation and retrieval.
- Tested deposit and withdrawal operations.
- Tested transfers between two accounts.
- Tested transaction history.
- Tested invalid deposit, insufficient withdrawal balance, and minimum opening balance scenarios.
- Executed and verified the Maven test suite.

### Project background

This repository adapts and extends the public Banking Transaction API project by **Gayatri Edigar**. The existing implementation has been reused and modified; original authorship is not claimed for code that was reused.

---

**Thank you for exploring the Banking Transaction REST API!**

A good way to understand the project is to download it, configure MySQL, start the application, create two sample accounts, perform deposits and withdrawals, transfer money between them, inspect transaction history, and finally run the automated test suite.
