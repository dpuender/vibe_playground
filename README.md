# Vibe Playground - Partner Management System

The Vibe Playground is a modern, full-stack application designed for efficient Partner and Role management. It features a robust Spring Boot backend and an elegant SvelteKit frontend, both driven by a shared OpenAPI specification.

## 🚀 Overview

This repository contains both the client and server components of the Partner Management System:

- **Backend (`/server`):** A Spring Boot application providing a secure REST API.
- **Frontend (`/client`):** A SvelteKit application offering a responsive and premium user experience.
- **API Definition (`partner_api.yaml`):** The source of truth for the API, used to generate models and clients for both ends.

## 🛠️ Technology Stack

### Backend (Java/Spring Boot)
- **Framework:** Spring Boot 3
- **API:** OpenAPI Generator (Delegates & DTOs)
- **Security:** Spring Security (OAuth2/JWT)
- **Persistence:** Spring Data JPA with PostgreSQL
- **Testing:** JUnit 5, Mockito, and **Testcontainers** for database integration tests
- **Utilities:** Lombok, MapStruct

### Frontend (SvelteKit/TypeScript)
- **Framework:** SvelteKit (with Vite)
- **Styling:** Tailwind CSS & Material Design 3 principles
- **UI Components:** Shadcn-Svelte
- **Data Fetching:** TanStack Query (Svelte Query)
- **API Client:** Generated from OpenAPI spec
- **State Management:** Svelte Stores & URL-based state

## 📂 Project Structure

```
.
├── partner_api.yaml      # Shared OpenAPI Specification
├── compose.yml           # Docker Compose for local development (PostgreSQL)
├── client/               # SvelteKit Frontend
│   ├── src/lib/api       # Generated API client
│   └── ...
└── server/               # Spring Boot Backend
    ├── src/main/resources/api.yaml  # API spec copy (if applicable)
    └── ...
```

## 🏁 Getting Started

### Prerequisites
- Java 21+
- Node.js 20+
- Docker (for PostgreSQL & Testcontainers)
- Maven

### 1. Infrastructure
Start the local PostgreSQL database using Docker Compose:
```bash
docker-compose up -d
```

### 2. Backend Setup
Navigate to the `server` directory and build the project:
```bash
cd server
mvn clean install
mvn spring-boot:run
```
The API will be available at `http://localhost:8080`.

### 3. Frontend Setup
Navigate to the `client` directory, install dependencies, and start the development server:
```bash
cd client
npm install
npm run dev
```
The application will be available at `http://localhost:5173`.

## 📖 Documentation & Plans

Detailed architectural decisions and implementation roadmaps can be found in the following documents:
- [API Plan](API_Plan.md): Core requirements, resource definitions, and security.
- [Server Plan](Server_Plan.md): Backend technology stack and generator setup.
- [Client Plan](Client_Plan.md): Frontend architecture, routing, and UI components.

## 🧪 Testing

### Backend
Run all tests including integration tests (requires Docker):
```bash
cd server
mvn test
```

### Frontend
Check logic and component integrity:
```bash
cd client
npm run test:unit
```

---
*Built with ❤️ in the Vibe Playground.*
