# 🚀 Backend Rewrite Implementation Plan: Kotlin + Spring Boot + Clean Architecture

## 📋 Overview

This document outlines the comprehensive plan to rewrite the Vipers E-Commerce backend from **ASP.NET Core (.NET 9)** to **Kotlin with Spring Boot**, applying **Clean Architecture** principles while preserving all existing business logic.

---

## 🎯 Objectives

- ✅ Rewrite backend in **Kotlin 2.1.0** (latest stable)
- ✅ Use **Spring Boot 3.4.x** (latest stable)
- ✅ Apply **Clean Architecture** principles (separation of concerns)
- ✅ Separate **Entity** (persistence) from **Domain** (business logic) models
- ✅ Use **Gradle** for dependency management
- ✅ Implement **Swagger/SpringDoc** for API documentation
- ✅ Rewrite unit tests using **JUnit 5** and **MockK**
- ✅ Update **Dockerfile** and **docker-compose.yml**
- ✅ Create feature branch: `feat/rewriting-in-kotlin`
- ✅ **DO NOT** modify frontend or business logic

---

## 🏗️ Clean Architecture Layers

The new Kotlin backend will follow this structure:

```
backend/
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/vipers/ecommerce/
│   │   │       ├── VipersEcommerceApplication.kt
│   │   │       ├── domain/                    # Enterprise Business Rules
│   │   │       │   ├── model/                 # Domain Models (pure business logic)
│   │   │       │   │   ├── Customer.kt
│   │   │       │   │   ├── Order.kt
│   │   │       │   │   └── Product.kt
│   │   │       │   ├── exception/             # Domain Exceptions
│   │   │       │   │   ├── BusinessException.kt
│   │   │       │   │   └── ValidationException.kt
│   │   │       │   └── repository/            # Repository Interfaces (ports)
│   │   │       │       ├── CustomerRepository.kt
│   │   │       │       ├── OrderRepository.kt
│   │   │       │       └── ProductRepository.kt
│   │   │       ├── application/               # Application Business Rules
│   │   │       │   ├── usecase/               # Use Cases / Services
│   │   │       │   │   ├── customer/
│   │   │       │   │   │   ├── CreateCustomerUseCase.kt
│   │   │       │   │   │   ├── GetCustomerUseCase.kt
│   │   │       │   │   │   └── GetAllCustomersUseCase.kt
│   │   │       │   │   ├── order/
│   │   │       │   │   │   ├── ConcludeOrderUseCase.kt
│   │   │       │   │   │   └── GetOrdersByCustomerUseCase.kt
│   │   │       │   │   └── product/
│   │   │       │   │       ├── CreateProductUseCase.kt
│   │   │       │   │       ├── GetProductUseCase.kt
│   │   │       │   │       └── GetAllProductsUseCase.kt
│   │   │       │   └── dto/                   # Application DTOs
│   │   │       │       ├── CustomerDto.kt
│   │   │       │       ├── OrderDto.kt
│   │   │       │       ├── ProductDto.kt
│   │   │       │       └── OrderProductDto.kt
│   │   │       ├── infrastructure/            # Frameworks & Drivers
│   │   │       │   ├── persistence/           # Database Implementation
│   │   │       │   │   ├── entity/            # JPA Entities (persistence models)
│   │   │       │   │   │   ├── CustomerEntity.kt
│   │   │       │   │   │   ├── OrderEntity.kt
│   │   │       │   │   │   └── ProductEntity.kt
│   │   │       │   │   ├── repository/        # Spring Data JPA Repositories
│   │   │       │   │   │   ├── JpaCustomerRepository.kt
│   │   │       │   │   │   ├── JpaOrderRepository.kt
│   │   │       │   │   │   └── JpaProductRepository.kt
│   │   │       │   │   ├── adapter/           # Repository Adapters
│   │   │       │   │   │   ├── CustomerRepositoryAdapter.kt
│   │   │       │   │   │   ├── OrderRepositoryAdapter.kt
│   │   │       │   │   │   └── ProductRepositoryAdapter.kt
│   │   │       │   │   └── mapper/            # Entity <-> Domain Mappers
│   │   │       │   │       ├── CustomerMapper.kt
│   │   │       │   │       ├── OrderMapper.kt
│   │   │       │   │       └── ProductMapper.kt
│   │   │       │   └── config/                # Configuration
│   │   │       │       ├── DatabaseConfig.kt
│   │   │       │       ├── CorsConfig.kt
│   │   │       │       └── SwaggerConfig.kt
│   │   │       └── presentation/              # Interface Adapters
│   │   │           ├── controller/            # REST Controllers
│   │   │           │   ├── CustomerController.kt
│   │   │           │   ├── OrderController.kt
│   │   │           │   └── ProductController.kt
│   │   │           ├── mapper/                # DTO <-> Domain Mappers
│   │   │           │   ├── CustomerDtoMapper.kt
│   │   │           │   ├── OrderDtoMapper.kt
│   │   │           │   └── ProductDtoMapper.kt
│   │   │           └── exception/             # Exception Handlers
│   │   │               └── GlobalExceptionHandler.kt
│   │   └── resources/
│   │       ├── application.yml
│   │       ├── application-dev.yml
│   │       └── application-docker.yml
│   └── test/
│       └── kotlin/
│           └── com/vipers/ecommerce/
│               ├── domain/
│               │   ├── CustomerTest.kt
│               │   └── OrderTest.kt
│               ├── application/
│               │   ├── usecase/
│               │   │   ├── customer/
│               │   │   │   └── CreateCustomerUseCaseTest.kt
│               │   │   └── order/
│               │   │       └── ConcludeOrderUseCaseTest.kt
│               ├── infrastructure/
│               │   └── persistence/
│               │       ├── CustomerRepositoryAdapterTest.kt
│               │       └── OrderRepositoryAdapterTest.kt
│               └── presentation/
│                   └── controller/
│                       ├── CustomerControllerTest.kt
│                       └── OrderControllerTest.kt
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── Dockerfile
└── README.md
```

---

## 📦 Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Language** | Kotlin | 2.1.0 |
| **Framework** | Spring Boot | 3.4.x |
| **Build Tool** | Gradle | 8.11.1 (Kotlin DSL) |
| **JDK** | Amazon Corretto | 25 |
| **Database** | PostgreSQL | Latest (unchanged) |
| **ORM** | Spring Data JPA / Hibernate | 6.x |
| **Testing** | JUnit 5 + MockK | 5.11.x / 1.13.x |
| **API Docs** | SpringDoc OpenAPI | 2.7.x |
| **Validation** | Jakarta Validation | 3.1.x |
| **Logging** | SLF4J + Logback | Built-in |

---

## 🔄 Migration Strategy

### Phase 1: Project Setup & Configuration
**Branch:** `feat/rewriting-in-kotlin`

#### 1.1 Create New Kotlin Project Structure
- [ ] Create `backend` directory at root level
- [ ] Initialize Gradle project with Kotlin DSL
- [ ] Set up `build.gradle.kts` with all dependencies
- [ ] Configure `settings.gradle.kts`
- [ ] Create package structure following Clean Architecture

#### 1.2 Configure Spring Boot Application
- [ ] Create `VipersEcommerceApplication.kt` main class
- [ ] Configure `application.yml` with PostgreSQL connection
- [ ] Set up profiles: `dev`, `docker`, `test`
- [ ] Configure CORS for `http://localhost:3000`
- [ ] Set up Swagger/SpringDoc configuration

---

### Phase 2: Domain Layer (Core Business Logic)

#### 2.1 Domain Models
Translate existing C# domain models to Kotlin, preserving all business logic:

**Customer Domain Model:**
```kotlin
// domain/model/Customer.kt
data class Customer(
    val id: Int? = null,
    val name: String,
    val email: String,
    val orders: List<Order> = emptyList()
) {
    init {
        validate()
    }
    
    private fun validate() {
        require(name.isNotBlank() && name.length >= 3 && name.isValidName()) {
            "Invalid name"
        }
        require(email.isNotBlank() && email.isValidEmail()) {
            "Invalid email"
        }
    }
}
```

**Tasks:**
- [x] Create `Customer.kt` with validation logic (non-nullable ID)
- [x] Create `Order.kt` with total calculation logic
- [x] Create `Product.kt`
- [x] Create extension functions for validation (`StringExtensions.kt`)

**Note:** No separate `OrderProduct` domain model needed - the many-to-many relationship will be handled at the entity level using JPA annotations (`@ManyToMany`).

#### 2.2 Domain Exceptions
- [x] Create `BusinessException.kt`
- [x] Create `ValidationException.kt`

#### 2.3 Repository Interfaces (Ports)
- [x] Define `CustomerRepository` interface
- [x] Define `OrderRepository` interface
- [x] Define `ProductRepository` interface

---

### Phase 3: Application Layer (Use Cases)

#### 3.1 DTOs
- [x] Create `CustomerDto.kt`
- [x] Create `OrderDto.kt`
- [x] Create `ProductDto.kt`
- [x] Create `OrderProductDto.kt`

#### 3.2 Use Cases
Translate existing C# services to Kotlin use cases:

**Customer Use Cases:**
- [x] `CreateCustomerUseCase` (from `CustomerService.CreateAsync`)
- [x] `GetCustomerUseCase` (from `CustomerService.GetByIdAsync`)
- [x] `GetAllCustomersUseCase` (from `CustomerService.GetAllAsync`)

**Order Use Cases:**
- [x] `ConcludeOrderUseCase` (from `OrderService.ConcludeAsync`)
- [x] `GetOrdersByCustomerUseCase` (from `OrderService.GetByCustomerIdAsync`)

**Product Use Cases:**
- [x] `CreateProductUseCase` (from `ProductService.CreateAsync`)
- [x] `GetProductUseCase` (from `ProductService.GetByIdAsync`)
- [x] `GetAllProductsUseCase` (from `ProductService.GetAllAsync`)
- [x] `GetAllAndCreateNewProductsUseCase` (from `ProductService.GetAllAndCreateNewOnes`)

---

### Phase 4: Infrastructure Layer (Persistence)

#### 4.1 JPA Entities
Create separate entity classes for persistence (NOT domain models):

```kotlin
// infrastructure/persistence/entity/CustomerEntity.kt
@Entity
@Table(name = "customers")
data class CustomerEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, unique = true)
    val id: Int,
    
    @Column(nullable = false)
    val name: String,
    
    @Column(nullable = false, unique = true)
    val email: String,
    
    @OneToMany(mappedBy = "customer", cascade = [CascadeType.ALL])
    val orders: List<OrderEntity> = emptyList()
)
```

**Tasks:**
- [x] Create `CustomerEntity.kt`
- [x] Create `OrderEntity.kt` with `order_products` join mapping (uses `OrderProductEntity` to store quantity)
- [x] Create `ProductEntity.kt`

**Note:** Spring Data JPA requires a dedicated join entity to persist quantities on the order-product relationship; `OrderProductEntity` fulfills this persistence concern without introducing a domain model.

#### 4.2 Spring Data JPA Repositories
- [x] Create `JpaCustomerRepository` interface
- [x] Create `JpaOrderRepository` interface
- [x] Create `JpaProductRepository` interface

#### 4.3 Repository Adapters
Implement domain repository interfaces using JPA repositories:

- [x] Create `CustomerRepositoryAdapter`
- [x] Create `OrderRepositoryAdapter`
- [x] Create `ProductRepositoryAdapter`

#### 4.4 Mappers
Create bidirectional mappers between entities and domain models:

- [x] Create `CustomerMapper` (Entity ↔ Domain)
- [x] Create `OrderMapper` (Entity ↔ Domain)
- [x] Create `ProductMapper` (Entity ↔ Domain)

#### 4.5 Configuration
- [x] Create `DatabaseConfig.kt` for JPA configuration
- [ ] Create `CorsConfig.kt` for CORS settings
- [ ] Create `SwaggerConfig.kt` for API documentation

---

### Phase 5: Presentation Layer (Controllers)

#### 5.1 REST Controllers
Translate existing C# controllers to Kotlin:

**Example:**
```kotlin
@RestController
@RequestMapping("/api/customer")
@Tag(name = "Customer", description = "Customer management endpoints")
class CustomerController(
    private val createCustomerUseCase: CreateCustomerUseCase,
    private val getCustomerUseCase: GetCustomerUseCase,
    private val getAllCustomersUseCase: GetAllCustomersUseCase,
    private val mapper: CustomerDtoMapper
) {
    @PostMapping
    @Operation(summary = "Create a new customer")
    suspend fun create(@RequestBody @Valid dto: CustomerDto): ResponseEntity<CustomerDto> {
        val customer = createCustomerUseCase.execute(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(customer))
    }
    
    // ... other endpoints
}
```

**Tasks:**
- [x] Create `CustomerController` with all endpoints
- [x] Create `OrderController` with all endpoints
- [x] Create `ProductController` (if needed)
- [x] Add Swagger annotations to all endpoints

#### 5.2 DTO Mappers
- [x] Create `CustomerDtoMapper` (DTO ↔ Domain)
- [x] Create `OrderDtoMapper` (DTO ↔ Domain)
- [x] Create `ProductDtoMapper` (DTO ↔ Domain)

#### 5.3 Exception Handling
- [x] Create `GlobalExceptionHandler` with `@RestControllerAdvice`
- [x] Map `ValidationException` → 422 Unprocessable Entity
- [x] Map `BusinessException` → 401 Unauthorized (as per original)
- [x] Map generic exceptions → 500 Internal Server Error

---

### Phase 6: Testing (JUnit 5 + MockK)

#### 6.1 Domain Tests
- [ ] `CustomerTest.kt` - Test validation logic
- [ ] `OrderTest.kt` - Test total calculation and validation

#### 6.2 Use Case Tests
- [ ] `CreateCustomerUseCaseTest.kt`
- [ ] `ConcludeOrderUseCaseTest.kt`
- [ ] Test all business logic scenarios

#### 6.3 Repository Tests
- [ ] `CustomerRepositoryAdapterTest.kt` (with H2 in-memory DB)
- [ ] `OrderRepositoryAdapterTest.kt`
- [ ] `ProductRepositoryAdapterTest.kt`

#### 6.4 Controller Tests
- [ ] `CustomerControllerTest.kt` (with MockMvc)
- [ ] `OrderControllerTest.kt`
- [ ] Test all HTTP endpoints and status codes

#### 6.5 Integration Tests
- [ ] Create `@SpringBootTest` integration tests
- [ ] Test full request/response cycle
- [ ] Use Testcontainers for PostgreSQL if needed

---

### Phase 7: Docker & Deployment

#### 7.1 Update Dockerfile
Create new `backend/Dockerfile`:

```dockerfile
# Build stage
FROM gradle:8.11.1-jdk25 AS build
WORKDIR /app
COPY build.gradle.kts settings.gradle.kts ./
COPY src ./src
RUN gradle build --no-daemon -x test

# Runtime stage
FROM amazoncorretto:25-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Tasks:**
- [x] Create optimized multi-stage Dockerfile
- [x] Use Amazon Corretto JDK 25 for Kotlin 2.1.0
- [x] Optimize layer caching

#### 7.2 Update docker-compose.yml
Update root `docker-compose.yml`:

```yaml
services:
  db:
    image: postgres:latest
    container_name: vipers_postgres
    environment:
      POSTGRES_USER: vipers
      POSTGRES_PASSWORD: vipers123
      POSTGRES_DB: vipersdb
    ports:
      - "5432:5432"
    volumes:
      - db_data:/var/lib/postgresql/data

  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    depends_on:
      - db
    environment:
      SPRING_PROFILES_ACTIVE: docker
      SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/vipersdb
      SPRING_DATASOURCE_USERNAME: vipers
      SPRING_DATASOURCE_PASSWORD: vipers123

  frontend:
    build:
      context: ./frontend/vipers-ecommerce-ui
      dockerfile: Dockerfile
    ports:
      - "3000:3000"
    depends_on:
      - backend

volumes:
  db_data:
```

**Tasks:**
- [x] Update `backend` service to point to `backend`
- [x] Configure Spring profiles for Docker
- [ ] Ensure database migrations run automatically

---

### Phase 8: Documentation

#### 8.1 API Documentation
- [x] Configure SpringDoc OpenAPI
- [x] Add Swagger UI at `/swagger-ui.html`
- [x] Add OpenAPI JSON at `/v3/api-docs`
- [ ] Document all endpoints with `@Operation`, `@Parameter`, etc.

#### 8.2 README Updates
- [ ] Update root `README.md` with Kotlin instructions
- [ ] Create `backend/README.md` with:
  - Build instructions (`./gradlew build`)
  - Run instructions (`./gradlew bootRun`)
  - Test instructions (`./gradlew test`)
  - Docker instructions

---

## 🔍 Key Differences: Entity vs Domain

### Current Issue (C# Implementation)
The current C# code mixes **persistence concerns** (EF Core annotations) with **business logic** in the same class:

```csharp
// Models/Domain/Customer.cs - MIXED CONCERNS ❌
public class Customer
{
    public int Id { get; set; }  // Persistence concern
    public string Name { get; private set; }
    public List<Order> Orders { get; set; } = new();  // EF Core navigation
    
    private static void Validate(string name, string email) { ... }  // Business logic
}
```

### New Approach (Kotlin + Clean Architecture)

#### Domain Model (Pure Business Logic)
```kotlin
// domain/model/Customer.kt - PURE DOMAIN ✅
data class Customer(
    val id: Int,
    val name: String,
    val email: String,
    val orders: List<Order> = emptyList()
) {
    init {
        validate()  // Business logic only
    }
    
    private fun validate() { ... }
}
```

#### Entity Model (Persistence Only)
```kotlin
// infrastructure/persistence/entity/CustomerEntity.kt - PERSISTENCE ONLY ✅
@Entity
@Table(name = "customers")
data class CustomerEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int? = null,
    
    @Column(nullable = false)
    val name: String,
    
    @Column(nullable = false, unique = true)
    val email: String,
    
    @OneToMany(mappedBy = "customer")
    val orders: List<OrderEntity> = emptyList()
)
```

#### Mapper (Converts Between Layers)
```kotlin
// infrastructure/persistence/mapper/CustomerMapper.kt
object CustomerMapper {
    fun toDomain(entity: CustomerEntity): Customer = Customer(
        id = entity.id,
        name = entity.name,
        email = entity.email,
        orders = entity.orders.map { OrderMapper.toDomain(it) }
    )
    
    fun toEntity(domain: Customer): CustomerEntity = CustomerEntity(
        id = domain.id,
        name = domain.name,
        email = domain.email
    )
}
```

---

## 🎯 Business Logic Preservation

### Critical Business Rules to Maintain

#### Customer Validation
- Name: not empty, length ≥ 3, valid name format
- Email: not empty, valid email format

#### Order Validation
- Must have a customer
- Must have at least one product
- Total amount calculated from products

#### Order Creation Flow
1. Validate customer exists
2. Get or create products
3. Build order products
4. Calculate total amount
5. Save order

**All validation logic, calculations, and business rules MUST be preserved exactly.**

---

## 📝 Build Configuration

### build.gradle.kts (Key Dependencies)

```kotlin
plugins {
    kotlin("jvm") version "2.1.0"
    kotlin("plugin.spring") version "2.1.0"
    kotlin("plugin.jpa") version "2.1.0"
    id("org.springframework.boot") version "3.4.1"
    id("io.spring.dependency-management") version "1.1.7"
}

dependencies {
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    
    // Kotlin
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    
    // Database
    runtimeOnly("org.postgresql:postgresql")
    
    // API Documentation
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.7.0")
    
    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("io.mockk:mockk:1.13.13")
    testImplementation("com.h2database:h2")
}
```

---

## ✅ Validation Checklist

Before merging `feat/rewriting-in-kotlin`:

### Functional Requirements
- [ ] All API endpoints return same responses as .NET version
- [ ] Customer validation works identically
- [ ] Order total calculation is accurate
- [ ] Database schema matches existing structure
- [ ] CORS allows `http://localhost:3000`

### Non-Functional Requirements
- [ ] All unit tests pass (`./gradlew test`)
- [ ] Integration tests pass
- [ ] Docker build succeeds
- [ ] `docker-compose up` works end-to-end
- [ ] Swagger UI accessible at `/swagger-ui.html`
- [ ] Frontend connects successfully (no changes needed)

### Code Quality
- [ ] Clean Architecture layers respected
- [ ] No business logic in entities
- [ ] No persistence logic in domain models
- [ ] All use cases have single responsibility
- [ ] Code follows Kotlin conventions

---

## 🚀 Execution Timeline

| Phase | Estimated Time | Priority |
|-------|---------------|----------|
| Phase 1: Setup | 2-3 hours | High |
| Phase 2: Domain | 3-4 hours | High |
| Phase 3: Application | 4-5 hours | High |
| Phase 4: Infrastructure | 5-6 hours | High |
| Phase 5: Presentation | 3-4 hours | High |
| Phase 6: Testing | 6-8 hours | High |
| Phase 7: Docker | 2-3 hours | Medium |
| Phase 8: Documentation | 2-3 hours | Medium |
| **Total** | **27-36 hours** | - |

---

## 📚 References

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Kotlin Language Guide](https://kotlinlang.org/docs/home.html)
- [Clean Architecture by Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [MockK Documentation](https://mockk.io/)

---

## 🔐 Security Considerations

- [ ] Use environment variables for sensitive data
- [ ] Never hardcode database credentials
- [ ] Implement proper exception handling (no stack traces in production)
- [ ] Validate all user inputs
- [ ] Use parameterized queries (JPA handles this)

---

## 🎉 Success Criteria

The rewrite is complete when:

1. ✅ All existing API endpoints work identically
2. ✅ All business logic is preserved
3. ✅ All tests pass (unit + integration)
4. ✅ Frontend works without any modifications
5. ✅ Docker deployment works seamlessly
6. ✅ API documentation is complete and accessible
7. ✅ Code follows Clean Architecture principles
8. ✅ Entity and Domain models are properly separated

---

## 📞 Support & Questions

For questions or clarifications during implementation:
- Review existing C# code for business logic reference
- Consult Clean Architecture documentation
- Check Spring Boot best practices
- Refer to Kotlin idioms and conventions

---

**Document Version:** 1.0  
**Created:** October 2025  
**Branch:** `feat/rewriting-in-kotlin`  
**Status:** Ready for Implementation
