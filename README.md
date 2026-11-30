# TEN Day 3 – Global Error Handlers

A beginner-level Spring Boot project demonstrating centralized exception handling using `@ControllerAdvice`, custom exceptions, SLF4J, and Logback.

## Overview

This project demonstrates how to:
- Handle exceptions globally using `@ControllerAdvice`.
- Create custom exceptions using `RuntimeException`.
- Handle specific exceptions using `@ExceptionHandler`.
- Log application errors using SLF4J and Logback.
- Return structured JSON error responses with appropriate HTTP status codes.

## Technologies Used

- Java 25
- Spring Boot 4.2.0
- Spring Web
- SLF4J
- Logback
- Maven

## Project Structure

```text
src/main/java/
└── org.example.tenday3globalerrorhandlers/
    ├── controller/
    │   └── StudentController.java
    ├── exception/
    │   ├── GlobalExceptionHandler.java
    │   └── ResourceNotFoundException.java
    ├── model/
    │   └── Student.java
    └── TenDay3GlobalErrorHandlersApplication.java
```

## Features

### 1. Custom Exception

Created `ResourceNotFoundException` by extending `RuntimeException`.

### 2. Global Exception Handler

Implemented `GlobalExceptionHandler` using `@ControllerAdvice` to handle exceptions across the application.

### 3. Exception Handling

- `ResourceNotFoundException` returns HTTP 404.
- Generic `Exception` returns HTTP 500.

### 4. Logging

Used SLF4J Logger with Logback to record application errors.

### 5. Structured JSON Responses

Error responses include:
- Timestamp
- HTTP status
- Error description
- Exception message

## API Testing

Base URL: `http://localhost:8084`

| Endpoint | Expected Result |
|---|---|
| GET `/students/1` | 200 OK |
| GET `/students/99` | 404 Not Found |
| GET `/students/error` | 500 Internal Server Error |

## Sample Error Response

**404 Not Found**

```json
{
  "error": "Not Found",
  "message": "Student not found with ID: 99",
  "status": 404
}
```

**500 Internal Server Error**

```json
{
  "error": "Internal Server Error",
  "message": "Something went wrong",
  "status": 500
}
```

## How to Run

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Allow Maven to download dependencies.
4. Run `TenDay3GlobalErrorHandlersApplication.java`.
5. Test the endpoints using a browser or API client.

## Learning Outcome

Successfully implemented centralized exception handling, custom exceptions, structured error responses, and application logging using Spring Boot.

---

**TEN – Day 3 | Task 2: Global Error Handlers**
