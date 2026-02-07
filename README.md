# Health Management System

A comprehensive, microservices-based healthcare management platform designed to streamline operations between patients, doctors, and administrative staff. This system facilitates secure user authentication, patient record management, doctor availability scheduling, appointment booking, and automated notifications.

## Project Architecture

The application follows a distributed microservices architecture, ensuring scalability, maintainability, and loose coupling between components.

### Core Services

1.  **API Gateway (Port 8080)**: The single entry point for all client requests, handling routing, load balancing, and cross-cutting concerns.
2.  **Auth Service (Port 8081)**: Manages user registration, authentication, and role-based access control (RBAC) using JWT tokens.
3.  **Patient Service (Port 8082)**: Handles patient profile management, medical history, and personal information.
4.  **Doctor Service (Port 8083)**: Manages doctor profiles, specializations, availability, and consultation fees.
5.  **Appointment Service (Port 8084)**: Orchestrates the entire appointment lifecycle, including booking, rescheduling, cancellation, and status updates.
6.  **Records Service (Port 8085)**: Stores and retrieves patient medical records and consultation notes.
7.  **Notification Service (Port 8086)**: Handles asynchronous communication (e.g., email, SMS) for appointment confirmations and reminders.

### Frontend

-   **React + TypeScript**: A responsive, modern web interface built with React and TypeScript for type safety.
-   **Vite**: Next-generation frontend tooling for fast builds and development.
-   **Tailwind CSS**: Utility-first CSS framework for rapid and consistent UI development.
-   **TanStack Query**: Powerful data fetching and state management library.

## Prerequisites

Before running the application, ensure you have the following installed:

-   **Java Development Kit (JDK) 17+**: Required for compiling and running Spring Boot applications.
-   **Apache Maven**: Dependency management and build tool for Java.
-   **Node.js (v18+) & npm**: Runtime environment for the frontend application.
-   **Docker & Docker Compose**: Recommended for running dependent services like PostgreSQL and Redis.
-   **PostgreSQL**: Relational database management system (if running without Docker).

## Getting Started

### 1. Database Setup

Ensure PostgreSQL is running on port `5432`. Create a database named `healthdb` and a user `healthuser` with password `healthpassword`. Alternatively, modify the `application.properties` files in each service to match your database configuration.

If using Docker, you can start the database using the provided `docker-compose.yml`:

```bash
docker-compose up -d postgres redis
```

### 2. Backend Setup

Each microservice is a standalone Spring Boot application. To start the backend:

1.  Navigate to the project root directory.
2.  Build the project using Maven:
    ```bash
    mvn clean install -DskipTests
    ```
3.  Start the services individually or use a script. For development, you can run each service using:
    ```bash
    java -jar target/service-name-0.0.1-SNAPSHOT.jar
    ```
    Ensure the API Gateway is running to route requests correctly.

### 3. Frontend Setup

1.  Navigate to the frontend directory:
    ```bash
    cd frontend
    ```
2.  Install dependencies:
    ```bash
    npm install
    ```
3.  Start the development server:
    ```bash
    npm run dev
    ```
    The application will be accessible at `http://localhost:5173`.

## Deployment

For production deployment, utilizing Docker containers orchestrated by Docker Compose or Kubernetes is recommended.

1.  **Build Docker Images**: Create Dockerfiles for each service.
2.  **Compose Services**: Define service dependencies, networks, and volumes in `docker-compose.yml`.
3.  **Run**: Execute `docker-compose up -d --build` on your server.

## Contributing

1.  Fork the repository.
2.  Create a feature branch (`git checkout -b feature/AmazingFeature`).
3.  Commit your changes (`git commit -m 'Add some AmazingFeature'`).
4.  Push to the branch (`git push origin feature/AmazingFeature`).
5.  Open a Pull Request.

## License

This project is licensed under the MIT License - see the LICENSE file for details.
