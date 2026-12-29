# Baocden CMS

Refactored full-stack CMS with **Spring Boot (Java 21 + PostgreSQL + Flyway + JWT)** backend and **React + TypeScript (Vite)** frontend.

## Structure

- `backend/` — Spring Boot REST API (`com.baocden.cms`)
- `frontend/` — React + TypeScript SPA
- `docker-compose.yml` — Local PostgreSQL database
- `.env.example` — Environment variable template (never commit `.env`)

## Quick Start

### 1. Start PostgreSQL
```bash
docker compose up -d
```

### 2. Run Backend
```bash
cd backend
./mvnw spring-boot:run
```
API runs at `http://localhost:8080`. Flyway automatically runs `V1__init_schema.sql` on startup.

### 3. Run Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend runs at `http://localhost:5173` and proxies `/api` to `http://localhost:8080`.
