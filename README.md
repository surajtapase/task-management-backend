# Task Management Backend

A Spring Boot 4 REST API for collaborative task tracking. It uses PostgreSQL for persistence, JWT bearer tokens for stateless authentication, and local disk storage for task attachments.

## Features

- Secure registration, login, and profile updates using BCrypt password hashes and JWTs.
- Teams with owner/member roles and member invitations by registered email.
- Task creation, assignment, status updates, deletion, filtering, sorting, pagination, and full-text-like title/description search.
- Per-task comments and authenticated multipart attachment upload/download.
- Request validation and consistent JSON error responses.

## Prerequisites

- Java 17+
- Maven 3.9+
- PostgreSQL 14+

Create the database:

```sql
CREATE DATABASE task_management;
```

Set these environment variables (or use the local defaults in `application.yml`):

```powershell
$env:DATABASE_URL = "jdbc:postgresql://localhost:5432/task_management"
$env:DATABASE_USERNAME = "postgres"
$env:DATABASE_PASSWORD = "your-password"
$env:APP_JWT_SECRET = "a-long-random-secret-with-at-least-32-characters"
```

Run the service:

```powershell
mvn spring-boot:run
```

The API starts at `http://localhost:8080`. Schema tables are created automatically for development (`ddl-auto: update`). Use migrations such as Flyway before production deployment.

## API overview

All endpoints except registration and login require `Authorization: Bearer <token>`.

| Method | Endpoint | Purpose |
| --- | --- | --- |
| POST | `/api/auth/register` | Create an account |
| POST | `/api/auth/login` | Receive JWT |
| GET/PATCH | `/api/users/me` | Read/update profile |
| POST/GET | `/api/teams` | Create/list my teams |
| GET | `/api/teams/{id}` | Team and members |
| POST | `/api/teams/{id}/members` | Owner adds registered member |
| POST/GET | `/api/tasks` | Create/search tasks |
| GET/PUT/DELETE | `/api/tasks/{id}` | Read/update/delete task |
| PATCH | `/api/tasks/{id}/status?status=COMPLETED` | Update workflow status |
| POST | `/api/tasks/{id}/comments` | Add comment |
| POST | `/api/tasks/{id}/attachments` | Upload `multipart/form-data` field `file` |
| GET | `/api/tasks/{taskId}/attachments/{attachmentId}` | Download attachment |

Task search parameters: `teamId`, `assigneeId`, `status` (`OPEN`, `IN_PROGRESS`, `COMPLETED`), `q`, `page`, `size`, and Spring sort (for example `sort=dueDate,asc`). With no `teamId` or `assigneeId`, `GET /api/tasks` returns the authenticated user’s assigned tasks.

### Example flow

```bash
# Register (the response contains token and user.id)
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{"name":"Asha","email":"asha@example.com","password":"password123"}'

# Create a team using the returned token
curl -X POST http://localhost:8080/api/teams -H "Authorization: Bearer TOKEN" -H "Content-Type: application/json" -d '{"name":"Product launch","description":"Q4 work"}'
```

## Tests

```powershell
mvn test
```

Tests run against an in-memory H2 database. Attachments default to an `uploads/` directory; configure `UPLOAD_DIR` to place them elsewhere.
