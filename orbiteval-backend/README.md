# OrbitEval Backend

Spring Boot backend for OrbitEval, providing user management, question management, submission records, and code judging orchestration.

## Stack

- Spring Boot 2.7.x
- MyBatis Plus
- MySQL
- Redis session support
- Knife4j API documentation
- Pluggable code sandbox strategy

## Run Locally

```bash
./mvnw spring-boot:run
```

Default API base URL: `http://localhost:8121/api`.

## Configuration

Set database credentials with environment variables before running in shared environments:

```bash
ORBITEVAL_DB_URL=jdbc:mysql://localhost:3306/ORBITEVAL
ORBITEVAL_DB_USERNAME=root
ORBITEVAL_DB_PASSWORD=your_password
```
