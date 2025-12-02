# Loan Management - Spring Boot

A minimal, production-oriented starting point for a Loan Management System using Spring Boot.

## Features included
- Entities: Customer, Loan, Payment
- Repositories (Spring Data JPA)
- Services and ServiceImpl (business logic)
- REST Controllers (CRUD)
- DTOs and simple mapping
- H2 in-memory database for quick start
- OpenAPI/Swagger UI

Run:
```
mvn spring-boot:run
```
Open Swagger UI: http://localhost:8080/swagger-ui.html

## New: Customer & Payment modules
Endpoints added:
- Customers: POST /api/v1/customers, GET /api/v1/customers, GET /api/v1/customers/{id}, PUT /api/v1/customers/{id}, DELETE /api/v1/customers/{id}
- Payments: POST /api/v1/payments, GET /api/v1/payments, GET /api/v1/payments/{id}, GET /api/v1/payments?loanId=, DELETE /api/v1/payments/{id}

## Full Feature Update
- JWT Authentication (register/login) with basic password hashing.
- Role support (ROLE_USER, ROLE_ADMIN).
- Amortization schedule endpoint: GET /api/v1/loans/{id}/schedule
- Dockerfile and docker-compose.yml to run with Postgres.
- GitHub Actions CI workflow to build and run tests.

## Run locally
`mvn spring-boot:run` (uses H2 in-memory DB)
Swagger UI: http://localhost:8080/swagger-ui.html

## Docker
Build and run with: `docker-compose up --build`
