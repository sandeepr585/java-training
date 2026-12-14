# Product REST API
Spring Boot CRUD API with Spring Data JPA and MySQL.

## Setup
Requires JDK 17+, Maven and a running MySQL server. The database `productdb` and its table are created automatically.
Set `DB_USERNAME` and `DB_PASSWORD` (both default to `root`), then run `mvn spring-boot:run`. Base URL: `http://localhost:8080/api/products`

## Endpoints
| Method | Path | Success | Errors |
|---|---|---|---|
| POST | /api/products | 201 | 400 |
| GET | /api/products | 200 | |
| GET | /api/products/{id} | 200 | 404 |
| PUT | /api/products/{id} | 200 | 400, 404 |
| DELETE | /api/products/{id} | 204 | 404 |

## Sample requests and responses
Create: `POST /api/products`
```json
{"name": "Keyboard", "price": 999.0, "quantity": 10}
```
Response `201 Created`
```json
{"id": 1, "name": "Keyboard", "price": 999.0, "quantity": 10}
```
Invalid input: `POST /api/products`
```json
{"name": "", "price": -5, "quantity": 1}
```
Response `400 Bad Request` (main fields)
```json
{"status": 400, "detail": "Validation failed", "errors": {"name": "Name is required", "price": "Price must be positive"}}
```
Not found: `GET /api/products/999` returns `404 Not Found` (main fields)
```json
{"status": 404, "detail": "Product not found with id 999"}
```
