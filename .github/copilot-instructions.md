# IncOps coding standards

- Use Java 21 for backend code.
- Follow SOLID principles and keep the backend a clean modular monolith; do not introduce microservices prematurely.
- Follow REST API best practices and use DTOs for request and response boundaries.
- Use constructor injection; avoid field injection.
- Centralize exception-to-HTTP response mapping in the global exception handler.
- Validate external input with Bean Validation and return clear client errors.
- Keep secrets and credentials out of source control; use environment-based configuration.
- Add unit and integration tests using JUnit 5, Mockito, and Spring Boot test support where appropriate.
- Keep AI integrations isolated inside the backend AI module initially.
- Keep controllers thin and place domain behavior in the appropriate module when functionality is introduced.
