# AI Object Detection

The repository contains a Lit JavaScript frontend and a Spring Boot Java API.

## Prerequisites

- Java 21 JDK
- Node.js 22.12+ (required by the Vite version in this project)
- PostgreSQL
- Python with PyTorch, OpenCV, and pandas installed

## Set up the database

Create a PostgreSQL database named `objectdetection` (for example with `CREATE DATABASE objectdetection;`). The backend connects to `localhost:5432` with username `postgres` and password `postgres` by default. Override these settings with the `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` environment variables if your local PostgreSQL setup uses different values.

Hibernate creates or updates the tables when the backend starts. In IntelliJ's **Database** tool window, add a PostgreSQL data source using the same host, port, database, and credentials, then refresh the schema to see the `foto` table.

## Run the backend

In PowerShell, from the repository root:

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080`.
The backend expects to start from the `backend` directory. Python defaults to `python`, and the YOLO script and images are expected at `../yolohardcoded.py` and `src/main/resources/static/images`. Set `PYTHON_EXECUTABLE`, `YOLO_SCRIPT_PATH`, or `DEMO_IMAGES_DIRECTORY` if your setup uses different paths.

## Run the frontend

In a second PowerShell terminal, from the repository root:

```powershell
cd frontend
npm install
npm run dev
```

Open the URL Vite prints (usually `http://localhost:5173`). The page loads the ten demo photos from Spring Boot. Select a photo and press **Start YOLO** to show the detection result. Vite forwards `/api` and `/images` requests to Spring Boot.
