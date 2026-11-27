# task-api

A small REST API for managing tasks, built with Java 11 and Spring Boot 2.7.

**Stack:** Spring Web · Spring Data JPA (Hibernate) · H2 · Bean Validation · Actuator · Docker

## Features
- CRUD endpoints under `/api/tasks`
- Request validation with field-level error messages
- Global error handling (400 / 404 / 409)
- Optimistic locking with `@Version`
- Multi-stage Dockerfile, runs as non-root

## Run
    mvn spring-boot:run
    # or
    docker build -t task-api . && docker run -p 8080:8080 task-api
