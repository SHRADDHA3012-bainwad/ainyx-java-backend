# Ainyx Java Backend — User Management API

A RESTful API built with Java and Spring Boot to manage users with name and date of birth, calculating age dynamically.

## Tech Stack
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA
- SQLite (database)
- Jakarta Validation
- Maven

## Project Structure

/src/main/java/com/ainyx/ainyx_java_backend/
├── controller/UserController.java
├── model/User.java
├── repository/UserRepository.java
├── service/UserService.java
└── AinyxJavaBackendApplication.java

## Setup & Run

1. Make sure Java 17+ is installed
2. Clone this repo
3. Run the application:
   ./mvnw spring-boot:run
4. Server runs at http://localhost:8080

## API Endpoints

| Method | Endpoint      | Description       |
|--------|---------------|-------------------|
| POST   | /users        | Create a new user |
| GET    | /users        | List all users    |
| GET    | /users/{id}   | Get user by ID    |
| PUT    | /users/{id}   | Update user       |
| DELETE | /users/{id}   | Delete user       |

## Example Request

POST /users
{
  "name": "Alice",
  "dob": "1990-05-10"
}

## Example Response

{
  "id": 1,
  "name": "Alice",
  "dob": "1990-05-10",
  "age": 36
}