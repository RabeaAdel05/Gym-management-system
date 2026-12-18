# Gym Management System

A RESTful Gym Management System built with **Java and Spring Boot** to manage gym trainers, membership plans, members, and subscriptions.

The system allows administrators to manage gym data, assign trainers to members, create membership subscriptions, and enforce business rules such as trainer capacity and active subscription restrictions.

## Features

- Manage trainers, members, and membership plans.
- Assign a trainer to each member.
- Change a member's assigned trainer.
- Create and manage member subscriptions.
- Automatically calculate subscription end dates.
- Validate incoming requests.
- Handle business rule violations with appropriate HTTP status codes.
- Centralized exception handling.
- DTO-based API responses instead of exposing JPA entities.
- Prevent deletion of records that are referenced by other records.

## Technologies Used

- **Java 17**
- **Spring Boot**
- **Spring Web** – Building RESTful APIs.
- **Spring Data JPA** – Database operations and ORM.
- **Hibernate** – Entity management and schema validation.
- **PostgreSQL** – Relational database.
- **Jakarta Bean Validation** – Request validation.
- **Maven** – Dependency management and build automation.
- **Postman** – API testing.

## Project Architecture

The application follows a layered architecture to separate responsibilities and maintain clean, maintainable code.

- **Controller Layer:** Handles HTTP requests and responses.
- **Service Layer:** Contains business logic and business rules.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Defines database entities and relationships.
- **DTO Layer:** Handles request and response data.
- **Exception Layer:** Contains custom exceptions and centralized exception handling.

## Database Configuration

The application uses PostgreSQL as its relational database.

Configure your database connection in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gym_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

**Important:**

- Create the database `gym_db` before running the application.
- The application uses `ddl-auto=validate` to validate the database schema against the JPA entities.
- Hibernate will not automatically create, update, or modify database tables.
- Database tables must already exist and match the entity mappings.

## How to Run

### Prerequisites

- Java 17 or later.
- PostgreSQL.
- Maven.
- Git.

### Steps

1. Clone the repository:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

2. Navigate to the project directory:

```bash
cd Gym
```

3. Create the PostgreSQL database:

```sql
CREATE DATABASE gym_db;
```

4. Configure the database credentials in `application.properties`.

5. Ensure that the database schema has been created and matches the JPA entities.

6. Run the application:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### 1. Trainers

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/trainers` | Get all trainers |
| GET | `/api/trainers/{id}` | Get trainer by ID |
| POST | `/api/trainers` | Create a trainer |
| PUT | `/api/trainers/{id}` | Update a trainer |
| DELETE | `/api/trainers/{id}` | Delete a trainer |
| GET | `/api/trainers/{id}/members` | Get all members assigned to a trainer |

### 2. Plans

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/plans` | Get all plans |
| GET | `/api/plans/{id}` | Get plan by ID |
| POST | `/api/plans` | Create a plan |
| PUT | `/api/plans/{id}` | Update a plan |
| DELETE | `/api/plans/{id}` | Delete a plan |

### 3. Members

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/members` | Get all members |
| GET | `/api/members/{id}` | Get member by ID |
| POST | `/api/members` | Create a member |
| PUT | `/api/members/{id}` | Update a member |
| DELETE | `/api/members/{id}` | Delete a member |
| PUT | `/api/members/{id}/trainer` | Change member's trainer |
| GET | `/api/members/{id}/subscriptions` | Get member's subscriptions |

**Note:** A `trainerId` must be provided when creating or updating a member, according to the request DTO.

### 4. Subscriptions

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/subscriptions` | Get all subscriptions |
| POST | `/api/subscriptions` | Create a subscription |
| DELETE | `/api/subscriptions/{id}` | Delete a subscription |

A subscription request requires:

- `memberId`
- `planId`
- `startsOn`

Example request:

```json
{
  "memberId": 1,
  "planId": 1,
  "startsOn": "2026-12-18"
}
```

The subscription end date is calculated automatically using the subscription start date and the plan duration:

```java
startsOn.plusMonths(plan.getMonths())
```

The API also provides the remaining subscription duration in months and days.

## Validation

The application validates incoming requests using Jakarta Bean Validation.

### General Validation

- Names are required.
- Required fields cannot be null or blank.
- Invalid request data returns HTTP `400 Bad Request`.
- Validation errors include the affected field names and error messages.
- Referenced IDs must exist in the database; otherwise, HTTP `404 Not Found` is returned.

### Member Validation

- Member phone number must contain exactly 11 digits.
- Phone numbers must be unique.
- Every member must have an existing trainer assigned.

### Plan Validation

- Plan duration must be between 1 and 12 months.
- Plan price must be greater than zero.
- Plan names must be unique.

## Business Rules

The system enforces the following business rules:

1. **Unique Plan Names:** Two plans cannot have the same name. Returns `409 Conflict`.

2. **Active Subscription Restriction:** A member cannot create a new subscription while they already have an active subscription that has not expired. Returns `409 Conflict`.

3. **Trainer Capacity:** A trainer cannot have more than 10 members. This rule applies when creating a member and when changing a member's trainer. Returns `409 Conflict`.

4. **Unique Member Phone:** A phone number cannot be assigned to more than one member. Returns `409 Conflict`.

5. **Referential Integrity:** Records cannot be deleted while other records reference them. Returns `409 Conflict` with a meaningful error message.

6. **Subscription End Date:** The end date is automatically calculated using the subscription start date and the selected plan duration.

7. **Existing References:** If a request references a trainer, member, or plan that does not exist, the API returns `404 Not Found`.

## HTTP Status Codes & Exception Handling

The application uses custom exceptions and a centralized `GlobalExceptionHandler` to return consistent error responses.

| Status Code | Description |
|---|---|
| 200 OK | Request completed successfully |
| 201 Created | Resource created successfully |
| 204 No Content | Resource deleted successfully |
| 400 Bad Request | Invalid request data or validation failure |
| 404 Not Found | Requested resource or referenced ID does not exist |
| 409 Conflict | Business rule violation or duplicate data |
| 500 Internal Server Error | Unexpected server-side error |

### Error Handling

Examples of handled errors:

- Trainer not found.
- Member not found.
- Plan not found.
- Subscription not found.
- Duplicate member phone number.
- Duplicate plan name.
- Active subscription already exists.
- Trainer capacity exceeded.
- Attempting to delete a referenced record.

All handled errors return meaningful messages instead of exposing database exceptions or stack traces.

## Postman Collection & API Testing

A Postman collection is included in the repository to test all available API endpoints.

The collection covers:

- Successful CRUD operations.
- Creating and updating trainers.
- Creating and updating plans.
- Creating and updating members.
- Assigning and changing trainers.
- Creating, retrieving, and deleting subscriptions.
- Retrieving members by trainer.
- Retrieving subscriptions by member.
- Validation error scenarios.
- Not-found scenarios.
- Conflict scenarios.
- Business rule violations.

### Error Test Cases

| Scenario | Expected Status |
|---|---|
| Create member with invalid phone number | 400 |
| Create member with existing phone number | 409 |
| Create plan with invalid duration | 400 |
| Create plan with duplicate name | 409 |
| Create subscription with a non-existing member ID | 404 |
| Create subscription with a non-existing plan ID | 404 |
| Create another active subscription for the same member | 409 |
| Assign a member to a trainer who already has 10 members | 409 |
| Retrieve a non-existing resource | 404 |
| Delete a trainer with assigned members | 409 |
| Delete a plan referenced by subscriptions | 409 |
| Delete a member referenced by subscriptions | 409 |

**How to use the collection:**

1. Open Postman.
2. Import the provided `Gym.postman_collection.json` file.
3. Configure the base URL if necessary.
4. Run the requests individually or use Collection Runner.
5. Verify the returned HTTP status codes and response bodies.

## Project Structure

```text
src
 └── main
     ├── java
     │   └── com.gym
     │       ├── controller
     │       ├── service
     │       ├── repository
     │       ├── model
     │       ├── dto
     │       └── exception
     └── resources
         └── application.properties
```

*The package structure above represents the intended layered organization; adjust it to match the actual project packages.*

## Author

**Rabei Adel**

Java Backend Developer | Spring Boot

