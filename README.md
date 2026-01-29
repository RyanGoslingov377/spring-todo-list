# Создаём README.md файл
@'
# Todo List Spring Boot Application

A modern, full-featured **Todo List** application built with **Spring Boot 3.4.4** that demonstrates REST API development, microservice communication, and modern Java practices.

## 🚀 Features

### 📋 Core Todo Management
- **CRUD Operations** - Create, Read, Update, Delete tasks
- **Task Status Tracking** - NEW, IN_PROGRESS, DONE
- **Automatic Timestamps** - Created and updated timestamps
- **Validation** - Input validation with Jakarta Validation API

### 🛠️ Technical Features
- **RESTful API** - Clean REST endpoints with Swagger documentation
- **External API Integration** - Feign Client for age prediction service
- **Database** - H2 in-memory database with JPA
- **Object Mapping** - MapStruct for DTO-entity conversion
- **API Documentation** - OpenAPI 3.0 with Swagger UI
- **Logging** - Structured logging with SLF4J

## 🏗️ Architecture
Spring Boot 3.4.4
├── Spring Web MVC
├── Spring Data JPA
├── Spring Cloud OpenFeign
├── MapStruct (Object Mapping)
├── H2 Database
├── Lombok
└── SpringDoc OpenAPI

text

## 📁 Project Structure
src/main/java/org/example/todolistspringboot/
├── TodoListSpringBootApplication.java # Main application class
├── client/
│ └── NameAge.java # Feign client for external API
├── controller/
│ ├── TaskController.java # Task CRUD operations
│ └── FactController.java # External API integration
├── dto/
│ ├── TaskDtoRequest.java # Task request DTO
│ ├── TaskDtoResponse.java # Task response DTO
│ └── AgeDto.java # Age API response DTO
├── entity/
│ ├── Task.java # Task JPA entity
│ └── TaskStatus.java # Status enum
├── exception/
│ └── TaskNotFoundException.java # Custom exception
├── mapper/
│ └── TaskMapper.java # MapStruct mapper
├── repository/
│ └── TaskRepository.java # Spring Data JPA repository
└── service/
└── TaskService.java # Business logic layer

text

## 🔧 API Endpoints

### Task Management
POST /tasks/add - Create new task
GET /tasks/findAll - Get all tasks
GET /tasks/findById - Get task by ID (query param: id)
PUT /tasks/update - Update task by ID (query param: id)
DELETE /tasks/delete - Delete task by ID (query param: id)

text

### External API Integration
GET /open/age - Get age prediction by name (uses agify.io API)

text

### Development Tools
GET /swagger-ui.html - Swagger UI interface
GET /h2-console - H2 database console

text

## ⚙️ Configuration

### Application Properties
```yaml
server.port: 8081

spring:
  datasource:
    url: jdbc:h2:file:./data/todolist
    driver-class-name: org.h2.Driver
  jpa:
    hibernate.ddl-auto: update
    show-sql: true
  h2:
    console.enabled: true

user.service.url: "https://api.agify.io"  # External age prediction API
Dependencies
Spring Boot 3.4.4

Spring Data JPA - Database access

Spring Cloud OpenFeign - HTTP client

H2 Database - In-memory database

MapStruct - Object mapping

Lombok - Reduced boilerplate

SpringDoc OpenAPI - API documentation

Jakarta Validation - Input validation

🚀 Quick Start
Prerequisites
Java 17 or higher

Maven 3.6+

Installation & Running
bash
# Clone the repository
git clone https://github.com/RyanGoslingov377/spring-todo-list.git
cd spring-todo-list

# Build the project
mvn clean package

# Run the application
mvn spring-boot:run

# Or using the JAR
java -jar target/todo-list-spring-boot-0.0.1-SNAPSHOT.jar
Access Points
Application: http://localhost:8081

Swagger UI: http://localhost:8081/swagger-ui.html

H2 Console: http://localhost:8081/h2-console

JDBC URL: jdbc:h2:file:./data/todolist

Username: sa

Password: (empty)

📊 Database Schema
sql
CREATE TABLE TASK (
    ID BIGINT PRIMARY KEY AUTO_INCREMENT,
    TITLE VARCHAR(255) NOT NULL,
    DESCRIPTION VARCHAR(1000),
    STATUS VARCHAR(20),
    CREATED_AT TIMESTAMP,
    UPDATED_AT TIMESTAMP
);
🔐 Validation Rules
Task Request Validation
title: Required, not blank

description: Required, not blank

status: Required, must be one of: NEW, IN_PROGRESS, DONE

🌐 External API Integration
The application integrates with Agify.io API for age prediction:

Endpoint: /open/age?name={name}

Example: GET /open/age?name=Ryan

Response: {"count": 12345, "name": "Ryan", "age": 28}

🧪 Testing
bash
# Run all tests
mvn test

# Run with coverage report
mvn jacoco:report
📈 Monitoring & Logging
Logging Level: INFO (configurable in application.properties)

Structured Logs: All service methods include detailed logging

Error Handling: Custom exceptions with meaningful messages

🚧 Future Enhancements
Planned Features
User authentication and authorization

Task categories and tags

Task due dates and reminders

Email notifications

File attachments for tasks

Task prioritization

Advanced search and filtering

Technical Improvements
Docker containerization

Kubernetes deployment

PostgreSQL/MariaDB support

Redis caching

Metrics with Micrometer

Distributed tracing

🤝 Contributing
Fork the repository

Create a feature branch (git checkout -b feature/AmazingFeature)

Commit changes (git commit -m 'Add AmazingFeature')

Push to branch (git push origin feature/AmazingFeature)

Open a Pull Request

📄 License
This project is licensed under the MIT License - see the LICENSE file for details.

👨‍💻 Author
Ryan Itkev

GitHub: @RyanGoslingov377