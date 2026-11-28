# BankPulse – Banking REST API

A backend banking application built using Java and Spring Boot. BankPulse provides REST APIs to manage bank accounts, perform deposits and withdrawals, maintain transaction history, and handle validation and errors using an H2 database.

## Features

- Create bank accounts
- View all accounts
- Retrieve account details by ID
- Retrieve account balance
- Deposit money
- Withdraw money
- View transaction history
- Update account holder name
- Delete accounts
- Input validation
- Custom exception handling
- Centralized error handling
- Unit testing using JUnit and Mockito
- OpenAPI documentation
- H2 database integration

## Technologies Used

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Maven
- REST API
- JUnit 5
- Mockito
- Bean Validation
- SpringDoc OpenAPI
- VS Code

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/accounts` | Get all accounts |
| POST | `/accounts` | Create an account |
| GET | `/accounts/{id}` | Get account by ID |
| GET | `/accounts/{id}/balance` | Get account balance |
| PUT | `/accounts/{id}?name=NewName` | Update account holder name |
| DELETE | `/accounts/{id}` | Delete an account |
| POST | `/accounts/{id}/deposit` | Deposit money |
| POST | `/accounts/{id}/withdraw` | Withdraw money |
| GET | `/accounts/{id}/transactions` | Get transaction history |

## Example Requests

### Create Account

**POST `/accounts`**

```json
{
  "holderName": "Vijay",
  "balance": 1000
}
```

### Deposit

**POST `/accounts/1/deposit`**

```json
{
  "amount": 500
}
```

### Withdraw

**POST `/accounts/1/withdraw`**

```json
{
  "amount": 200
}
```

### Get Account Balance

**GET `/accounts/1/balance`**

Returns the account balance for the specified account.

## Validation

- Account holder name cannot be empty.
- Account holder name cannot exceed 50 characters.
- Account balance cannot be negative when creating an account.
- Deposit amount is required and must be greater than zero.
- Withdrawal amount is required and must be greater than zero.
- Withdrawals cannot exceed the available balance.
- Invalid requests return HTTP 400 Bad Request.
- Missing accounts return HTTP 404 Not Found.
- Unexpected errors return HTTP 500 Internal Server Error.

## Exception Handling

BankPulse uses custom exceptions and a centralized global exception handler.

- `AccountNotFoundException`
- `InsufficientFundsException`
- `GlobalExceptionHandler`

Error responses are returned in JSON format with a status code and message.

## Database

BankPulse uses an H2 in-memory database and Spring Data JPA to store account and transaction records.

H2 Console:

`http://localhost:8081/h2-console`

## API Documentation

OpenAPI documentation is generated using SpringDoc.

OpenAPI specification:

`http://localhost:8081/v3/api-docs`

Swagger UI:

`http://localhost:8081/swagger-ui.html`

## Testing

Unit tests are implemented using JUnit 5 and Mockito.

### AccountService tests

- Deposit increases the account balance.
- Withdrawal decreases the account balance.
- Withdrawal throws an exception when funds are insufficient.
- Deposit throws an exception when the account does not exist.

### Test Results

- Total tests: 5
- Failures: 0
- Errors: 0
- Skipped: 0

Run tests using:

```powershell
.\mvnw.cmd test
```

## Running the Project

1. Clone the repository.
2. Open the project folder in VS Code.
3. Run the application:

```powershell
.\mvnw.cmd spring-boot:run
```

4. Access the API:

`http://localhost:8081/accounts`

## Project

**Project:** BankPulse – Banking REST API

**Developer:** Vijay

**Learning Focus:** Java backend development, REST APIs, Spring Boot, database integration, validation, exception handling, unit testing, and API documentation.
