# Employee Management System (EMS)

A complete Java backend project showcasing REST APIs with Spring Boot 2.7.2, Spring Data JPA, Spring Security (role-based), H2/MySQL, and Swagger (springdoc).

## Quick Start (H2 - in-memory)

```bash
mvn clean install
mvn spring-boot:run
```

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:emsdb`, user: `sa`, no password)

**Default Users** (HTTP Basic Auth):
- `admin` / `admin123` (ROLE_ADMIN)
- `manager` / `manager123` (ROLE_MANAGER)
- `employee` / `employee123` (ROLE_EMPLOYEE)

## Switch to MySQL

1. Create DB: `CREATE DATABASE emsdb;`
2. Edit `src/main/resources/application-mysql.properties` with your username/password.
3. Run with: `mvn spring-boot:run -Dspring-boot.run.profiles=mysql`

## API Summary

- `GET /api/employees` — list all (AUTH required; any role)
- `GET /api/employees/{id}` — get by id
- `POST /api/employees` — create (ROLE_ADMIN)
- `PUT /api/employees/{id}` — update (ROLE_ADMIN or ROLE_MANAGER)
- `DELETE /api/employees/{id}` — delete (ROLE_ADMIN)

## Project Highlights

- Clean layered architecture: entity → repository → service → controller
- Role-based access with Spring Security
- Validation with `javax.validation`
- OpenAPI/Swagger docs via springdoc
- Seed data via `data.sql`
