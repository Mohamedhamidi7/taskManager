# Task Manager API

A RESTful Task Management API built with **Spring Boot**, **Spring Security**, **JWT**, and **PostgreSQL**.

The application allows users to create an account, authenticate securely, and manage their own tasks and categories.

---

## 🚀 Features

* User registration and authentication
* JWT-based authentication
* Password hashing with BCrypt
* Create, read, update and delete tasks
* Create, read, update and delete categories
* Filter tasks by category
* User-specific data access
* Request validation using Jakarta Bean Validation
* PostgreSQL database
* RESTful API architecture

---

## 🛠️ Technologies

* **Java**
* **Spring Boot**
* **Spring Web**
* **Spring Security**
* **JWT**
* **Spring Data JPA**
* **Hibernate**
* **PostgreSQL**
* **Lombok**
* **Jakarta Validation**
* **Maven**

---

# 📌 Base URL

When running the application locally:

```text
http://localhost:8080
```

---

# 🔐 Authentication

The API uses **JWT (JSON Web Token)** for authentication.

Authentication follows this workflow:

```text
Register
   ↓
Login
   ↓
Receive JWT
   ↓
Send JWT with protected requests
```

For authenticated endpoints, include the token in the request header:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

# 👤 Authentication Endpoints

## Register

### `POST /api/auth/register`

Creates a new user account.

### Request Body

```json
{
  "username": "simo",
  "email": "simo@example.com",
  "password": "Password123"
}
```

### Success Response — `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## Login

### `POST /api/auth/login`

Authenticates an existing user and returns a JWT token.

### Request Body

```json
{
  "email": "simo@example.com",
  "password": "Password123"
}
```

### Success Response — `200 OK`

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

Copy the returned token and use it for all protected endpoints.

---

# 📝 Task Endpoints

All task endpoints require authentication.

Add:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

## Get All Tasks

### `GET /api/tasks`

Returns all tasks belonging to the authenticated user.

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
```

### Response — `200 OK`

```json
[
  {
    "title": "Learn Spring Boot",
    "description": "Study Spring Security",
    "categories": [
      "Programming",
      "Backend"
    ]
  }
]
```

---

## Get Tasks by Category

### `GET /api/tasks/category/{category}`

Returns tasks belonging to the authenticated user that match the specified category.

### Example

```http
GET /api/tasks/category/Programming
```

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
```

### Response — `200 OK`

```json
[
  {
    "title": "Learn Spring Boot",
    "description": "Study Spring Security",
    "categories": [
      "Programming",
      "Backend"
    ]
  }
]
```

---

## Create Task

### `POST /api/tasks/new`

Creates a new task for the authenticated user.

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Request Body

```json
{
  "title": "Learn Spring Security",
  "description": "Implement JWT authentication",
  "categories": [
    "Programming",
    "Security"
  ]
}
```

### Success Response — `200 OK`

```text
Task is added successfully
```

### Error Response

```text
Category not found!
```

---

## Update Task

### `PUT /api/tasks/{id}`

Updates an existing task.

### Example

```http
PUT /api/tasks/5
```

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Request Body

```json
{
  "title": "Learn Spring Security",
  "description": "Finish JWT authentication",
  "categories": [
    "Programming",
    "Security"
  ]
}
```

### Success Response — `200 OK`

```text
Task is updated successfully
```

### Error Response

```text
Update refused: check your fields
```

---

## Delete Task

### `DELETE /api/tasks/{id}`

Deletes a task.

### Example

```http
DELETE /api/tasks/5
```

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
```

### Success Response — `200 OK`

```text
Task is deleted successfully
```

### Error Response

```text
Task not found
```

---

# 🏷️ Category Endpoints

All category endpoints require authentication.

Add:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

## Get All Categories

### `GET /api/category`

Returns all categories belonging to the authenticated user.

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
```

### Response — `200 OK`

```json
[
  {
    "id": 1,
    "name": "Programming"
  },
  {
    "id": 2,
    "name": "Study"
  }
]
```

---

## Create Category

### `POST /api/category/new`

Creates a new category for the authenticated user.

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Request Body

```json
{
  "name": "Programming"
}
```

### Success Response — `200 OK`

```text
Category is successfully created
```

### Error Response

```text
Error creating category
```

---

## Update Category

### `PUT /api/category/{id}`

Updates an existing category.

### Example

```http
PUT /api/category/1
```

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

### Request Body

```json
{
  "name": "Backend Development"
}
```

### Success Response — `200 OK`

```text
Category is updated successfully
```

### Error Response

```text
Update refused: check your fields
```

---

## Delete Category

### `DELETE /api/category/{id}`

Deletes an existing category.

### Example

```http
DELETE /api/category/1
```

### Headers

```http
Authorization: Bearer <JWT_TOKEN>
```

### Success Response — `200 OK`

```text
Category is deleted successfully
```

### Error Response

```text
Category not found
```

---

# 📋 Complete API Overview

| Method   | Endpoint                         | Authentication | Description               |
| -------- | -------------------------------- | -------------- | ------------------------- |
| `POST`   | `/api/auth/register`             | ❌              | Register a new user       |
| `POST`   | `/api/auth/login`                | ❌              | Login and receive JWT     |
| `GET`    | `/api/tasks`                     | ✅              | Get all user's tasks      |
| `GET`    | `/api/tasks/category/{category}` | ✅              | Get tasks by category     |
| `POST`   | `/api/tasks/new`                 | ✅              | Create a task             |
| `PUT`    | `/api/tasks/{id}`                | ✅              | Update a task             |
| `DELETE` | `/api/tasks/{id}`                | ✅              | Delete a task             |
| `GET`    | `/api/category`                  | ✅              | Get all user's categories |
| `POST`   | `/api/category/new`              | ✅              | Create a category         |
| `PUT`    | `/api/category/{id}`             | ✅              | Update a category         |
| `DELETE` | `/api/category/{id}`             | ✅              | Delete a category         |

**Total: 11 endpoints**

---

# 🔄 Recommended Workflow

The recommended way to use the API is:

```text
1. Register a user
       ↓
POST /api/auth/register

2. Login
       ↓
POST /api/auth/login

3. Copy the JWT token
       ↓
Authorization: Bearer <JWT_TOKEN>

4. Create categories
       ↓
POST /api/category/new

5. Create tasks using those categories
       ↓
POST /api/tasks/new

6. Manage tasks
       ├── GET    /api/tasks
       ├── GET    /api/tasks/category/{category}
       ├── PUT    /api/tasks/{id}
       └── DELETE /api/tasks/{id}

7. Manage categories
       ├── GET    /api/category
       ├── PUT    /api/category/{id}
       └── DELETE /api/category/{id}
```

---

# 🧪 Testing with Postman

You can test the complete API using **Postman**.

### Step 1 — Register

```text
POST /api/auth/register
```

Create your account.

### Step 2 — Login

```text
POST /api/auth/login
```

Copy the JWT token from the response.

### Step 3 — Configure Authorization

For protected requests:

```text
Authorization
Type: Bearer Token
Token: <JWT_TOKEN>
```

### Step 4 — Create Categories

```text
POST /api/category/new
```

Example:

```json
{
  "name": "Programming"
}
```

### Step 5 — Create Tasks

```text
POST /api/tasks/new
```

Use the categories you created.

### Step 6 — Test CRUD Operations

Test:

```text
GET    /api/tasks
GET    /api/tasks/category/{category}
PUT    /api/tasks/{id}
DELETE /api/tasks/{id}

GET    /api/category
PUT    /api/category/{id}
DELETE /api/category/{id}
```

---

# ⚙️ Running the Project

## 1. Clone the repository

```bash
git clone <your-repository-url>
cd task-manager
```

## 2. Configure PostgreSQL

Create a PostgreSQL database and configure your database connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/taskmanager
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

Configure the JWT settings according to your security configuration.

---

## 3. Run the Application

Using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API will be available at:

```text
http://localhost:8080
```

---

# 🔒 Security

The application uses **Spring Security** and **JWT** to protect user-specific resources.

Passwords are not stored as plain text. They are encrypted using **BCrypt**.

Protected resources use the authenticated user obtained from the Spring Security authentication context.

This ensures that users can manage their own tasks and categories through authenticated requests.

---

## 📁 Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com.root.taskmanager/
    │       │
    │       ├── config/
    │       │   └── SecurityConfig.java
    │       │
    │       ├── controllers/
    │       │   ├── AuthController.java
    │       │   ├── CategoryController.java
    │       │   └── TaskController.java
    │       │
    │       ├── dtos/
    │       │   ├── CategoryResponse.java
    │       │   ├── CreateCategoryRequest.java
    │       │   ├── CreateTaskRequest.java
    │       │   ├── JwtResponse.java
    │       │   ├── LoginRequest.java
    │       │   ├── RegisterRequest.java
    │       │   ├── TaskResponse.java
    │       │   ├── UpdateCategoryRequest.java
    │       │   └── UpdateTaskRequest.java
    │       │
    │       ├── entities/
    │       │   ├── Category.java
    │       │   ├── Task.java
    │       │   └── User.java
    │       │
    │       ├── repositories/
    │       │   ├── CategoryRepository.java
    │       │   ├── TaskRepository.java
    │       │   └── UserRepository.java
    │       │
    │       ├── security/
    │       │   └── JwtAuthenticationFilter.java
    │       │
    │       ├── services/
    │       │   ├── CategoryService.java
    │       │   ├── JwtService.java
    │       │   ├── TaskService.java
    │       │   └── UserService.java
    │       │
    │       └── TaskManagerApplication.java
    │
    └── resources/
        └── application.properties
```

### 🧩 Package Responsibilities

| Package        | Responsibility                                |
| -------------- | --------------------------------------------- |
| `config`       | Application and Spring Security configuration |
| `controllers`  | REST API endpoints and HTTP request handling  |
| `dtos`         | Request and response objects used by the API  |
| `entities`     | JPA entities representing database tables     |
| `repositories` | Database access through Spring Data JPA       |
| `security`     | JWT authentication and request filtering      |
| `services`     | Business logic and application operations     |
| `resources`    | Application configuration and properties      |

### 🔄 Application Architecture

```text
                 Client
                   │
                   ▼
            ┌──────────────┐
            │ Controllers  │
            └──────┬───────┘
                   │
                   ▼
            ┌──────────────┐
            │   Services   │
            └──────┬───────┘
                   │
                   ▼
            ┌──────────────┐
            │ Repositories │
            └──────┬───────┘
                   │
                   ▼
              PostgreSQL


      Authentication Flow

          Client
            │
            │ JWT
            ▼
   JwtAuthenticationFilter
            │
            ▼
      Spring Security
            │
            ▼
       Controllers
```

The project follows a layered architecture where controllers handle HTTP requests, services contain the business logic, repositories communicate with the database, and the security layer handles JWT authentication.


# 📄 License

This project is developed for educational and portfolio purposes.
