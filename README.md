# Book Inventory API

A RESTful Book Inventory Management API built using **Java 21 and Spring Boot**. The application provides endpoints to add books, retrieve individual books, and view the complete inventory. It uses in-memory storage with Java Collections.

## Features

- Add a new book to the inventory.
- Retrieve a book by its ID.
- Retrieve all books.
- Automatically generate unique book IDs.
- Validate incoming book details.
- Prevent duplicate ISBN entries.
- Handle errors with appropriate HTTP status codes.
- Unit tests for the service and controller layers.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Validation
- Maven
- JUnit 5
- Mockito
- MockMvc

## Project Architecture

The application follows a layered architecture:

```text
com.example.bookinventory
│
├── controller
│   └── BookController.java
│
├── service
│   └── BookService.java
│
├── repository
│   └── BookRepository.java
│
├── model
│   └── Book.java
│
└── BookinventoryApplication.java
```

- **Controller:** Handles HTTP requests and responses.
- **Service:** Implements business logic and ISBN uniqueness checks.
- **Repository:** Manages in-memory book storage using a HashMap.
- **Model:** Defines the Book entity and its validation rules.

## Book Data Model

| Field | Description |
|---|---|
| id | Unique book identifier |
| title | Book title |
| author | Book author |
| isbn | Unique ISBN |
| genre | Book genre |
| price | Book price |
| availableCopies | Number of available copies |

## API Endpoints

Base URL: `http://localhost:8080/api/books`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/books` | Add a new book |
| GET | `/api/books/{id}` | Retrieve a book by ID |
| GET | `/api/books` | Retrieve all books |

### 1. Add a Book

**POST** `/api/books`

Request body:

```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "isbn": "9780132350884",
  "genre": "Technology",
  "price": 45.99,
  "availableCopies": 5
}
```

Successful response: `201 Created`

### 2. Retrieve a Book

**GET** `/api/books/1`

Successful response: `200 OK`

### 3. Retrieve All Books

**GET** `/api/books`

Successful response: `200 OK`

## Error Handling

| Scenario | HTTP Status |
|---|---|
| Book created successfully | 201 Created |
| Book retrieved successfully | 200 OK |
| Invalid book details | 400 Bad Request |
| Book not found | 404 Not Found |
| Duplicate ISBN | 409 Conflict |

## Running the Application

**Prerequisites:** Java 21 and Git.

Clone the repository:

```bash
git clone https://github.com/Vanisha07/spring-boot-book-inventory-api.git
```

Navigate to the project:

```bash
cd spring-boot-book-inventory-api
```

Run the application:

```bash
./mvnw spring-boot:run
```

The API will be available at:

```text
http://localhost:8080/api/books
```

## Running Tests

Execute the test suite:

```bash
./mvnw clean test
```

The project includes:

- 5 service-layer tests
- 3 controller-layer tests
- 1 Spring Boot application context test

**Test Results:** 9 tests passed, with 0 failures and 0 errors.

## Storage

The application uses an in-memory `HashMap` for storing book records. Data is not persisted and is cleared when the application restarts.

## Future Enhancements

- Database integration using Spring Data JPA.
- Update and delete book operations.
- Pagination and sorting.
- API documentation using Swagger/OpenAPI.
