# BT3 Payment AOP Custom Annotation

## Create database

```sql
CREATE DATABASE bt3_payment;
```

## Test domestic payment

POST http://localhost:8080/api/payments/domestic

```json
{
  "amount": 500000,
  "currency": "VND"
}
```

## Test international payment

POST http://localhost:8080/api/payments/international

Header:

```txt
X-OTP: 123456
```

Body:

```json
{
  "amount": 200,
  "currency": "USD"
}
```

## Test refund

POST http://localhost:8080/api/payments/refund

Header:

```txt
X-Role: MANAGER
```

Body:

```json
{
  "transactionCode": "TXN999",
  "amount": 100
}
```

## SQL Injection / XSS validation test

```json
{
  "transactionCode": "TXN999' OR '1'='1",
  "amount": 100
}
```

Expected: 400 Bad Request.
