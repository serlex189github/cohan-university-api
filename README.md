# Cohan University API

Stack: Spring Boot 3, Java 21, JPA (JOINED), MapStruct, Flyway, MySQL, springdoc-openapi.

## Requisitos
- Java 21
- Maven 3.9+
- MySQL en `localhost:3306` con DB `university_db` (user: `root`, pass: `admin`)

```sql
CREATE DATABASE IF NOT EXISTS university_db;
```

## Ejecutar
```bash
mvn spring-boot:run
```
Swagger UI: http://localhost:8080/swagger-ui.html

## Endpoints (CRUD)
- `/api/addresses`
- `/api/persons`
- `/api/students`
- `/api/professors`

## Notas
- Estrategia JPA: `JOINED`
- `spring.jpa.hibernate.ddl-auto=validate`
- Migraciones en `src/main/resources/db/migration/`
