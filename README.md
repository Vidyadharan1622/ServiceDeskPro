# ServiceDeskPro
**Enterprise IT Service Management System** · Java 17 · Spring Boot · MySQL

ServiceDeskPro is a REST API for internal IT support. Employees submit and track issues; agents work on tickets; administrators assign work and monitor service metrics.

## Features
- JWT authentication and BCrypt password hashing.
- Employee, agent and admin roles. Public registration can only create employee accounts.
- Ticket creation, status/priority changes, assignment, comments and dashboard counts.
- Request validation, centralized API errors and Swagger/OpenAPI.
- MySQL persistence, Docker Compose and GitHub Actions CI.

## Stack
Java 17, Spring Boot 3.3.5, Spring Security, JJWT, Spring Data JPA/Hibernate, MySQL 8, Maven, springdoc-openapi, JUnit 5.

## Run locally
1. Install JDK 17, Maven 3.9+ and MySQL 8.
2. Create database `servicedeskpro` (or keep `createDatabaseIfNotExist=true`).
3. Export the variables in `.env.example` in your shell. Spring Boot does not automatically load a plain `.env` file. Change the database password, JWT secret and admin password.
4. Run `mvn spring-boot:run`.
5. Open `http://localhost:8080/swagger-ui.html` for interactive API docs.

### Docker
Set `DB_PASSWORD`, `JWT_SECRET` and `ADMIN_PASSWORD` in your environment, then run `docker compose up --build`. API: port 8080; MySQL: port 3306. Data persists in the `mysql_data` volume.

## Initial administrator
At startup, an admin account is seeded from `ADMIN_EMAIL` and `ADMIN_PASSWORD` if it does not already exist. Defaults are for local development only; override them before deployment. New registrations are always EMPLOYEE. To create an agent, promote a trusted account to role `AGENT` using an administrative database operation.

## REST API
All routes below require `Authorization: Bearer <token>` except registration, login and OpenAPI docs.

| Method | Path | Purpose | Access |
|---|---|---|---|
| POST | `/api/auth/register` | Register employee | Public |
| POST | `/api/auth/login` | Obtain JWT | Public |
| POST | `/api/tickets` | Create ticket | Authenticated |
| GET | `/api/tickets` | List tickets visible to user | Authenticated |
| GET | `/api/tickets/{id}` | Ticket details | Owner or staff |
| PATCH | `/api/tickets/{id}/status` | Change status | Owner may close; staff may update |
| PATCH | `/api/tickets/{id}/priority` | Change priority | Agent/admin |
| PATCH | `/api/tickets/{id}/assignee` | Assign agent | Admin |
| POST | `/api/tickets/{id}/comments` | Add comment | Owner or staff |
| GET | `/api/tickets/{id}/comments` | Read comments | Owner or staff |
| GET | `/api/dashboard` | Ticket metrics | Agent/admin |

### Example calls
Register:
```bash
curl -X POST http://localhost:8080/api/auth/register -H 'Content-Type: application/json' -d '{"name":"Alex Employee","email":"alex@example.com","password":"StrongPass123"}'
```
Login:
```bash
curl -X POST http://localhost:8080/api/auth/login -H 'Content-Type: application/json' -d '{"email":"alex@example.com","password":"StrongPass123"}'
```
Create a ticket (replace TOKEN):
```bash
curl -X POST http://localhost:8080/api/tickets -H 'Authorization: Bearer TOKEN' -H 'Content-Type: application/json' -d '{"title":"VPN connection issue","description":"Unable to connect to office VPN.","category":"NETWORK","priority":"HIGH"}'
```

## Data model
- `users`: name, unique email, BCrypt password hash and role.
- `tickets`: requester, optional assignee, category, priority, status and timestamps.
- `ticket_comment`: ticket discussion, author and timestamp.

Hibernate creates/updates tables at startup for this portfolio build. For production, use Flyway migrations, HTTPS, managed secrets, rate limiting, pagination, comprehensive audit events and stronger operational monitoring.

## Tests
Run `mvn test`. The included Spring context smoke test checks application wiring against the configured MySQL database. Add Testcontainers-based integration tests and broader authorization coverage before production use.

## Resume description
**ServiceDeskPro – Enterprise IT Service Management System** | Java 17, Spring Boot, Spring Security, JWT, MySQL, JPA, REST, Docker
- Built a role-based IT service desk backend with JWT authentication and employee, agent and admin access controls.
- Developed REST endpoints for ticket creation, assignment, priority/status workflows, comments and dashboard metrics using Spring Data JPA and MySQL.
- Added request validation, centralized exception handling, Swagger documentation, Docker deployment and GitHub Actions CI.

## Future enhancements
SLA timers/escalations, email notifications, advanced search and pagination, attachments, refresh tokens, audit-event history, frontend dashboard and Flyway migrations.
