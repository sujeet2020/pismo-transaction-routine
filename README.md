# Pismo Transaction Routine - Java / Spring Boot

This is a reference implementation of the **Pismo Transaction Routine** challenge using **Java 17** and **Spring Boot**.

## Tech stack

- Java 17
- Spring Boot (Web + Validation)
- In-memory repositories (no external DB needed)
- Maven
- Dockerfile included

## How to run

### Prerequisites

- Java 17+
- Maven 3.8+

### Build and run

```bash
mvn clean package
mvn spring-boot:run
```

The service will start on `http://localhost:8080`.

### Using Docker

```bash
mvn clean package -DskipTests
docker build -t pismo-transaction-routine .
docker run -p 8080:8080 pismo-transaction-routine
```

## API

### 1. Create Account

**POST** `/accounts`

Request:

```json
{
  "document_number": "12345678900"
}
```

Response:

```json
{
  "account_id": 1,
  "document_number": "12345678900"
}
```

### 2. Get Account

**GET** `/accounts/{accountId}`

Response:

```json
{
  "account_id": 1,
  "document_number": "12345678900"
}
```

### 3. Create Transaction

**POST** `/transactions`

Request:

```json
{
  "account_id": 1,
  "operation_type_id": 4,
  "amount": 123.45
}
```

- `operation_type_id`:
  - `1` = CASH PURCHASE (amount stored as negative)
  - `2` = INSTALLMENT PURCHASE (negative)
  - `3` = WITHDRAWAL (negative)
  - `4` = PAYMENT (positive)

Response:

```json
{
  "transaction_id": 1,
  "account_id": 1,
  "operation_type_id": 4,
  "amount": 123.45,
  "event_date": "2025-01-01T10:32:07.7199222"
}
```

> Business rule: purchase and withdrawal operations are stored with **negative** amounts, payment with **positive**.

Access H2 Console

After starting the app, open:

👉 http://localhost:8081/h2-console

Use this JDBC URL:

jdbc:h2:mem:pismo


Press Connect.

You will see tables:

ACCOUNTS
TRANSACTIONS

