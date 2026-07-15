# Dogs Web API

A RESTful API for managing dog breeds and sub-breeds.

The application imports the supplied dog breed dataset from `dogs.json` and provides a public HTTP interface for creating, reading, updating, and deleting dog breed data.

## Features

- Retrieve all dog breeds
- Retrieve a dog breed by ID
- Create a new dog breed
- Update an existing dog breed
- Delete a dog breed
- Manage sub-breeds
- Request validation
- Duplicate breed detection
- Global exception handling
- PostgreSQL data persistence
- Automatic import of dog breed data from `dogs.json`
- OpenAPI and Swagger UI documentation
- Unit and controller tests
- Docker support

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Validation
- Springdoc OpenAPI
- JUnit 5
- Mockito
- MockMvc
- Maven
- Docker

## Project Structure

```text
src
├── main
│   ├── java/com/tejas/dogsapi
│   │   ├── config
│   │   ├── controller
│   │   ├── dto
│   │   ├── entity
│   │   ├── exception
│   │   ├── mapper
│   │   ├── repository
│   │   └── service
│   └── resources
│       ├── application.properties
│       └── dogs.json
└── test
    └── java/com/tejas/dogsapi
        ├── controller
        └── service