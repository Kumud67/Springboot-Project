# Spring Boot CRUD Application

A simple Spring Boot application demonstrating Create, Read, Update, and Delete (CRUD) operations with a REST API.

## Project Structure

```
springboot_project/
├── src/main/java/com/example/
│   ├── CrudApplication.java           # Main application entry point
│   ├── controller/
│   │   └── ProductController.java     # REST API endpoints
│   ├── service/
│   │   └── ProductService.java        # Business logic layer
│   ├── model/
│   │   └── Product.java               # Entity class
│   └── repository/
│       └── ProductRepository.java     # Data access layer
├── src/main/resources/
│   └── application.properties         # Configuration file
├── src/test/java/com/example/
│   └── controller/
│       └── ProductControllerTest.java # Unit/Integration tests
└── pom.xml                            # Maven dependencies
```

## Technologies Used

- **Spring Boot 3.2.0**
- **Java 17**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Lombok** (for reducing boilerplate)
- **Maven**

## Prerequisites

- JDK 17 or higher
- Maven 3.6.0 or higher

## Installation & Setup

1. Navigate to the project directory:
   ```bash
   cd springboot_project
   ```

2. Build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start at `http://localhost:8080`

## API Endpoints

### 1. Create a Product
```http
POST /api/products
Content-Type: application/json

{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 1299.99,
  "quantity": 5
}
```

### 2. Get All Products
```http
GET /api/products
```

### 3. Get Product by ID
```http
GET /api/products/{id}
```

### 4. Update a Product
```http
PUT /api/products/{id}
Content-Type: application/json

{
  "name": "Updated Laptop",
  "price": 1399.99,
  "quantity": 10
}
```

### 5. Delete a Product
```http
DELETE /api/products/{id}
```

## Testing

Run the unit tests:
```bash
mvn test
```

## Example Usage (cURL)

### Create a product:
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Mouse","description":"Wireless Mouse","price":29.99,"quantity":50}'
```

### Get all products:
```bash
curl http://localhost:8080/api/products
```

### Get product by ID:
```bash
curl http://localhost:8080/api/products/1
```

### Update a product:
```bash
curl -X PUT http://localhost:8080/api/products/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Keyboard","price":79.99}'
```

### Delete a product:
```bash
curl -X DELETE http://localhost:8080/api/products/1
```

## Features

- ✅ Complete CRUD operations
- ✅ REST API with proper HTTP status codes
- ✅ Exception handling
- ✅ In-memory H2 database for testing
- ✅ Unit tests with MockMvc
- ✅ CORS enabled
- ✅ Lombok for cleaner code

## Configuration

The application is configured in `src/main/resources/application.properties`:
- Server runs on port `8080`
- Uses H2 in-memory database
- Auto-creates database schema on startup
- Enables H2 console at `/h2-console`

## Notes

- The database is in-memory and resets on every application restart
- To use a persistent database, modify `application.properties` and add appropriate database driver to `pom.xml`
- All fields in the Product entity can be customized based on your requirements

## License

This project is open source and available under the MIT License.
