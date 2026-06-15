# Library Management System

A simple Spring Boot CRUD application for managing library books using Spring Data JPA and an H2 in-memory database.

## Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Project Details

- Group ID: `com.jpa`
- Artifact ID: `task`
- Base package: `com.jpa.task`
- Main class: `com.jpa.task.JpaTaskApplication`

## Features

- Add a new book
- View all books
- View one book by ID
- Search books by title
- Update book details
- Delete a book
- Seed sample books on startup

## Run The Application

From the project root:

```bash
./mvnw spring-boot:run
```

The application starts at:

```text
http://localhost:8080
```

## Run Tests

```bash
./mvnw test
```

## H2 Database Console

The H2 console is available at:

```text
http://localhost:8080/h2-console
```

Use these connection details:

```text
JDBC URL: jdbc:h2:mem:librarydb
Username: sa
Password:
```

Leave the password empty.

## Book Model

```json
{
  "id": 1,
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "publishedDate": "2008-08-01",
  "available": true
}
```

## API Endpoints

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/books` | Get all books |
| `GET` | `/api/books/{id}` | Get a book by ID |
| `GET` | `/api/books?title=java` | Search books by title |
| `POST` | `/api/books` | Create a new book |
| `PUT` | `/api/books/{id}` | Update a book |
| `DELETE` | `/api/books/{id}` | Delete a book |

## Example Requests

### Create A Book

```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Head First Java",
    "author": "Kathy Sierra",
    "isbn": "9780596009205",
    "publishedDate": "2005-02-09",
    "available": true
  }'
```

### Get All Books

```bash
curl http://localhost:8080/api/books
```

### Get A Book By ID

```bash
curl http://localhost:8080/api/books/1
```

### Search Books By Title

```bash
curl "http://localhost:8080/api/books?title=java"
```

### Update A Book

```bash
curl -X PUT http://localhost:8080/api/books/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Clean Code",
    "author": "Robert C. Martin",
    "isbn": "9780132350884",
    "publishedDate": "2008-08-01",
    "available": false
  }'
```

### Delete A Book

```bash
curl -X DELETE http://localhost:8080/api/books/1
```

## Notes

- The app uses an in-memory H2 database, so data resets when the application stops.
- Sample books are inserted automatically by `BookDataLoader`.
- `title` and `author` are required fields.
