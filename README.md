# NSBM Student Hub

An individual academic backend project built with Java 17, Spring Boot, and MySQL. The application demonstrates student record management through a REST API, layered backend architecture, relational data persistence, input validation, and introductory role-based access control.

## Project Overview

NSBM Student Hub is a backend learning project designed to manage student records containing a name, email address, batch, and GPA. It includes student management operations, database-backed user registration, HTTP Basic authentication, and role-based authorization.

The repository contains the backend service only; a frontend application is not included. The current implementation is intended for local academic development and is not production-ready.

## Features

- Student record creation, retrieval, updating, and deletion logic
- Paginated and sorted student listing
- MySQL persistence using Spring Data JPA and Hibernate
- Unique student email constraints and input validation
- User registration with a default user role
- Database-backed HTTP Basic authentication
- BCrypt password hashing
- Separate user and administrator authorization rules
- Centralized exception handling
- Basic Spring Boot application context test

## Technology Stack

| Technology | Purpose |
| --- | --- |
| Java 17 | Backend application development |
| Spring Boot 3.3.2 | Application framework and configuration |
| Spring Web | REST controllers and HTTP request handling |
| Spring Data JPA / Hibernate | Entity mapping and persistence |
| Spring Security | Authentication and authorization |
| Jakarta Bean Validation | Request and entity validation |
| MySQL / Connector-J | Relational database and JDBC connectivity |
| Maven | Dependency management and builds |
| Lombok | Reduction of Java boilerplate |
| JUnit 5 / Spring Boot Test | Basic application context testing |

## Backend Architecture

```mermaid
flowchart TD
    A[HTTP Client] --> B[Spring Security]
    B --> C[REST Controllers]
    C --> D[Service Layer]
    D --> E[JPA Repositories]
    E --> F[(MySQL Database)]
    C --> G[Global Exception Handler]
```

| Layer | Responsibility |
| --- | --- |
| Controller | Receives HTTP requests and invokes application services |
| Service | Handles student operations, registration, and business validation |
| Repository | Provides database access through Spring Data JPA |
| Entity | Defines student, user, and role data models |
| DTO | Defines registration request data |
| Security | Configures database-backed identity, password hashing, and role rules |
| Exception | Handles validation and application errors centrally |

## Database Design

The source defines the following entities and relationship:

| Table | Main fields |
| --- | --- |
| `students` | ID, name, unique email, batch, GPA |
| `users` | ID, unique username, password hash |
| `roles` | ID, unique role name |
| `user_roles` | User ID and role ID, representing a many-to-many association |

Student IDs are generated automatically. The student model validates non-empty names and batches, valid email format, and GPA values from 0.0 to 4.0. Email uniqueness is enforced by a database constraint and checked in the service layer.

Database schema creation and updates are configured through Hibernate. A successful local database connection and schema initialization have not yet been confirmed.

## API Reference

The configured development server uses port 8080. Routes below describe the implemented controller operations and intended access rules, not verified runtime responses.

| Method | Endpoint | Intended access | Operation |
| --- | --- | --- | --- |
| POST | `/api/auth/register` | Public | Register a user |
| GET | `/api/students` | USER, ADMIN | List students with pagination and sorting |
| POST | `/api/students` | ADMIN | Create a student |
| GET | `/api/students/{id}` | USER, ADMIN | Retrieve one student |
| PUT | `/api/students/{id}` | ADMIN | Update a student |
| DELETE | `/api/students/{id}` | ADMIN | Delete a student |

**Known implementation issue:** The three ID-based route annotations in `StudentController.java` currently contain a malformed path placeholder instead of `/{id}`. The intended endpoints are documented above; their routing requires correction and testing before they can be relied upon.

### Pagination and Sorting

The student listing operation accepts:

| Parameter | Default |
| --- | --- |
| `page` | 0 |
| `size` | 10 |
| `sortBy` | id |
| `direction` | asc |

Example intended request path:

```http
GET /api/students?page=0&size=10&sortBy=name&direction=asc
```

### Example Student Request

```json
{
  "name": "Sample Student",
  "email": "student@example.com",
  "batch": "25.1",
  "gpa": 3.75
}
```

Use fictional student records for local testing. No actual student data is needed.

### Authentication and Authorization

The application uses HTTP Basic authentication with user details loaded from the database. Passwords are hashed using BCrypt. User registration assigns the `ROLE_USER` role, while administrator access is configured separately.

The security filter configuration permits access to authentication routes, allows users and administrators to read student records, and restricts student write operations to administrators.

These are source-defined rules; the behavior has not been verified by endpoint tests. Known security limitations are listed below.

## Project Structure

The Maven application is currently nested inside two directories:

```text
nsbm-student-hub/
├── README.md
├── LICENSE
└── nsbm-student-hub (1)/
    └── nsbm-student-hub/
        ├── README.md
        ├── pom.xml
        └── src/
            ├── main/
            │   ├── java/lk/nsbm/studenthub/
            │   │   ├── config/
            │   │   ├── controller/
            │   │   ├── dto/
            │   │   ├── entity/
            │   │   ├── exception/
            │   │   ├── repository/
            │   │   ├── security/
            │   │   ├── service/
            │   │   └── NsbmStudentHubApplication.java
            │   └── resources/
            │       └── application.properties
            └── test/
                └── java/
```

## Local Development Setup

### Prerequisites

- Java Development Kit (JDK) 17
- Apache Maven
- A locally running MySQL-compatible database (the existing configuration targets MySQL)
- Git
- An HTTP client such as Postman, if planning to validate the API

### Clone and Open the Project

```powershell
git clone https://github.com/chaniru-weerasuriya/nsbm-student-hub.git
Set-Location -LiteralPath 'nsbm-student-hub/nsbm-student-hub (1)/nsbm-student-hub'
```

Verify the Java and Maven installation:

```powershell
java -version
mvn -version
```

### Configure the Database

The existing application configuration references the `nsbm_student_hub` database on localhost. Create a dedicated local development database and database user with appropriate access. Avoid using real student data or committing database credentials.

Spring Boot configuration can be overridden for a local PowerShell session:

```powershell
$env:SPRING_DATASOURCE_URL = 'jdbc:mysql://localhost:3306/nsbm_student_hub'
$dbCredential = Get-Credential -Message 'Local development database credentials'
$env:SPRING_DATASOURCE_USERNAME = $dbCredential.UserName
$env:SPRING_DATASOURCE_PASSWORD = $dbCredential.GetNetworkCredential().Password
Remove-Variable dbCredential
$env:SERVER_ADDRESS = '127.0.0.1'
```

The current code seeds a hardcoded demonstration administrator. Before accessing protected operations, replace the hardcoded default with a safely configured local credential and ensure any existing demonstration account is changed or removed. Do not expose this application to a network or use production credentials.

### Start the Application

From the directory containing `pom.xml`:

```powershell
mvn spring-boot:run
```

After ending the development session, close the PowerShell window to discard the session environment variables. These instructions describe the intended local setup. A successful build, database connection, and runtime execution are not currently confirmed.

## Testing and Validation

An application context test is included. It may require a working test database because the project loads the Spring Boot application context and its database configuration.

Run the Maven test suite after configuring an isolated local test database:

```powershell
mvn test
```

Suggested validation scenarios:

- Confirm that the application context initializes with the test database.
- Verify student creation and paginated listing.
- Correct the ID route mappings and test retrieve, update, and delete operations.
- Verify rejection of invalid email addresses, duplicate email addresses, and out-of-range GPA values.
- Verify that USER and ADMIN authorization rules behave as intended.
- Ensure registration responses never return password hashes.

These are proposed test cases, not confirmed passing results. No Postman testing results are currently recorded.

## Implementation Status

| Area | Status |
| --- | --- |
| Layered backend architecture | Implemented |
| Student CRUD service logic | Implemented |
| ID-based HTTP routing | Correction and validation required |
| MySQL persistence | Configured; connection not confirmed |
| Registration and role-based authentication | Implemented with known limitations |
| Input validation and exception handling | Implemented |
| Application context test | Included; latest result not recorded |
| Local execution and Postman API tests | Not confirmed |
| Public deployment | Not verified; not recommended in current state |

## Known Limitations and Future Improvements

This repository is an academic learning project rather than a production service. Areas requiring further work include:

- Correct malformed student ID route mappings.
- Remove hardcoded administrator credentials and externalize database configuration.
- Replace direct user-entity responses with a dedicated DTO that excludes password hashes.
- Review authentication, transport security, and the disabled CSRF configuration before considering any deployment.
- Avoid exposing internal database and exception details in API responses.
- Add request validation for pagination and supported sorting fields.
- Add isolated database, API integration, and role authorization tests.
- Simplify the nested project folder structure and consolidate documentation.
- Consider OpenAPI documentation and automated Maven checks in GitHub Actions.

## Learning Outcomes

- Designing layered Spring Boot REST APIs
- Implementing persistence with JPA, Hibernate, and relational databases
- Working with Java entities, repository interfaces, and service classes
- Applying data validation and database constraints
- Configuring introductory authentication and role-based authorization
- Hashing passwords using BCrypt
- Implementing pagination, sorting, and centralized error handling
- Managing dependencies and build configuration with Maven

## License

See the existing repository [LICENSE](LICENSE) file.

*Individual academic project developed for practical learning in Java, Spring Boot, MySQL, and backend engineering.*
