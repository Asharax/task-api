# task-api

A small Spring Boot REST API with JPA, written in plain Java 11.

**Stack:** Java 11 · Spring Boot 2.7 · Spring Data JPA (Hibernate) · H2 · Bean Validation · Actuator · JUnit 5

---

## Run it (first time: ~2 min while dependencies download)

**IntelliJ (easiest):** File → Open → select `pom.xml` → "Open as Project" → run `TaskApiApplication`.
IntelliJ has Maven built in, nothing to install.

**Terminal** (needs Maven installed — `brew install maven` / `sudo dnf install maven`):

```bash
mvn test              # should print: Tests run: 1, Failures: 0
mvn spring-boot:run   # starts on http://localhost:8080
```

Check it's alive: http://localhost:8080/actuator/health → `{"status":"UP"}`

Needs JDK 11 or newer (`java -version`).

---

## Your build checklist (write every line yourself — no copy-paste)

Put all classes in `src/main/java/com/furkan/taskapi/`. Set a timer per step.

- [ ] **1. Entity — `Task.java`** (15 min)
  Fields: `Long id`, `String title`, `boolean done`, `Long version`.
  Use `@Entity`, `@Id @GeneratedValue`, `@Version`, `@NotBlank` on title.
  Imports are **`javax.persistence.*`** and **`javax.validation.*`** (not jakarta — this is Boot 2).
  JPA needs a no-arg constructor. Write getters/setters by hand (no records in Java 11).

- [ ] **2. Repository — `TaskRepository.java`** (5 min)
  `interface TaskRepository extends JpaRepository<Task, Long>`
  Add one derived query: `List<Task> findByDone(boolean done);`

- [ ] **3. Service — `TaskService.java`** (15 min)
  `@Service`, constructor injection, `@Transactional` on writes, `@Transactional(readOnly = true)` on reads.
  Methods: `findAll()`, `findById(id)`, `create(task)`, `markDone(id)`, `delete(id)`.
  In `markDone`, change the entity **without calling save()** — dirty checking does it.

- [ ] **4. Controller — `TaskController.java`** (20 min)
  `@RestController @RequestMapping("/tasks")`

  | Method | Path | Returns |
  |---|---|---|
  | GET | `/tasks` (optional `?done=true`) | 200 + list |
  | GET | `/tasks/{id}` | 200, or 404 |
  | POST | `/tasks` with `@Valid @RequestBody` | 201 Created |
  | PATCH | `/tasks/{id}/done` | 200 |
  | DELETE | `/tasks/{id}` | 204 No Content |

- [ ] **5. Error handling — `GlobalExceptionHandler.java`** (10 min)
  `@RestControllerAdvice` + `@ExceptionHandler`:
  not found → 404, `MethodArgumentNotValidException` → 400, `ObjectOptimisticLockingFailureException` → 409.

- [ ] **6. Tests** (20 min) in `src/test/java/com/furkan/taskapi/`
  - `TaskControllerTest` with `@WebMvcTest(TaskController.class)` + `@MockBean TaskService` + `MockMvc`
  - `TaskRepositoryTest` with `@DataJpaTest` testing `findByDone`

- [ ] **7. Push to GitHub** (5 min)

---

## Try it

```bash
curl -X POST localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":"Prepare for interview"}'
curl localhost:8080/tasks
curl -X PATCH localhost:8080/tasks/1/done
curl "localhost:8080/tasks?done=true"
curl -X DELETE localhost:8080/tasks/1 -i
curl -X POST localhost:8080/tasks -H "Content-Type: application/json" -d '{"title":""}' -i   # expect 400
```

Watch the console: `show-sql` is on, so you see every SQL statement Hibernate runs.
Database browser: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:tasks`, user `sa`, no password).

---

## Your Groovy-habit checklist before running

- `;` at the end of every statement
- `return` in every method that returns something
- `.equals()` for objects, never `==`
- `Map` / `List` as types, `new HashMap<>()` / `new ArrayList<>()` only after `new`
- No `it`, no `{ }` closures, no `?.`, no `?:`
- Streams start with `.stream()`; collect with `Collectors.toList()` (no `.toList()` in Java 11)
