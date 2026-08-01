# 📚 Library REST API

A simple Spring Boot REST API for managing books.

This project demonstrates REST API development using Spring Boot fundamentals without a database (ArrayList is used as in-memory storage).

---

## 🚀 Features

- Create a Book
- Get All Books
- Get Book by ID
- Update Book
- Delete Book
- DTO Layer
- Manual Mapper
- Input Validation
- Global Exception Handling
- Custom Exceptions
- Proper HTTP Status Codes

---

## 🛠️ Technologies Used

- Java 21
- Spring Boot
- Spring Web
- Spring Validation
- Maven
- Postman

---

## 📂 Project Structure

```
library-rest-api
│
├── controller
│      BookController.java
│
├── dto
│      BookRequestDTO.java
│      BookResponseDTO.java
│
├── exception
│      DuplicateResourceException.java
│      ErrorResponse.java
│      GlobalExceptionHandler.java
│      ResourceNotFoundException.java
│
├── mapper
│      BookMapper.java
│
├── model
│      Book.java
│
├── service
│      BookService.java
│      BookServiceImpl.java
│
└── LibraryRestApiApplication.java
```

---

# API Endpoints

## Create Book

POST `/books`

### Request

```json
{
  "title": "Spring Boot",
  "author": "Craig Walls",
  "price": 650,
  "isbn": "SB101"
}
```

### Response

```json
{
  "id": 1,
  "title": "Spring Boot",
  "author": "Craig Walls",
  "price": 650,
  "isbn": "SB101"
}
```

Status Code

```
201 Created
```

---

## Get All Books

GET `/books`

Response

```json
[
  {
    "id": 1,
    "title": "Spring Boot",
    "author": "Craig Walls",
    "price": 650,
    "isbn": "SB101"
  }
]
```

Status Code

```
200 OK
```

---

## Get Book By ID

GET `/books/{id}`

Example

```
GET /books/1
```

Response

```json
{
  "id": 1,
  "title": "Spring Boot",
  "author": "Craig Walls",
  "price": 650,
  "isbn": "SB101"
}
```

Status

```
200 OK
```

---

## Update Book

PUT `/books/{id}`

Request

```json
{
  "title": "Spring Boot Updated",
  "author": "Craig Walls",
  "price": 700,
  "isbn": "SB101"
}
```

Response

```json
{
  "id": 1,
  "title": "Spring Boot Updated",
  "author": "Craig Walls",
  "price": 700,
  "isbn": "SB101"
}
```

Status

```
200 OK
```

---

## Delete Book

DELETE `/books/{id}`

Status

```
204 No Content
```

---

# Validation Example

Request

```json
{
  "title": "",
  "author": "",
  "price": -100,
  "isbn": ""
}
```

Response

```json
{
  "title": "Title is required",
  "author": "Author is required",
  "price": "Price must be greater than zero",
  "isbn": "ISBN is required"
}
```

Status

```
400 Bad Request
```

---

# Exception Example

Response

```json
{
  "message": "Book not found with id 10"
}
```

Status

```
404 Not Found
```

---

# Design Decisions

### Why DTO?

DTOs prevent exposing the internal entity directly to clients. They separate the API contract from the model.

### Why Mapper?

The mapper converts between DTOs and the Book model, keeping the controller and service clean.

### Why Service Layer?

Business logic is separated from the controller, improving maintainability and following layered architecture.

### Why Global Exception Handler?

It provides consistent error responses for validation errors, missing resources, and duplicate resources.

### Why Validation?

Validation ensures invalid data is rejected before processing, improving API reliability.

---

# HTTP Status Codes Used

| Status Code | Description |
|------------|-------------|
| 201 | Book Created |
| 200 | Success |
| 204 | Deleted Successfully |
| 400 | Validation Error |
| 404 | Book Not Found |
| 409 | Duplicate ISBN |

---

# Testing

The API was tested using **Postman**.

The exported Postman collection is included in this repository.

---

# Future Improvements

- Use Spring Data JPA
- Connect to MySQL
- Add Swagger/OpenAPI documentation
- Add Pagination
- Add Sorting
- Add Search APIs

---

## Author

**Mahima Allu**