# Library Management System

A RESTful backend API for managing a library's books, members, and borrowing workflow — built with Spring Boot, PostgreSQL, and JWT-based authentication.

## Features

- **Book management** — full CRUD operations with inventory tracking (total vs. available copies)
- **Member registration & login** — secure password hashing with BCrypt
- **JWT authentication & role-based authorization** — `ADMIN` and `MEMBER` roles with distinct permissions
- **Borrow/return workflow** — automatic availability tracking, due dates, and overdue detection
- **Centralized error handling** — consistent JSON responses for validation errors, business rule violations, and database conflicts
- **Input validation** — server-side checks on all incoming data

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4 |
| Security | Spring Security, JWT (JJWT) |
| Database | PostgreSQL |
| ORM | Spring Data JPA / Hibernate |
| Build Tool | Maven |
| Boilerplate Reduction | Lombok |

## Architecture

The project follows a standard layered architecture:

```
Controller  →  Service  →  Repository  →  Database
   ↓              ↓
 DTOs        Business Logic
```

- **Controllers** handle HTTP requests/responses only
- **Services** contain business rules (availability checks, duplicate prevention, borrow/return logic)
- **Repositories** (Spring Data JPA) handle all database access
- **DTOs** decouple the API contract from internal entity structure
- **Global exception handler** converts all errors into a consistent response format

## Entity Relationships

- A `Member` can have many `BorrowRecord`s
- A `Book` can appear in many `BorrowRecord`s
- `BorrowRecord` is a dedicated join entity (not a plain many-to-many) so each borrow event can carry its own borrow date, due date, and return date

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL

### Setup

1. Clone the repository
   ```
   git clone https://github.com/jain-priyal1/Library-management-system.git
   ```

2. Create a PostgreSQL database named `library_db`

3. Set the following environment variables (or rely on the local defaults already in `application.properties`):

   | Variable | Description | Local Default |
   |---|---|---|
   | `DB_URL` | JDBC connection URL | `jdbc:postgresql://localhost:5432/library_db` |
   | `DB_USERNAME` | Database username | `postgres` |
   | `DB_PASSWORD` | Database password | _(none — must be set)_ |
   | `JWT_SECRET` | Secret key for signing JWTs | _(placeholder — replace for production)_ |
   | `PORT` | Server port | `8080` |

4. Run the application
   ```
   ./mvnw spring-boot:run
   ```

   Hibernate will automatically create all required tables on first run.

5. **Creating the first ADMIN account:** registration always creates a `MEMBER` by default (by design — self-service admin creation is a privilege escalation risk). To create an admin, register normally, then update that member's `role` column to `ADMIN` directly in the database.

## API Endpoints

### Auth
| Method | Endpoint | Access |
|---|---|---|
| POST | `/auth/login` | Public |

### Books
| Method | Endpoint | Access |
|---|---|---|
| POST | `/books/add` | ADMIN |
| GET | `/books/booklist` | Public |
| GET | `/books/fetch/{id}` | Public |
| PUT | `/books/update/{id}` | ADMIN |
| DELETE | `/books/delete/{id}` | ADMIN |

### Members
| Method | Endpoint | Access |
|---|---|---|
| POST | `/members/register` | Public |
| GET | `/members/memberlist` | ADMIN |
| GET | `/members/fetchmember/{id}` | Authenticated |
| GET | `/members/{id}/borrow-records` | Authenticated |

### Borrow Records
| Method | Endpoint | Access |
|---|---|---|
| POST | `/borrow-records/borrow` | Authenticated |
| POST | `/borrow-records/return/{id}` | Authenticated |
| GET | `/borrow-records/overdue` | ADMIN |

All endpoints return a consistent response shape:
```json
{
  "success": true,
  "message": "Descriptive message",
  "data": { }
}
```

## Authentication

1. Register via `POST /members/register`
2. Log in via `POST /auth/login` with email + password
3. Copy the returned `token`
4. For protected endpoints, add header: `Authorization: Bearer <token>`

## Key Design Decisions

- **BorrowRecord as a join entity, not `@ManyToMany`** — needed to store borrow/due/return dates on the relationship itself
- **Proactive duplicate checks before database constraints** — cleaner error messages, avoids relying on raw SQL exceptions
- **Stateless JWT authentication** — no server-side sessions, scales horizontally
- **Generic identical error message for failed login** (wrong email vs. wrong password) — prevents user enumeration attacks
- **Admin accounts are provisioned manually, not self-registered** — standard practice to prevent privilege escalation

## Future Improvements

- Refresh token support for longer-lived sessions
- Pagination on list endpoints
- Rate limiting on the login endpoint
- Unit/integration test coverage with JUnit and Mockito

## Author

**Priyal Jain**
[LinkedIn](https://www.linkedin.com/in/priyal-jain2) · [GitHub](https://github.com/jain-priyal1)
