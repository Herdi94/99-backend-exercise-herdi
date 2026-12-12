# Public API

## Overview

Public API is the main entry point for client applications to interact with the User Service and Listing Service.

This service acts as an API orchestration layer that integrates multiple backend services and provides unified endpoints for user and listing management.

Public API does not maintain its own database. It communicates with the User Service and Listing Service through HTTP REST APIs.

## Architecture

The application consists of three services:

| Service | Technology | Port | Responsibility |
|---|---|---:|---|
| Public API | Java 17, Spring Boot | 8080 | Main API gateway and service orchestration |
| User Service | Java 17, Spring Boot | 6001 | User management |
| Listing Service | Python, Tornado, SQLite | 6000 | Listing management |

### Request Flow

```text
Client / Postman
       |
       v
   Public API
       |
       +--------------------+
       |                    |
       v                    v
  User Service        Listing Service
   (Port 6001)          (Port 6000)
```

For listing operations, Public API communicates with both services to validate users and enrich listing responses with user information.

## Technology Stack

- Java 17
- Spring Boot
- Spring Web
- Spring RestClient
- Lombok
- Maven

## Configuration

Configure the service URLs in `src/main/resources/application.properties`:

```properties
spring.application.name=public-api
server.port=8080

user.service.base-url=http://localhost:6001
listing.service.base-url=http://localhost:6000
```

Make sure User Service and Listing Service are running before starting Public API.

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### 1. Get Users

Retrieve a paginated list of users.

**Endpoint**

```http
GET /public-api/users
```

**Query Parameters**

| Parameter | Type | Default | Description |
|---|---|---:|---|
| pageNum | Integer | 1 | Page number |
| pageSize | Integer | 10 | Number of records per page |

**Example**

```http
GET /public-api/users?pageNum=1&pageSize=10
```

### 2. Get User By ID

Retrieve user details by user ID.

**Endpoint**

```http
GET /public-api/users/{id}
```

**Example**

```http
GET /public-api/users/1
```

**Responses**

- `200 OK` – User found.
- `404 Not Found` – User does not exist.

### 3. Create User

Create a new user.

**Endpoint**

```http
POST /public-api/users
```

**Request Body**

```json
{
  "name": "Herdi Zulfiqri"
}
```

**Responses**

- `201 Created` – User successfully created.
- `400 Bad Request` – Invalid request data.

### 4. Get Listings With User Information

Retrieve a paginated list of listings, including the associated user information.

**Endpoint**

```http
GET /public-api/listings
```

**Query Parameters**

| Parameter | Type | Default | Description |
|---|---|---:|---|
| pageNum | Integer | 1 | Page number |
| pageSize | Integer | 10 | Number of records per page |
| userId | Long | Optional | Filter listings by user ID |

**Example**

```http
GET /public-api/listings?pageNum=1&pageSize=10
```

**Example Response**

```json
{
  "result": true,
  "listings": [
    {
      "id": 1,
      "user_id": 1,
      "listing_type": "sale",
      "price": 1000000,
      "created_at": 1797030000000000,
      "updated_at": 1797030000000000,
      "user": {
        "idUser": 1,
        "name": "Herdi Zulfiqri",
        "createDate": "2026-12-12T04:43:07",
        "updateDate": null
      }
    }
  ]
}
```

### 5. Create Listing

Create a new listing after validating that the associated user exists.

**Endpoint**

```http
POST /public-api/listings
```

**Request Body**

```json
{
  "userId": 1,
  "listingType": "sale",
  "price": 1000000
}
```

**Supported Listing Types**

- `sale`
- `rent`

**Responses**

- `201 Created` – Listing successfully created.
- `400 Bad Request` – Invalid request data.
- `404 Not Found` – Associated user does not exist.

## Running the Application

### Prerequisites

- Java 17 or later
- Maven 3.8+
- User Service running on port 6001
- Listing Service running on port 6000

### Build

```bash
mvn clean package
```

### Run

```bash
mvn spring-boot:run
```

Alternatively, run the generated JAR:

```bash
java -jar target/public-api-*.jar
```

The Public API will be available at:

```text
http://localhost:8080
```

## Testing

The API can be tested using Postman or any HTTP client.

Recommended testing sequence:

1. Start User Service.
2. Start Listing Service.
3. Start Public API.
4. Create a user using `POST /public-api/users`.
5. Retrieve users using `GET /public-api/users`.
6. Retrieve user details using `GET /public-api/users/{id}`.
7. Create a listing using `POST /public-api/listings`.
8. Retrieve listings with user information using `GET /public-api/listings`.

## Design Considerations

- Public API acts as an orchestration layer between client applications and backend services.
- Each microservice is responsible for its own data and business operations.
- Public API does not directly access the databases of other services.
- User validation is performed through User Service before creating a listing.
- Listing responses are enriched with user information obtained from User Service.
- REST communication is implemented using Spring RestClient.