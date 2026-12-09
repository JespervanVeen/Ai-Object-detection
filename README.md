# AI Object Detection

The repository contains a Lit JavaScript frontend and a Spring Boot Java API.

## Prerequisites

- Java 21 JDK
- Node.js 22.12+ (required by the Vite version in this project)

## Run the backend

In PowerShell, from the repository root:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080`. Try `http://localhost:8080/api/hello`.

## Run the frontend

In a second PowerShell terminal, from the repository root:

```powershell
cd frontend
npm install
npm run dev
```

Open the URL Vite prints (usually `http://localhost:5173`). Use **Check backend** to call the API. Vite forwards `/api` requests to Spring Boot.
