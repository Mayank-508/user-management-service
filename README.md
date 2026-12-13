# Lending Authentication Service

Java 21 / Spring Boot / Spring Security / JWT / Spring Data JPA / PostgreSQL. No Lombok.

## Open

Extract the ZIP, then open the `lending-auth-service` folder (the folder containing `pom.xml`) in IntelliJ IDEA. Set
Project SDK and Maven importer JDK to Java 21 and allow Maven to import.

## Database

Create the database in DBeaver:

```sql
CREATE
DATABASE lending_auth_db;
```

Local defaults in `application.properties`: localhost:5432, database `lending_auth_db`, username `postgres`, password
`12345`. Override with `DB_PASSWORD` if needed. Do not commit real credentials.

## Run

Use IntelliJ's Maven tool window -> Lifecycle -> `spring-boot:run`, or configure Maven in IntelliJ. The Maven Wrapper
scripts are not bundled in this ZIP.

## API

- `POST /auth/signup`: public customer signup (creates User only).
- `POST /auth/login`: common login; returns access token + role.
- `GET /users/me`: authenticated profile lookup; send `Authorization: Bearer <token>`.

Signup/login JSON:

```json
{
  "email": "customer@example.com",
  "password": "StrongPassword123"
}
```

## Architecture

- User stores shared credentials and role.
- Admin and Employee store role-specific data and each reference User one-to-one.
- BorrowerProfile is optional and may belong to any existing User.
- Manager is an Employee attribute and receives `ROLE_EMPLOYEE` plus `ROLE_MANAGER`.
- Frontend calls `/users/me` after login.

## Important scope notes

This is a learning scaffold, not production-ready. Admin and employee provisioning APIs/services are not implemented
yet. Provision the initial admin securely with a BCrypt password hash and a matching Admin profile row. Employee
creation should be admin-only and transactional. Borrower onboarding, loan application APIs, refresh tokens, database
migrations, rate limiting, audit logging, CORS policy and integration tests remain to be implemented. Replace the
development JWT signing key and local database password before deployment.
