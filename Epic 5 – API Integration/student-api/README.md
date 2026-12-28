# Student CRUD REST API
Spring Boot, Spring Data JPA and MySQL.

## Setup
Requires Java 17+, Maven and a running MySQL server.

Database settings are in `src/main/resources/application.properties`. The database `studentdb` and its table are created automatically. Set `DB_USERNAME` and `DB_PASSWORD` (both default to `root`).

Run with `mvn spring-boot:run`. Base URL: `http://localhost:8080/api/students`

## Endpoints
| Method | URL | Success | Errors |
|---|---|---|---|
| POST | /api/students | 201 | 400, 409 |
| GET | /api/students | 200 | |
| GET | /api/students/{id} | 200 | 400, 404 |
| PUT | /api/students/{id} | 200 | 400, 404, 409 |
| DELETE | /api/students/{id} | 204 | 400, 404 |

## Sample requests and responses
Create: `POST /api/students`
```json
{"name": "Asha", "email": "asha@example.com", "age": 21}
```
201 Created
```json
{"id": 1, "name": "Asha", "email": "asha@example.com", "age": 21}
```
List: `GET /api/students` returns 200
```json
[{"id": 1, "name": "Asha", "email": "asha@example.com", "age": 21}]
```
Retrieve: `GET /api/students/1` returns 200
```json
{"id": 1, "name": "Asha", "email": "asha@example.com", "age": 21}
```
Update: `PUT /api/students/1`
```json
{"name": "Asha K", "email": "asha@example.com", "age": 22}
```
200 OK
```json
{"id": 1, "name": "Asha K", "email": "asha@example.com", "age": 22}
```
Delete: `DELETE /api/students/1` returns 204 with no body.

Invalid input: `POST /api/students`
```json
{"name": "", "email": "wrong", "age": 10}
```
400 Bad Request
```json
{"name": "Name is required", "email": "Email is invalid", "age": "Age must be at least 16"}
```
Not found: `GET /api/students/9999` returns 404
```json
{"error": "Student not found with id 9999"}
```

## Testing
Import `postman/student-api.postman_collection.json` into Postman and run the collection in order.
