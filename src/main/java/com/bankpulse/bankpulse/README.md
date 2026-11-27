# BankPulse – Banking REST API

A backend banking application built using Java and Spring Boot. BankPulse provides REST APIs to manage bank accounts, perform deposits and withdrawals, and maintain transaction history using an H2 database.

## Features

- Create bank accounts
- View all accounts
- Retrieve account details by ID
- Deposit money
- Withdraw money
- View transaction history
- Update account holder name
- Delete accounts
- Input validation
- Error handling for invalid transactions and nonexistent accounts
- H2 database integration

## Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- REST API
- VS Code

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/accounts` | Get all accounts |
| POST | `/accounts` | Create an account |
| GET | `/accounts/{id}` | Get account by ID |
| PUT | `/accounts/{id}?name=NewName` | Update account holder name |
| DELETE | `/accounts/{id}` | Delete an account |
| POST | `/accounts/{id}/deposit` | Deposit money |
| POST | `/accounts/{id}/withdraw` | Withdraw money |
| GET | `/accounts/{id}/transactions` | Get transaction history |

## Example Requests

### Create Account

```json
{
  "holderName": "Vijay",
  "balance": 1000
}
```

### Deposit

```json
{
  "amount": 500
}
```

### Withdraw

```json
{
  "amount": 200
}
```

## Validation

- Account holder name cannot be empty.
- Account holder name cannot exceed 50 characters.
- Account balance cannot be negative when creating an account.
- Deposit amount must be greater than zero.
- Withdrawal amount must be greater than zero.
- Withdrawals cannot exceed the available balance.
- Invalid requests return HTTP 400.
- Missing accounts return HTTP 404.

## Database

BankPulse uses an H2 in-memory database and Spring Data JPA to store account and transaction records.

H2 Console:

`http://localhost:8081/h2-console`

## Testing

Tested using PowerShell HTTP requests and the H2 Console.

- Account creation
- Deposits
- Withdrawals
- Balance updates
- Transaction recording
- Invalid deposit rejection
- Insufficient balance rejection
- Nonexistent account handling

## Running the Project

1. Clone the repository.
2. Open the project folder.
3. Run the Spring Boot application.
4. Access the API at `http://localhost:8081/accounts`.

---

**Project:** BankPulse

**Developer:** Vijay

**Learning focus:** Java backend development, REST APIs, Spring Boot, database integration, and exception handling.