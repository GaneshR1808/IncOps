# IncOps

IncOps is a personal project for an AI-powered enterprise incident management platform. This repository starts as a modular monolith with a Spring Boot API and a reserved frontend workspace. Incident workflows and AI integrations are intentionally not implemented yet.

## Architecture

- **Backend:** Java 21 and Spring Boot 3.5, organized as a modular monolith.
- **Database:** PostgreSQL with Flyway-managed migrations; the database initialization script enables the `vector` extension for future AI features.
- **Frontend:** Reserved for a future standalone Angular application.
- **AI:** Future integrations such as LangChain4j and Azure OpenAI / Microsoft Foundry will be isolated in the backend AI module.

The backend owns the API and persistence boundaries. Domain modules are kept inside one deployable application until there is a concrete need to separate them.

## Technology stack

- Java 21, Spring Boot 3.5, Maven
- Spring Web, Spring Security, Spring Data JPA, Bean Validation
- PostgreSQL, Flyway, pgvector
- Spring Boot Actuator, Springdoc OpenAPI / Swagger UI
- JUnit 5, Mockito, Spring Boot Test
- Future frontend: Angular standalone, TypeScript, SCSS, Angular Material
- Future AI: LangChain4j, Azure OpenAI / Microsoft Foundry

## Prerequisites

- Java 21
- Docker Desktop or another Docker Compose-compatible runtime
- Maven 3.9+ (or use the included Maven Wrapper)

## Run PostgreSQL

Create a local environment file from the example and replace the placeholder password:

```powershell
Copy-Item .env.example .env
```

```bash
docker compose up -d postgres
docker compose ps
```

The database listens on `localhost:5432`, persists data in the `incops-postgres-data` volume, and runs `database/init/01-extensions.sql` when the database volume is first initialized.

## Run the backend

Set the database variables in the shell where the backend will run. For PowerShell:

```powershell
$env:DB_URL = "jdbc:postgresql://localhost:5432/incops"
$env:DB_USERNAME = "incops"
$env:DB_PASSWORD = "your-local-password"
```

Start the application with the development profile:

```powershell
cd backend
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=dev
```

On macOS or Linux, use `./mvnw spring-boot:run -Dspring-boot.run.profiles=dev`.

The API and actuator database configuration require a reachable PostgreSQL database and the three environment variables above. Spring Security permits the application and actuator health endpoints, plus Swagger/OpenAPI documentation, without authentication; other API routes require HTTP Basic authentication. Spring Security's generated development password is printed in the backend startup log.

## API and Swagger

- Application health: <http://localhost:8080/api/v1/health>
- Actuator health: <http://localhost:8080/actuator/health>
- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI document: <http://localhost:8080/v3/api-docs>

## Run tests and package

From `backend/`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
```

## Repository structure

```text
backend/                  Spring Boot application and tests
frontend/                 Reserved for future Angular initialization
database/
  migrations/             Shared Flyway SQL migrations
  init/                   PostgreSQL initialization scripts
infra/azure/              Reserved for future Azure infrastructure
docs/
  architecture/           Architecture notes
  api/                    API documentation
.github/
  copilot-instructions.md  Repository coding standards
docker-compose.yml         Local PostgreSQL with pgvector
.env.example              Local environment variable template
```
