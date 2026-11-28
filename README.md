# task-api

A small REST API for managing tasks, built with Java 11 and Spring Boot 2.7.

**Live demo:** https://task-api-asharax-dev.apps.rm3.7wse.p1.openshiftapps.com/ (opens the interactive Swagger UI; deployed on OpenShift)

## Features
- CRUD endpoints under `/api/tasks`
- //carry bellow up right under live demo later.
- **Stack:** Spring Web · Spring Data JPA (Hibernate) · H2 · Bean Validation · Actuator · springdoc-openapi (Swagger UI) · Docker · OpenShift

- Request validation with field-level error messages
- Global error handling (400 / 404 / 409)
- Optimistic locking with `@Version`
- OpenAPI docs at `/v3/api-docs`, Swagger UI at `/swagger-ui.html` (`/` redirects there)

- Sample tasks seeded on startup (H2 is in-memory, so data resets on restart)
- Multi-stage Dockerfile, runs as non-root

## Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/api/tasks` | List all tasks |
| GET | `/api/tasks/{id}` | Get one task (404 if missing) |
| POST | `/api/tasks` | Create a task: `{"title": "..."}` (400 on blank title) |
| PATCH | `/api/tasks/{id}/done` | Mark a task done |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/actuator/health` | Health check |

## Try it

    BASE=https://task-api-asharax-dev.apps.rm3.7wse.p1.openshiftapps.com
    curl $BASE/api/tasks
    curl -X POST $BASE/api/tasks -H 'Content-Type: application/json' -d '{"title":"Write tests"}'
    curl -X PATCH $BASE/api/tasks/1/done

## Run locally
    mvn spring-boot:run
    # or
    docker build -t task-api . && docker run -p 8080:8080 task-api

Then open http://localhost:8080/. Set `app.sample-data.enabled=false` to start with an empty list.
