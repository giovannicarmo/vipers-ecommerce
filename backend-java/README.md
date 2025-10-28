# Vipers E-Commerce API - Java 25 + Spring Boot

Modern e-commerce backend API built with **Java 25**, **Spring Boot 3.4.x**, and **Clean Architecture** principles.

## 🚀 Features

- **Java 25** with modern features (Records, Sealed Classes, Pattern Matching, Virtual Threads)
- **Spring Boot 3.4.x** with Spring Data JPA
- **Clean Architecture** - clear separation of concerns
- **PostgreSQL** database with Flyway migrations
- **Swagger/OpenAPI** documentation
- **RESTful API** with proper error handling
- **Virtual Threads** for improved concurrency
- **Lombok** for reduced boilerplate

## 📋 Prerequisites

- **JDK 25** (Oracle JDK or OpenJDK)
- **Maven 3.9+**
- **PostgreSQL 14+**
- **Docker** (optional, for containerized deployment)

## 🛠️ Getting Started

### 1. Clone the Repository

```bash
git clone <repository-url>
cd backend-java
```

### 2. Configure Database

Update `src/main/resources/application.yml` with your PostgreSQL credentials:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/vipersdb
    username: your_username
    password: your_password
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

Or with a specific profile:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

The API will be available at: `http://localhost:8080`

## 📚 API Documentation

Once the application is running, access the Swagger UI at:

```
http://localhost:8080/swagger-ui.html
```

OpenAPI JSON specification:

```
http://localhost:8080/v3/api-docs
```

## 🏗️ Project Structure

```
src/main/java/com/vipers/ecommerce/
├── VipersEcommerceApplication.java    # Main application class
├── domain/                             # Enterprise business rules
│   ├── model/                          # Domain models
│   ├── exception/                      # Domain exceptions
│   ├── validation/                     # Validation utilities
│   └── repository/                     # Repository interfaces (ports)
├── application/                        # Application business rules
│   ├── usecase/                        # Use cases/services
│   └── dto/                            # Data transfer objects
├── infrastructure/                     # Frameworks & drivers
│   ├── persistence/                    # Database implementation
│   │   ├── entity/                     # JPA entities
│   │   ├── repository/                 # Spring Data repositories
│   │   ├── adapter/                    # Repository adapters
│   │   └── mapper/                     # Entity <-> Domain mappers
│   └── config/                         # Configuration classes
└── presentation/                       # Interface adapters
    ├── controller/                     # REST controllers
    ├── mapper/                         # DTO <-> Domain mappers
    └── exception/                      # Exception handlers
```

## 🎯 API Endpoints

### Customer Endpoints

- `POST /api/customer` - Create a new customer
- `GET /api/customer/{id}` - Get customer by ID
- `GET /api/customer` - Get all customers
- `POST /api/customer/login` - Login or register customer

### Order Endpoints

- `POST /api/order` - Create a new order
- `GET /api/order/customer/{customerId}` - Get orders by customer ID

## 🐳 Docker Deployment

### Build Docker Image

```bash
docker build -t vipers-ecommerce-java .
```

### Run with Docker Compose

From the project root:

```bash
docker-compose up
```

This will start:
- PostgreSQL database
- Java backend API
- Frontend application

## 🧪 Testing

Run all tests:

```bash
mvn test
```

Run with coverage:

```bash
mvn test jacoco:report
```

## 🔧 Development

### Run in Development Mode

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Database Migrations

Flyway migrations are located in `src/main/resources/db/migration/`

Migrations run automatically on application startup.

### Adding New Features

1. **Domain Model** - Add to `domain/model/`
2. **Use Case** - Add to `application/usecase/`
3. **Repository** - Interface in `domain/repository/`, implementation in `infrastructure/persistence/adapter/`
4. **Controller** - Add to `presentation/controller/`

## 🌟 Modern Java 25 Features Used

### Records
```java
public record CustomerDto(Integer id, String name, String email) {}
```

### Sealed Classes
```java
public sealed class DomainException extends RuntimeException
    permits ValidationException, BusinessException, ResourceNotFoundException {}
```

### Pattern Matching
```java
@ExceptionHandler(Exception.class)
public ResponseEntity<ErrorResponse> handleException(Exception ex) {
    return switch (ex) {
        case ValidationException ve -> handleValidation(ve);
        case BusinessException be -> handleBusiness(be);
        default -> handleGeneric(ex);
    };
}
```

### Virtual Threads
```java
@Bean
public TomcatProtocolHandlerCustomizer<?> virtualThreadsCustomizer() {
    return protocolHandler -> 
        protocolHandler.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
}
```

### Text Blocks
```java
@Query("""
    SELECT c FROM CustomerEntity c
    LEFT JOIN FETCH c.orders
    WHERE c.id = :id
    """)
Optional<CustomerEntity> findByIdWithOrders(@Param("id") Integer id);
```

## 📝 Configuration Profiles

### Development (`dev`)
- Verbose logging
- H2 console enabled
- Development database

### Docker (`docker`)
- Production-ready settings
- Docker database connection
- Minimal logging

### Test (`test`)
- In-memory H2 database
- Test fixtures

## 🔐 Security Considerations

- Input validation using Jakarta Validation
- SQL injection prevention via JPA
- CORS configuration for frontend
- Exception handling without stack traces in production

## 🤝 Contributing

1. Create a feature branch
2. Implement your changes
3. Write tests
4. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🔗 Links

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Java 25 Documentation](https://docs.oracle.com/en/java/)
- [Clean Architecture](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)

---

**Built with ❤️ using Java 25 and Spring Boot**
