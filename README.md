# Hello World REST API

A Spring Boot 4 REST API service implementing a simple greeting endpoint with input validation.

## Prerequisites
- Java 25
- Gradle 9.2.1 (Wrapper included)

## Setup
Ensure you have Java 25 installed and configured.

## Running the Application
To start the web service:
```bash
./gradlew bootRun
```
The application will start on `http://localhost:8080`.

## Testing the Application
You can interact with the API using `curl`:

**Valid Request (A-M):**
```bash
curl "http://localhost:8080/hello-world?name=Alice"
# Output: {"message":"Hello Alice"}
```

**Invalid Request (N-Z):**
```bash
curl "http://localhost:8080/hello-world?name=Noddy"
# Output: {"error":"Invalid Input"}
```

## Running Tests
To execute the unit tests:
```bash
./gradlew test
```

## Build And Docker
To build the application and create a Docker image:
```bash
./gradlew clean build
./gradlew bootBuildImage
```
or can user custom dockerfile in the root directory and execute the build-docker.sh script
```bash
./build-docker.sh
```

## Implementation Details
- **Framework:** Spring Boot 4.0.0
- **Service Layer:** `GreetingService` encapsulates business logic.
- **Exception Handling:** `GlobalExceptionHandler` with `@ControllerAdvice` handles errors globally.
- **Controller:** `GreetingController` delegates to service.
- **Validation:** Logic in Service layer.
- **Tests:** Comprehensive suite:
    - **Unit:** `GreetingServiceTest`
    - **Mock:** `GreetingControllerTest` (mocks service)
    - **Integration:** `GreetingIntegrationTest` (end-to-end component wiring)

## Architectural Choices
- **Service Layer Pattern:** Standard separation of concerns.
- **Global Exception Handling:** Centralized error management using Spring's `@ControllerAdvice`.
- **Standalone MockMvc:** Used for testing to avoid heavy spring context loading issues and focus on logic verification.
- **Java Records:** Used for response DTOs (`GreetingResponse`, `ErrorResponse`).
