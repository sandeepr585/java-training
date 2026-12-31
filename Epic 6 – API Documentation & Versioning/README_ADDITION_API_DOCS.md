## API documentation (OpenAPI / Swagger)

The API is documented with springdoc-openapi.

| What | URL |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui/index.html |
| OpenAPI JSON | http://localhost:8080/v3/api-docs |

Start the app (`mvn spring-boot:run` or run `StudentApiApplication` in your IDE), open Swagger UI, and expand an endpoint to see its summary, parameters, request body, responses and error codes. Request and response schemas are listed under **Schemas**.

### Using the token in Swagger UI
1. Call `POST /api/auth/register`, then `POST /api/auth/login` ("Try it out").
2. Copy the `token` from the login response.
3. Click **Authorize**, paste the token (without the word Bearer) and click **Authorize**.
4. Protected endpoints now send `Authorization: Bearer <token>`. No real credentials or secrets appear in the documentation.

### API versioning
Versioning is URL based. Existing clients keep using v1, and v2 is the newer shape.

| Version | Example URL | Notes |
|---|---|---|
| v1 | `GET /api/v1/students/{id}` | returns `name` |
| v1 | `GET /api/v1/students` | plain array of all students |
| v2 | `GET /api/v2/students/{id}` | breaking change: `name` is now `fullName` |
| v2 | `GET /api/v2/students?page=0&size=10&sortBy=name&direction=asc&name=asha&minAge=18` | paginated, filtered and sorted |

New clients should use v2. v1 stays available so existing clients do not break. Authentication endpoints (`/api/auth/register`, `/api/auth/login`) are not versioned. The external posts endpoints are under `/api/v1/external/posts`.

### Pagination, filtering and sorting (v2)
| Parameter | Meaning | Default |
|---|---|---|
| `page` | page number, starting at 0 | 0 |
| `size` | page size, 1 to 100 | 10 |
| `sortBy` | `id`, `name`, `email` or `age` | id |
| `direction` | `asc` or `desc` | asc |
| `name` | name contains this text, case-insensitive | none |
| `minAge` | minimum age | none |

Response: `{"content":[...],"page":0,"size":10,"totalElements":42,"totalPages":5}`. Invalid values return 400.

### Postman
Import `postman/student-api-docs-versioning.postman_collection.json`, set the `adminPassword` variable and run the collection.
