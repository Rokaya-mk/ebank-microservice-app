
# E-Banking Microservices Application

A full-stack banking application built with **Java, Spring Boot, Spring Cloud, and Angular**, following a microservices architecture.

The project demonstrates service discovery, API gateway routing, communication between independent backend services, and AI-powered chatbot integration using Spring AI and OpenAI.

## Architecture

The application is organized into independent services:

| Service | Description | Port |
|---|---|---:|
| Discovery Service | Service registration and discovery using Netflix Eureka | 8761 |
| API Gateway | Centralized API routing | 9999 |
| Customer Service | Customer management service | 8057 |
| Ebank Service | Banking account service | 8058 |
| AI Chatbot Service | AI assistant powered by OpenAI and Spring AI | 8059 |
| Angular Frontend | Web interface for banking features | 4200 (default) |

## Tech Stack

### Backend
- Java 21
- Spring Boot 4.2
- Spring Cloud
- Spring Cloud Gateway
- Netflix Eureka
- Spring Data JPA
- OpenFeign
- Resilience4j
- Spring AI
- OpenAI API
- H2 Database

### Frontend
- Angular 22
- TypeScript
- RxJS
- Bootstrap 5
- Bootstrap Icons

### API Documentation
- Springdoc OpenAPI / Swagger UI

## Project Structure

```text
ebank-microservice-app/
│
├── angular-frontend/       # Angular application
│
├── customer-service/       # Customer microservice
│
├── ebank-service/          # Banking account microservice
│
├── discovery-service/      # Netflix Eureka server
│
├── getway-service/         # Spring Cloud API Gateway
│
├── ebank-chatbot/          # AI chatbot service
│
├── screens/                # Application screenshots
│
├── pom.xml
└── README.md
```

## Key Technical Concepts

- **Microservices Architecture:** Independent services organized around specific responsibilities.
- **Service Discovery:** Netflix Eureka for service registration and discovery.
- **API Gateway:** Spring Cloud Gateway as a centralized entry point for backend requests.
- **Inter-service Communication:** Spring Cloud OpenFeign and service discovery dependencies.
- **Fault Tolerance:** Resilience4j integration.
- **AI Integration:** Spring AI and OpenAI for conversational capabilities.
- **Model Context Protocol (MCP):** Communication between the AI chatbot and backend services.
- **Frontend Integration:** Angular consumes backend APIs through HTTP requests.

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 21
- Maven
- Node.js and npm
- Angular CLI (if running Angular commands globally)
- An OpenAI API key for the chatbot

### 1. Clone the repository

```bash
git clone https://github.com/Rokaya-mk/ebank-microservice-app.git
cd ebank-microservice-app
```

### 2. Configure the OpenAI API key

Set your API key as an environment variable:

**Linux / macOS**
```bash
export OPENAI_API_KEY="your-api-key"
```

**Windows PowerShell**
```powershell
$env:OPENAI_API_KEY="your-api-key"
```

Do not commit API keys or other sensitive credentials to GitHub.

### 3. Start the backend services

Start each service in a separate terminal, following this order:

**1. Discovery Service**
```bash
cd discovery-service
mvn spring-boot:run
```

**2. Customer Service**
```bash
cd customer-service
mvn spring-boot:run
```

**3. Ebank Service**
```bash
cd ebank-service
mvn spring-boot:run
```

**4. API Gateway**
```bash
cd getway-service
mvn spring-boot:run
```

**5. AI Chatbot Service**
```bash
cd ebank-chatbot
mvn spring-boot:run
```

### 4. Start the Angular frontend

Open a new terminal:

```bash
cd angular-frontend
npm install
npm start
```

The Angular development server normally runs at:

http://localhost:4200

## Service Endpoints

| Service | URL |
|---|---|
| Eureka Dashboard | http://localhost:8761 |
| API Gateway | http://localhost:9999 |
| Customer Service | http://localhost:8057 |
| Ebank Service | http://localhost:8058 |
| AI Chatbot | http://localhost:8059 |

The Angular account component currently retrieves account data through:

```text
GET http://localhost:9999/EBANK-SERVICE/accounts
```

## Database

The customer and banking services are configured with H2 in-memory databases for local development.

The database is initialized in memory and data may be lost when the corresponding service restarts.

## Screenshots

Application screenshots are available in the `screens/` directory.

<!-- Add screenshots here using relative paths once their filenames are confirmed. -->

## Future Improvements

- Implement authentication and role-based authorization.
- Expand banking operations and transaction management.
- Add automated unit and integration tests.
- Introduce persistent database storage.
- Containerize services with Docker Compose.
- Improve frontend responsiveness and user experience.

## Author

**Rokaya M.**

- GitHub: https://github.com/Rokaya-mk

---

This project is developed for learning and demonstration purposes.