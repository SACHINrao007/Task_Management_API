# Transport Management Application

## Project Overview

Transport Management Application is a RESTful backend service developed using Java and Spring Boot. The application provides APIs for managing transport-related tasks such as creating, updating, retrieving, deleting, and listing tasks.

The project is designed using:

* SOLID Principles
* Object-Oriented Programming (OOPS)
* Domain-Driven Design (DDD)
* Clean Code Practices
* Test-Driven Development (TDD)

The application uses an in-memory datastore and does not require any external database setup.

---

# Features

## Core Features

* Create Task
* Update Task
* Get Task By ID
* Delete Task
* List All Tasks
* Filter Tasks By Status
* Sort Tasks By Due Date

---

# Task Model

| Field       | Type      | Description                      |
| ----------- | --------- | -------------------------------- |
| id          | String    | Auto-generated unique identifier |
| title       | String    | Task title                       |
| description | String    | Task description                 |
| status      | Enum      | PENDING, IN_PROGRESS, DONE       |
| dueDate     | LocalDate | Future due date                  |

---

# Technologies Used

| Technology  | Version |
| ----------- | ------- |
| Java        | 21      |
| Spring Boot | 3.x     |
| Maven       | Latest  |
| JUnit 5     | Latest  |
| Mockito     | Latest  |
| Lombok      | Latest  |

---

# Project Architecture

The project follows Domain-Driven Design architecture.

```text
src/main/java/com/transportmanagement

├── controller
├── service
│   ├── impl
├── repository
│   ├── impl
├── entity
├── dto
├── exception
├── validation
├── config
└── util
```

---

# Design Principles Used

## SOLID Principles

### Single Responsibility Principle

Each layer has a dedicated responsibility.

### Open Closed Principle

Application components are extensible without modifying existing code.

### Liskov Substitution Principle

Interface implementations are interchangeable.

### Interface Segregation Principle

Small and focused interfaces are used.

### Dependency Inversion Principle

Services depend on abstractions instead of concrete implementations.

---

# Design Patterns Used

* Repository Pattern
* Builder Pattern
* DTO Pattern
* Factory Pattern
* Strategy Pattern

---

# API Endpoints

## Create Task

### Request

```http
POST /tasks
```

### Sample Request Body

```json
{
  "title": "Complete Backend API",
  "description": "Implement Spring Boot REST APIs",
  "status": "IN_PROGRESS",
  "dueDate": "2026-06-10"
}
```

### Response

```json
{
  "id": "1a2b3c",
  "title": "Complete Backend API",
  "description": "Implement Spring Boot REST APIs",
  "status": "IN_PROGRESS",
  "dueDate": "2026-06-10"
}
```

---

## Get Task By ID

```http
GET /tasks/{id}
```

---

## Update Task

```http
PUT /tasks/{id}
```

---

## Delete Task

```http
DELETE /tasks/{id}
```

---

## Get All Tasks

```http
GET /tasks
```

---

## Filter Tasks By Status

```http
GET /tasks?status=PENDING
```

---

# Validation Rules

* Title is mandatory
* Due date is mandatory
* Due date must be a future date
* Status must be valid enum value

---

# Exception Handling

Global exception handling is implemented using:

* `@RestControllerAdvice`
* Custom Exceptions
* Validation Exception Handling

---

# Testing

The project contains:

## Unit Tests

* Service Layer Tests
* Repository Layer Tests
* Controller Layer Tests

## Integration Tests

* End-to-End API Testing
* Full CRUD Flow Validation

## Tools Used

* JUnit 5
* Mockito
* MockMvc

---

# Setup Instructions

## Prerequisites

Install the following:

* Java 21
* Maven
* IDE (IntelliJ IDEA recommended)

---

# Clone Repository

```bash
git clone <repository-url>
```

---

# Build Project

```bash
mvn clean install
```

---

# Run Application

```bash
mvn spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

# Run Tests

```bash
mvn test
```

---

# Sample Test Coverage

* Create task success
* Create task validation failure
* Get task success
* Get task not found
* Update task success
* Delete task success
* Delete task failure
* Filter by status
* Future date validation

---

# Future Improvements

* JWT Authentication
* Swagger/OpenAPI Documentation
* Docker Support
* PostgreSQL Integration
* Redis Caching
* Kafka Event Publishing
* Pagination
* Audit Logging
* Role-Based Access Control

---

# Assumptions

* Application uses in-memory datastore
* No database persistence
* Single-instance application
* REST APIs follow standard HTTP conventions

---

# Author

Sachin

---

# License

This project is developed for assessment and learning purposes.
