# User API – 99.co Backend Assignment

This project is the **User Service** implementation for the 99.co Backend Engineering Assignment.

The service provides REST API endpoints to manage user data, including creating users, retrieving user details, and listing users with pagination.

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- REST API

## Configuration

Default application configuration:

| Property | Value |
|---|---|
| Application Port | 6001 |
| Database | PostgreSQL |
| Database Name | user-service |
| Java Version | 17 |

Update the database credentials in `application.properties` according to your local environment.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/users` | Create a new user |
| GET | `/users` | Retrieve users with pagination |
| GET | `/users/{id}` | Retrieve user details by ID |

### Create User

**POST** `/users`

Request:
{
  "name": "Herdi Zulfiqri"
}

### Get Users

**GET** `/users?page_num=1&page_size=10`

### Get User by ID

**GET** `/users/{id}`

## How to Run

1. Make sure Java 17, Maven, and PostgreSQL are installed.
2. Create the PostgreSQL database.
3. Configure the database connection in `application.properties`.
4. Run the application:

```bash
mvn spring-boot:run
```

Or, using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The service will be available at:

`http://localhost:6001`

## Assignment Submission

Developed as part of the 99.co Backend Engineering Assignment.

**Author:** Herdi Zulfiqri