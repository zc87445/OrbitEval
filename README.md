# OrbitEval

OrbitEval is a full-stack online judge platform for programming practice, problem management, code submission, and automated judging.

## Modules

- `orbiteval-frontend`: Vue 3 + TypeScript client built with Arco Design and Monaco Editor.
- `orbiteval-backend`: Spring Boot service with MyBatis Plus, Knife4j API docs, and pluggable code sandbox judging.

## Quick Start

### Backend

```bash
cd orbiteval-backend
./mvnw spring-boot:run
```

The backend API is served at `http://localhost:8121/api` by default.

### Frontend

```bash
cd orbiteval-frontend
npm install
npm run serve
```

## Configuration

Database and middleware credentials are read from environment variables where possible. Update the local application profile before deploying to a shared environment.
