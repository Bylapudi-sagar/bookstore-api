# 📚 Bookstore API

A Spring Boot RESTful API for managing books, authors, carts, and orders with authentication & authorization using JWT.  
Built as a backend for an online bookstore system.

---

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Security (JWT)**
- **Spring Data JPA (Hibernate)**
- **MySQL 8**
- **Maven**
- **JUnit 5 & Mockito** (for testing)

---

## ✨ Features

✅ User Authentication & Authorization (JWT-based)  
✅ Role-based access (USER, ADMIN)  
✅ Book CRUD operations (Admin only)  
✅ Book search & filtering (User/Admin)  
✅ Shopping Cart (User only)  
✅ Checkout & Order Management  
✅ Global Exception Handling  
✅ Pagination & Sorting support  
✅ Unit + Integration Tests  

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository
git clone https://github.com/Bylapudi-sagar/bookstore-api.git
cd bookstore-api

###  2️⃣ Configure Database
   Create a database in MySQL:   CREATE DATABASE bookstoredb;
   
Update src/main/resources/application.properties:
spring.datasource.url=jdbc:mysql://localhost:3306/bookstoredb?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

###  3️⃣ Build & Run
mvn clean install
mvn spring-boot:run

### App will run at:
👉 http://localhost:8080

### 🔑 Authentication Flow
 1. Register User/Admin
  POST /api/auth/register
  {
  "username": "john",
  "email": "john@example.com",
  "password": "12345",
  "role": "USER"
  }

2. Login & Get JWT Token
   POST /api/auth/login
 {
  "username": "john",
  "password": "12345"
 }

  Response:
 { "token": "eyJhbGciOiJIUzI1NiIsInR5cCI..." }

3. Use JWT in Postman Authorization Tab:
  Type: Bearer Token, Paste token into Token field

###  📌 API Endpoints 

 👤 Auth
   1.POST /api/auth/register → Register user/admin
   2.POST /api/auth/login → Login & get token

 📚 Books
  1.GET /api/books/{id} → Get book by ID (USER/ADMIN)
  2.GET /api/books → Get all books with filters (USER/ADMIN)
  3.POST /api/books → Add book (ADMIN)
  4.PUT /api/books/{id} → Update book (ADMIN)
  5.DELETE /api/books/{id} → Delete book (ADMIN)
  6.GET /api/books/search?query=spring → Search books (USER/ADMIN)

 🛒 Cart & Orders
  1.POST /api/cart/{userId}/add/{bookId}?qty=2 → Add to cart (USER)
  2.GET /api/cart/{userId} → View cart (USER)
  3.POST /api/cart/{userId}/checkout → Checkout (USER)
  4.GET /api/orders/{userId} → View user orders (USER)
  5.GET /api/orders → View all orders (ADMIN)

 🧪 Running Tests
      Run all tests: mvn test

### Example test classes:
   1.AuthControllerTest
   2.BookControllerTest
   3.CartOrderControllerTest
   4.UserRepositoryTest
   5.BookServiceTest
