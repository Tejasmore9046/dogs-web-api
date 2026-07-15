# Dogs Web API

A RESTful Dogs Web API built using Spring Boot and PostgreSQL.

The API imports initial dog breed and sub-breed data from `dogs.json` and provides CRUD operations with persistent PostgreSQL storage.

## Technologies Used

- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Maven
- Docker
- Swagger / OpenAPI
- JUnit 5
- Mockito
- Render

## Features

- Import dog breed data from `dogs.json`
- Retrieve all dog breeds
- Retrieve a dog breed by ID
- Create a new dog breed
- Update an existing dog breed
- Delete a dog breed
- Store data persistently in PostgreSQL
- Request validation
- Global exception handling
- Duplicate breed handling
- Swagger API documentation
- Unit and controller tests
- Docker support

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dogs` | Get all dogs |
| GET | `/api/dogs/{id}` | Get dog by ID |
| POST | `/api/dogs` | Create a dog |
| PUT | `/api/dogs/{id}` | Update a dog |
| DELETE | `/api/dogs/{id}` | Delete a dog |

## Live Application

Base URL:

`https://dogs-web-api-0s1k.onrender.com`

## Swagger API Documentation

`https://dogs-web-api-0s1k.onrender.com/swagger-ui.html`

## Example Request

### Create Dog

POST `/api/dogs`

```json
{
  "breed": "german shepherd",
  "subBreeds": [
    "working",
    "show"
  ]
}