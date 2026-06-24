# Online Bookstore — Spring Boot REST API

A fully-featured backend for an online bookstore, built with Java 17 and Spring Boot 3.

## Tech Stack

- **Java 17** + **Spring Boot 3.2**
- **Spring Security** + **JWT** authentication
- **Spring Data JPA** + **H2** (dev) / **MySQL** (prod)
- **Lombok** for boilerplate reduction
- **JUnit 5** + **Mockito** for testing

---

## Project Structure

```
src/main/java/com/bookstore/
├── BookstoreApplication.java        # Entry point
├── model/
│   ├── Book.java                    # Book entity
│   ├── User.java                    # User entity (CUSTOMER / ADMIN)
│   ├── Order.java                   # Order entity
│   └── OrderItem.java               # Order line items
├── repository/
│   ├── BookRepository.java
│   ├── UserRepository.java
│   └── OrderRepository.java
├── service/
│   ├── BookService.java
│   ├── OrderService.java
│   ├── AuthService.java
│   ├── JwtService.java
│   └── CustomUserDetailsService.java
├── controller/
│   ├── BookController.java
│   ├── OrderController.java
│   ├── AuthController.java
│   └── SecurityConfig.java
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── InsufficientStockException.java
│   └── GlobalExceptionHandler.java
└── util/
    ├── BookDTO.java
    ├── OrderDTO.java
    ├── AuthDTO.java
    └── DataInitializer.java         # Seeds sample data on startup
```

---

## Running the Application

```bash
# Clone / unzip the project, then:
cd bookstore
mvn spring-boot:run
```

The server starts at **http://localhost:8080**

**H2 Console** (dev): http://localhost:8080/h2-console  
- JDBC URL: `jdbc:h2:mem:bookstoredb`  
- Username: `sa` | Password: *(empty)*

---

## Default Accounts (seeded on startup)

| Role     | Email                    | Password     |
|----------|--------------------------|--------------|
| ADMIN    | admin@bookstore.com      | admin123     |
| CUSTOMER | customer@example.com     | customer123  |

---

## API Endpoints

### Auth — `/api/auth`
| Method | Path        | Description        |
|--------|-------------|-------------------|
| POST   | /register   | Register new user  |
| POST   | /login      | Login → get JWT    |

### Books — `/api/books`
| Method | Path                     | Auth        | Description              |
|--------|--------------------------|-------------|--------------------------|
| GET    | /                        | Public      | List all books (paged)   |
| GET    | /{id}                    | Public      | Get book by ID           |
| GET    | /isbn/{isbn}             | Public      | Get book by ISBN         |
| GET    | /search?keyword=         | Public      | Search books             |
| GET    | /genre/{genre}           | Public      | Filter by genre          |
| GET    | /author?name=            | Public      | Filter by author         |
| GET    | /price-range?min=&max=   | Public      | Filter by price range    |
| POST   | /                        | ADMIN only  | Create new book          |
| PUT    | /{id}                    | ADMIN only  | Update book              |
| PATCH  | /{id}/stock?quantity=    | ADMIN only  | Update stock quantity    |
| DELETE | /{id}                    | ADMIN only  | Delete book              |

### Orders — `/api/orders`
| Method | Path              | Auth              | Description              |
|--------|-------------------|-------------------|--------------------------|
| POST   | /                 | Authenticated     | Place an order           |
| GET    | /                 | Authenticated     | My orders (paged)        |
| GET    | /{orderId}        | Authenticated     | Get order details        |
| PATCH  | /{orderId}/cancel | Authenticated     | Cancel an order          |
| PATCH  | /{orderId}/status | ADMIN only        | Update order status      |

---

## Example Requests

```bash
# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Jane","lastName":"Smith","email":"jane@example.com","password":"pass123"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"customer@example.com","password":"customer123"}'

# Get all books
curl http://localhost:8080/api/books

# Search books
curl "http://localhost:8080/api/books/search?keyword=java"

# Place order (requires Bearer token)
curl -X POST http://localhost:8080/api/orders \
  -H "Authorization: Bearer <YOUR_JWT>" \
  -H "Content-Type: application/json" \
  -d '{"items":[{"bookId":1,"quantity":2}],"shippingAddress":"123 Main St, City"}'
```

---

## Production (MySQL)

Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=your_user
spring.datasource.password=your_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```
