# Vipers E-Commerce Kotlin Backend

This module contains the Kotlin + Spring Boot rewrite of the Vipers E-Commerce API, implemented following Clean Architecture principles.

## Requirements

- JDK 21+
- Gradle (wrapper included)
- PostgreSQL (local) or Docker

## Local Development

### 1. Configure Database

By default the application expects PostgreSQL running on `localhost:5432` with database `vipersdb`, user `vipers`, password `vipers123` (see `src/main/resources/application-dev.yml`).

### 2. Run the Application

```bash
./gradlew bootRun
```

Swagger UI is available at <http://localhost:8080/swagger-ui>.

### 3. Run Tests

```bash
./gradlew test
```

Domain/application tests use MockK, repository tests spin up PostgreSQL via Testcontainers, and controller tests use Spring's `@WebMvcTest`.

## Database Migrations

Flyway manages schema migrations. New migrations should be added under `src/main/resources/db/migration` with the naming pattern `V__description.sql`.

To apply migrations locally:

```bash
./gradlew flywayMigrate
```

## Docker

A multi-stage `Dockerfile` is provided. You can build and run the service alongside PostgreSQL via the root `docker-compose.yml`:

```bash
docker compose up --build backend
```

The backend service runs with the `docker` Spring profile and automatically executes Flyway migrations at startup.
