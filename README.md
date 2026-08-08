# ⭐ Hotel Review Service

A REST microservice for managing hotel reviews, built with **Spring Boot**, **Spring Data JPA**, and **MySQL**.

The service is part of the **Hotel Reservation System** and is responsible for creating, retrieving, and deleting hotel reviews through a REST API.

It runs as an independent Spring Boot application with its own database and communicates with the main application through **Spring Cloud OpenFeign**.

---

# What's This?

The **Hotel Review Service** was developed as a separate microservice for the Hotel Reservation System.

Instead of storing and managing reviews inside the main application, all review-related functionality is isolated in this independent service.

The microservice has its own:

- Spring Boot application
- REST API
- Business logic
- Repository layer
- Database
- Validation
- Exception handling
- Logging
- Automated tests

The main Hotel Reservation System consumes the REST API using **OpenFeign**.

---

# Architecture

The complete system consists of two independent applications:

```text
┌─────────────────────────────────┐
│    Hotel Reservation System     │
│                                 │
│        Main Application         │
│          Port: 8080             │
└───────────────┬─────────────────┘
                │
                │ OpenFeign / REST
                ▼
┌─────────────────────────────────┐
│      Hotel Review Service       │
│                                 │
│        REST Microservice        │
│          Port: 8081             │
└───────────────┬─────────────────┘
                │
                ▼
        hotel_review_service
             MySQL DB
```

The two applications are independently deployable and use separate databases.

---

# Tech Stack

### Backend

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Spring Validation
- Hibernate
- Maven
- Lombok

### Database

- MySQL
- H2 for integration testing

### Testing

- JUnit 5
- Mockito
- Spring Test
- MockMvc
- JaCoCo / IntelliJ Coverage

---

# REST API

The microservice exposes REST endpoints for hotel review management.

Base URL:

```text
http://localhost:8081
```

## Get All Reviews

```http
GET /reviews
```

Returns all hotel reviews.

Example response:

```json
[
  {
    "id": "review-uuid",
    "reviewerName": "Nikol",
    "rating": 5,
    "comment": "Excellent hotel experience.",
    "createdOn": "2026-08-08T12:00:00"
  }
]
```

---

## Create Review

```http
POST /reviews
```

Creates a new hotel review.

Example request:

```json
{
  "reviewerName": "Nikol",
  "rating": 5,
  "comment": "Excellent hotel experience."
}
```

The submitted data is validated before the review is stored.

---

## Delete Review

```http
DELETE /reviews/{id}
```

Deletes the review with the specified UUID.

If the review does not exist, the service returns an appropriate error response.

---

# Review Model

Each review contains:

```text
id
reviewerName
rating
comment
createdOn
```

The primary key uses a **UUID**.

The rating must be between:

```text
1 - 5
```

Reviews are stored independently from the main reservation database.

---

# Validation

The service validates incoming review data using Jakarta Bean Validation and additional business validation.

Validation includes:

- Reviewer name is required
- Rating is required
- Rating must be between 1 and 5
- Comment is required
- Comment length is limited
- Invalid review data is rejected before persistence

Invalid requests return an appropriate HTTP status and structured error response.

---

# Exception Handling

The microservice uses centralized REST exception handling through:

```java
@ControllerAdvice
```

Custom exceptions include:

```text
ReviewNotFoundException
InvalidReviewDataException
```

Validation errors are also handled centrally.

Instead of returning an HTML error page, the REST service returns a structured JSON response.

Example:

```json
{
  "status": 404,
  "message": "Review not found.",
  "timestamp": "2026-08-08T12:00:00"
}
```

HTTP status codes are used according to the result of the request, including:

```text
200 OK
201 Created
204 No Content
400 Bad Request
404 Not Found
500 Internal Server Error
```

---

# Logging

Important operations are logged using **SLF4J**.

Logging includes:

- Successful review creation
- Successful review deletion
- Invalid ratings
- Missing reviewer names
- Invalid comments
- Attempts to delete nonexistent reviews
- Validation failures
- Unexpected server errors

This provides visibility into both successful operations and application errors.

---

# Integration with Hotel Reservation System

The microservice is consumed by the main Hotel Reservation System through **Spring Cloud OpenFeign**.

The main application uses the review service to:

- Retrieve reviews
- Submit reviews
- Delete reviews

The user interacts with the review functionality through the main application's Thymeleaf interface while the review data itself is managed by this microservice.

This separates the review domain from the main reservation domain.

Main application repository:

```text
https://github.com/nikol65/hotel-reservation-system
```

---

# Testing

The microservice contains automated tests for its main application layers.

## Unit Tests

`ReviewServiceTest` tests the business logic using **JUnit 5** and **Mockito**.

The tests cover scenarios such as:

- Successful review creation
- Successful review deletion
- Invalid rating
- Missing reviewer name
- Invalid comment
- Attempt to delete a nonexistent review

---

## Repository Integration Test

`ReviewRepositoryIntegrationTest` verifies persistence using an **H2 in-memory database**.

The production MySQL database is therefore not required when running the repository integration tests.

---

## REST API Tests

`ReviewControllerApiTest` tests the REST controller and HTTP behavior using Spring's testing infrastructure.

This verifies the communication layer independently from the user interface of the main application.

---

# Test Coverage

The final automated test suite passes successfully.

```text
Tests: 13
Failures: 0
Errors: 0
Skipped: 0
```

The final measured line coverage is approximately:

```text
85%
```

This exceeds the required **70% line coverage**.

---

# Running Locally

## Requirements

- Java 21
- Maven
- MySQL

---

## 1. Clone the Repository

```bash
git clone https://github.com/nikol65/hotel-review-service.git
```

Open the project in IntelliJ IDEA or another Java IDE.

---

## 2. Create the Database

Create a MySQL database:

```text
hotel_review_service
```

---

## 3. Configure MySQL

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL credentials.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hotel_review_service
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

The service runs on port:

```properties
server.port=8081
```

---

## 4. Start the Application

Run:

```text
HotelReviewServiceApplication
```

or use Maven:

```bash
mvn spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The REST service will be available at:

```text
http://localhost:8081
```

---

# Running the Tests

On Windows:

```powershell
.\mvnw.cmd test
```

Or:

```bash
mvn test
```

The tests use an H2 in-memory database where database integration is required.

---

# Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── bg/softuni/hotel_review_service/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── repository/
│   │       └── service/
│   │
│   └── resources/
│       └── application.properties
│
└── test/
    ├── java/
    │   └── bg/softuni/hotel_review_service/
    │       ├── controller/
    │       ├── repository/
    │       └── service/
    │
    └── resources/
        └── application.properties
```

---

# Related Project

This microservice is designed to work together with:

**Hotel Reservation System**

```text
https://github.com/nikol65/hotel-reservation-system
```

Main application:

```text
Port 8080
```

Review microservice:

```text
Port 8081
```

Both applications should be running to use the complete hotel platform.

---

# What I Learned

This microservice provided practical experience with:

- Designing REST APIs
- Separating functionality into independent services
- REST communication between Spring Boot applications
- Spring Cloud OpenFeign
- Spring Data JPA
- DTO-based API communication
- Jakarta Bean Validation
- REST exception handling
- HTTP status codes
- Structured JSON error responses
- Application logging
- Unit testing with Mockito
- Repository integration testing
- REST API testing
- H2 test databases
- Test coverage measurement

The project demonstrates how a specific domain can be extracted from a larger application and implemented as an independent service while still integrating with the main system.

---

# Future Improvements

Possible future enhancements include:

- Review editing
- Pagination
- Review sorting
- Average hotel rating
- Review statistics
- Authentication between services
- Docker deployment
- Service discovery
- API documentation with OpenAPI / Swagger

---

# Author

**Nikol Dimitrova**

Part of the Hotel Reservation System university project, built with Spring Boot and REST-based microservice architecture.
