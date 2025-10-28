# 🚀 Backend Rewrite Implementation Plan: Java 25 + Spring Boot + Clean Architecture

## 📋 Overview

Comprehensive plan to rewrite the Vipers E-Commerce backend from **ASP.NET Core (.NET 9)** to **Java 25 with Spring Boot**, applying **Clean Architecture** principles while preserving all existing business logic.

---

## 🎯 Objectives

- ✅ Rewrite backend in **Java 25** (latest with modern features)
- ✅ Use **Spring Boot 3.4.x** (latest stable)
- ✅ Apply **Clean Architecture** principles
- ✅ Separate **Entity** (persistence) from **Domain** (business logic) models
- ✅ Use **Maven** for dependency management
- ✅ Leverage modern Java features: **Records**, **Pattern Matching**, **Virtual Threads**, **Sealed Classes**
- ✅ Implement **Swagger/SpringDoc** for API documentation
- ✅ Rewrite unit tests using **JUnit 5** and **Mockito**
- ✅ Update **Dockerfile** and **docker-compose.yml**
- ✅ Create feature branch: `feat/rewriting-in-java25`
- ✅ **DO NOT** modify frontend or business logic

---

## 🏗️ Clean Architecture Structure

```
backend-java/
├── src/main/java/com/vipers/ecommerce/
│   ├── VipersEcommerceApplication.java
│   ├── domain/                    # Enterprise Business Rules
│   │   ├── model/                 # Domain Models (pure business logic)
│   │   ├── exception/             # Domain Exceptions
│   │   ├── validation/            # Validation Utilities
│   │   └── repository/            # Repository Interfaces (ports)
│   ├── application/               # Application Business Rules
│   │   ├── usecase/               # Use Cases / Services
│   │   └── dto/                   # Application DTOs (Records)
│   ├── infrastructure/            # Frameworks & Drivers
│   │   ├── persistence/           # Database Implementation
│   │   │   ├── entity/            # JPA Entities
│   │   │   ├── repository/        # Spring Data JPA
│   │   │   ├── adapter/           # Repository Adapters
│   │   │   └── mapper/            # Entity <-> Domain Mappers
│   │   └── config/                # Configuration
│   └── presentation/              # Interface Adapters
│       ├── controller/            # REST Controllers
│       ├── mapper/                # DTO <-> Domain Mappers
│       └── exception/             # Exception Handlers
└── src/test/java/                 # Mirror structure for tests
```

---

## 📦 Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Language** | Java | 25 |
| **Framework** | Spring Boot | 3.4.x |
| **Build Tool** | Maven | 3.9.x |
| **Database** | PostgreSQL | Latest |
| **ORM** | Spring Data JPA / Hibernate | 6.x |
| **Migration** | Flyway | 10.x |
| **Testing** | JUnit 5 + Mockito | 5.11.x / 5.x |
| **API Docs** | SpringDoc OpenAPI | 2.7.x |

---

## 🆕 Modern Java 25 Features

### Records
```java
public record CustomerDto(Integer id, String name, String email) {}
```

### Pattern Matching
```java
switch (exception) {
    case ValidationException ve -> handleValidation(ve);
    case BusinessException be -> handleBusiness(be);
    default -> handleGeneric(exception);
}
```

### Sealed Classes
```java
public sealed class DomainException extends RuntimeException
    permits ValidationException, BusinessException, ResourceNotFoundException {}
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
var query = """
    SELECT c FROM CustomerEntity c
    LEFT JOIN FETCH c.orders
    WHERE c.id = :id
    """;
```

---

## 🔄 Migration Phases

### Phase 1: Project Setup
- [ ] Create `backend-java` directory
- [ ] Initialize Maven project with Java 25
- [ ] Configure `pom.xml` with dependencies
- [ ] Create package structure
- [ ] Configure `application.yml` profiles (dev, docker, test)
- [ ] Set up CORS, Swagger, Flyway
- [ ] Enable Virtual Threads

### Phase 2: Domain Layer

#### Domain Models
```java
// domain/model/Customer.java
public class Customer {
    private final Integer id;
    private final String name;
    private final String email;
    private final List<Order> orders;
    
    public Customer(Integer id, String name, String email, List<Order> orders) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.orders = orders != null ? List.copyOf(orders) : List.of();
        validate();
    }
    
    private void validate() {
        ValidationUtils.validateName(name);
        ValidationUtils.validateEmail(email);
    }
    
    // Getters and defensive copies
}
```

```java
// domain/model/Order.java
public class Order {
    private final Integer id;
    private final Integer customerId;
    private final List<Product> products;
    private final BigDecimal totalAmount;
    
    public Order(Integer id, Integer customerId, List<Product> products) {
        validate(customerId, products);
        this.id = id;
        this.customerId = customerId;
        this.products = List.copyOf(products);
        this.totalAmount = calculateTotal();
    }
    
    private BigDecimal calculateTotal() {
        return products.stream()
            .map(Product::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
```

```java
// domain/model/Product.java (Record)
public record Product(Integer id, String name, BigDecimal price) {
    public Product {
        if (name == null || name.isBlank()) {
            throw new ValidationException("Product name cannot be empty");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Price must be non-negative");
        }
    }
}
```

#### Exceptions (Sealed Hierarchy)
```java
public sealed class DomainException extends RuntimeException
    permits ValidationException, BusinessException, ResourceNotFoundException {
    public DomainException(String message) { super(message); }
}

public final class ValidationException extends DomainException {
    public ValidationException(String message) { super(message); }
}
```

#### Repository Interfaces
```java
public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(Integer id);
    List<Customer> findAll();
    boolean existsByEmail(String email);
}
```

**Tasks:**
- [ ] Create domain models: `Customer`, `Order`, `Product`
- [ ] Create sealed exception hierarchy
- [ ] Create `ValidationUtils` class
- [ ] Define repository interfaces

### Phase 3: Application Layer

#### DTOs (Records)
```java
public record CustomerDto(Integer id, String name, String email) {}
public record OrderDto(Integer id, Integer customerId, BigDecimal totalAmount, List<OrderProductDto> products) {}
public record ProductDto(Integer id, String name, BigDecimal price) {}
public record OrderProductDto(String productName, BigDecimal price) {}
```

#### Use Cases
```java
@Service
@RequiredArgsConstructor
public class CreateCustomerUseCase {
    private final CustomerRepository customerRepository;
    
    public Customer execute(String name, String email) {
        if (customerRepository.existsByEmail(email)) {
            throw new BusinessException("Email already exists");
        }
        return customerRepository.save(new Customer(null, name, email, List.of()));
    }
}
```

```java
@Service
@RequiredArgsConstructor
public class ConcludeOrderUseCase {
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    
    @Transactional
    public Order execute(Integer customerId, List<String> productNames) {
        customerRepository.findById(customerId)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        
        var products = productNames.stream()
            .map(this::getOrCreateProduct)
            .toList();
        
        var order = new Order(null, customerId, products);
        return orderRepository.save(order);
    }
    
    private Product getOrCreateProduct(String name) {
        return productRepository.findByName(name)
            .orElseGet(() -> productRepository.save(
                new Product(null, name, BigDecimal.valueOf(10.00))));
    }
}
```

**Tasks:**
- [ ] Create DTOs as records
- [ ] Implement `CreateCustomerUseCase`, `GetCustomerUseCase`, `GetAllCustomersUseCase`
- [ ] Implement `ConcludeOrderUseCase`, `GetOrdersByCustomerUseCase`
- [ ] Implement product use cases

### Phase 4: Infrastructure Layer

#### JPA Entities
```java
@Entity
@Table(name = "customers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<OrderEntity> orders = new ArrayList<>();
}
```

```java
@Entity
@Table(name = "orders")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private CustomerEntity customer;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;
    
    @ManyToMany
    @JoinTable(
        name = "order_products",
        joinColumns = @JoinColumn(name = "order_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private List<ProductEntity> products = new ArrayList<>();
}
```

#### Spring Data JPA Repositories
```java
@Repository
public interface JpaCustomerRepository extends JpaRepository<CustomerEntity, Integer> {
    boolean existsByEmail(String email);
    
    @Query("SELECT c FROM CustomerEntity c LEFT JOIN FETCH c.orders WHERE c.id = :id")
    Optional<CustomerEntity> findByIdWithOrders(@Param("id") Integer id);
}
```

#### Repository Adapters
```java
@Component
@RequiredArgsConstructor
public class CustomerRepositoryAdapter implements CustomerRepository {
    private final JpaCustomerRepository jpaRepository;
    private final CustomerMapper mapper;
    
    @Override
    public Customer save(Customer customer) {
        var entity = mapper.toEntity(customer);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Customer> findById(Integer id) {
        return jpaRepository.findByIdWithOrders(id).map(mapper::toDomain);
    }
}
```

#### Mappers
```java
@Component
public class CustomerMapper {
    public Customer toDomain(CustomerEntity entity) {
        return new Customer(
            entity.getId(),
            entity.getName(),
            entity.getEmail(),
            List.of() // Avoid circular mapping
        );
    }
    
    public CustomerEntity toEntity(Customer domain) {
        var entity = new CustomerEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setEmail(domain.getEmail());
        return entity;
    }
}
```

**Tasks:**
- [ ] Create JPA entities: `CustomerEntity`, `OrderEntity`, `ProductEntity`
- [ ] Create Spring Data repositories
- [ ] Create repository adapters
- [ ] Create mappers

### Phase 5: Presentation Layer

#### Controllers
```java
@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
@Tag(name = "Customer", description = "Customer management")
public class CustomerController {
    private final CreateCustomerUseCase createUseCase;
    private final GetCustomerUseCase getUseCase;
    private final GetAllCustomersUseCase getAllUseCase;
    private final CustomerDtoMapper mapper;
    
    @PostMapping
    @Operation(summary = "Create a new customer")
    public ResponseEntity<CustomerDto> create(@RequestBody @Valid CustomerDto dto) {
        var customer = createUseCase.execute(dto.name(), dto.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(customer));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDto> getById(@PathVariable Integer id) {
        var customer = getUseCase.execute(id);
        return ResponseEntity.ok(mapper.toDto(customer));
    }
    
    @GetMapping
    public ResponseEntity<List<CustomerDto>> getAll() {
        var customers = getAllUseCase.execute();
        return ResponseEntity.ok(customers.stream().map(mapper::toDto).toList());
    }
}
```

#### Exception Handler
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ErrorResponse> handleValidation(ValidationException ex) {
        var error = new ErrorResponse(ex.getMessage(), HttpStatus.UNPROCESSABLE_ENTITY.value());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }
    
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusiness(BusinessException ex) {
        var error = new ErrorResponse(ex.getMessage(), HttpStatus.UNAUTHORIZED.value());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
    }
    
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        var error = new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
```

**Tasks:**
- [ ] Create `CustomerController`, `OrderController`
- [ ] Create DTO mappers
- [ ] Create `GlobalExceptionHandler`
- [ ] Add Swagger annotations

### Phase 6: Testing

#### Domain Tests
```java
class CustomerTest {
    @Test
    void shouldValidateCustomerName() {
        assertThrows(ValidationException.class, 
            () -> new Customer(1, "Jo", "test@example.com", List.of()));
    }
}
```

#### Use Case Tests
```java
@ExtendWith(MockitoExtension.class)
class CreateCustomerUseCaseTest {
    @Mock
    private CustomerRepository repository;
    
    @InjectMocks
    private CreateCustomerUseCase useCase;
    
    @Test
    void shouldCreateCustomer() {
        when(repository.existsByEmail(anyString())).thenReturn(false);
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        
        var result = useCase.execute("John Doe", "john@example.com");
        
        assertNotNull(result);
        assertEquals("John Doe", result.getName());
    }
}
```

**Tasks:**
- [ ] Write domain model tests
- [ ] Write use case tests with Mockito
- [ ] Write repository adapter tests
- [ ] Write controller tests with MockMvc
- [ ] Write integration tests

### Phase 7: Docker & Deployment

#### Dockerfile
```dockerfile
# Build stage
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

#### docker-compose.yml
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
      context: ./backend-java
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
    ports:
      - "3000:3000"
    depends_on:
      - backend

volumes:
  db_data:
```

**Tasks:**
- [ ] Create multi-stage Dockerfile
- [ ] Update docker-compose.yml
- [ ] Configure Flyway migrations
- [ ] Test Docker deployment

### Phase 8: Documentation

**Tasks:**
- [ ] Configure SpringDoc OpenAPI
- [ ] Add Swagger UI at `/swagger-ui.html`
- [ ] Document all endpoints
- [ ] Update root README.md
- [ ] Create backend-java/README.md

---

## 📝 Maven Configuration (pom.xml)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.1</version>
    </parent>
    
    <groupId>com.vipers</groupId>
    <artifactId>ecommerce</artifactId>
    <version>1.0.0</version>
    <name>vipers-ecommerce</name>
    
    <properties>
        <java.version>25</java.version>
        <maven.compiler.source>25</maven.compiler.source>
        <maven.compiler.target>25</maven.compiler.target>
    </properties>
    
    <dependencies>
        <!-- Spring Boot -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        
        <!-- Database -->
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.flywaydb</groupId>
            <artifactId>flyway-core</artifactId>
        </dependency>
        
        <!-- Lombok -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <optional>true</optional>
        </dependency>
        
        <!-- API Documentation -->
        <dependency>
            <groupId>org.springdoc</groupId>
            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
            <version>2.7.0</version>
        </dependency>
        
        <!-- Testing -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.h2database</groupId>
            <artifactId>h2</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>
    
    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## ✅ Validation Checklist

### Functional Requirements
- [ ] All API endpoints return same responses as .NET version
- [ ] Customer validation works identically
- [ ] Order total calculation is accurate
- [ ] Database schema matches existing structure
- [ ] CORS allows `http://localhost:3000`

### Non-Functional Requirements
- [ ] All unit tests pass (`mvn test`)
- [ ] Integration tests pass
- [ ] Docker build succeeds
- [ ] `docker-compose up` works end-to-end
- [ ] Swagger UI accessible at `/swagger-ui.html`
- [ ] Frontend connects successfully

### Code Quality
- [ ] Clean Architecture layers respected
- [ ] No business logic in entities
- [ ] No persistence logic in domain models
- [ ] All use cases have single responsibility
- [ ] Code follows Java conventions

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

## 🔍 Key Differences: Entity vs Domain

### Current Issue (C# Implementation)
Mixed persistence concerns (EF Core) with business logic:
```csharp
public class Customer {
    public int Id { get; set; }  // Persistence concern
    private static void Validate(...) { ... }  // Business logic
}
```

### New Approach (Java + Clean Architecture)

**Domain Model (Pure Business Logic):**
```java
public class Customer {
    private final Integer id;
    private final String name;
    private final String email;
    
    private void validate() { /* Business logic only */ }
}
```

**Entity Model (Persistence Only):**
```java
@Entity
@Table(name = "customers")
public class CustomerEntity {
    @Id @GeneratedValue
    private Integer id;
    @Column(nullable = false)
    private String name;
    // No business logic
}
```

---

## 🎯 Business Logic Preservation

### Critical Business Rules
- **Customer Validation:** Name (≥ 3 chars), valid email
- **Order Validation:** Must have customer and ≥1 product
- **Order Creation Flow:** Validate → Get/Create products → Calculate total → Save

**All validation logic, calculations, and business rules MUST be preserved exactly.**

---

## 📚 References

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/)
- [Java 25 Documentation](https://docs.oracle.com/en/java/)
- [Clean Architecture by Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [SpringDoc OpenAPI](https://springdoc.org/)
- [JUnit 5 User Guide](https://junit.org/junit5/)

---

## 🎉 Success Criteria

1. ✅ All existing API endpoints work identically
2. ✅ All business logic is preserved
3. ✅ All tests pass (unit + integration)
4. ✅ Frontend works without modifications
5. ✅ Docker deployment works seamlessly
6. ✅ API documentation complete
7. ✅ Clean Architecture principles followed
8. ✅ Entity and Domain models properly separated

---

**Document Version:** 1.0  
**Created:** October 2025  
**Branch:** `feat/rewriting-in-java25`  
**Status:** Ready for Implementation
