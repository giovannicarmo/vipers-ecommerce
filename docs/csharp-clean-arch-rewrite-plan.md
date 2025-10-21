# 🚀 Backend Refactoring Plan: C# + .NET 9 + Clean Architecture

## 📋 Overview

This document outlines the comprehensive plan to **refactor** the Vipers E-Commerce backend from the current **layered architecture** to **Clean Architecture** principles, applying modern .NET 9 conventions and best practices while preserving all existing business logic.

---

## 🎯 Objectives

- ✅ Refactor to **Clean Architecture** (Onion Architecture)
- ✅ Use **.NET 9** with latest features and conventions
- ✅ Separate **Entity** (persistence) from **Domain** (business logic) models
- ✅ Implement **Use Cases** with **MediatR** (CQRS pattern)
- ✅ Apply **Result pattern** for error handling
- ✅ Add **FluentValidation** for input validation
- ✅ Enhance **Swagger/OpenAPI** documentation
- ✅ Improve unit tests with **xUnit**, **FluentAssertions**, and **NSubstitute**
- ✅ Update **Dockerfile** for optimized builds
- ✅ Create feature branch: `feat/clean-architecture-refactor`
- ✅ **DO NOT** modify frontend or business logic

---

## 🏗️ Clean Architecture Structure

```
backend/
├── src/
│   ├── VipersEcommerce.Domain/              # Enterprise Business Rules
│   │   ├── Entities/
│   │   │   ├── Customer.cs
│   │   │   ├── Order.cs
│   │   │   ├── Product.cs
│   │   │   └── OrderProduct.cs
│   │   ├── Exceptions/
│   │   │   ├── BusinessException.cs
│   │   │   └── ValidationException.cs
│   │   ├── Repositories/
│   │   │   ├── ICustomerRepository.cs
│   │   │   ├── IOrderRepository.cs
│   │   │   └── IProductRepository.cs
│   │   └── Common/
│   │       ├── IEntity.cs
│   │       └── Result.cs
│   │
│   ├── VipersEcommerce.Application/         # Application Business Rules
│   │   ├── Common/
│   │   │   ├── Behaviours/
│   │   │   │   ├── ValidationBehaviour.cs
│   │   │   │   └── LoggingBehaviour.cs
│   │   │   └── Mappings/
│   │   │       └── MappingProfile.cs
│   │   ├── Customers/
│   │   │   ├── Commands/
│   │   │   │   └── LoginOrRegisterCustomer/
│   │   │   ├── Queries/
│   │   │   │   └── GetCustomerById/
│   │   │   └── DTOs/
│   │   ├── Orders/
│   │   │   ├── Commands/
│   │   │   │   └── ConcludeOrder/
│   │   │   ├── Queries/
│   │   │   │   └── GetOrdersByCustomerId/
│   │   │   └── DTOs/
│   │   └── Products/
│   │       ├── Commands/
│   │       ├── Queries/
│   │       └── DTOs/
│   │
│   ├── VipersEcommerce.Infrastructure/      # Frameworks & Drivers
│   │   ├── Persistence/
│   │   │   ├── Configurations/
│   │   │   ├── Entities/
│   │   │   ├── Repositories/
│   │   │   ├── Mappers/
│   │   │   ├── ApplicationDbContext.cs
│   │   │   └── Migrations/
│   │   └── DependencyInjection.cs
│   │
│   └── VipersEcommerce.Api/                 # Presentation Layer
│       ├── Controllers/
│       ├── Filters/
│       ├── Program.cs
│       └── Dockerfile
│
└── tests/
    ├── VipersEcommerce.Domain.UnitTests/
    ├── VipersEcommerce.Application.UnitTests/
    ├── VipersEcommerce.Infrastructure.IntegrationTests/
    └── VipersEcommerce.Api.IntegrationTests/
```

---

## 📦 Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| **Language** | C# | 13 |
| **Framework** | .NET | 9.0 |
| **Database** | PostgreSQL | Latest |
| **ORM** | Entity Framework Core | 9.0 |
| **Mediator** | MediatR | 12.x |
| **Validation** | FluentValidation | 11.x |
| **Mapping** | AutoMapper | 13.x |
| **Testing** | xUnit + FluentAssertions + NSubstitute | Latest |
| **API Docs** | Swashbuckle | 6.x |
| **Logging** | Serilog | 4.x |

---

## 🔄 Refactoring Strategy

### Phase 1: Project Structure Setup

#### 1.1 Create Solution Structure
- [ ] Create `VipersEcommerce.sln` at backend root
- [ ] Create `src/` and `tests/` directories
- [ ] Create `VipersEcommerce.Domain` class library
- [ ] Create `VipersEcommerce.Application` class library
- [ ] Create `VipersEcommerce.Infrastructure` class library
- [ ] Rename `VipersECommerceApi` to `VipersEcommerce.Api`
- [ ] Add all projects to solution

#### 1.2 Install NuGet Packages
- [ ] Add MediatR to Application layer
- [ ] Add FluentValidation to Application layer
- [ ] Add AutoMapper to Application layer
- [ ] Add EF Core packages to Infrastructure layer
- [ ] Add Serilog to API layer

---

### Phase 2: Domain Layer

#### 2.1 Domain Entities
- [ ] Create `Customer.cs` with factory method and validation
- [ ] Create `Order.cs` with factory method and validation
- [ ] Create `Product.cs` entity
- [ ] Create `OrderProduct.cs` entity
- [ ] Remove EF Core annotations from domain entities

#### 2.2 Domain Exceptions
- [ ] Move `BusinessException.cs` to Domain
- [ ] Move `ValidationException.cs` to Domain

#### 2.3 Repository Interfaces
- [ ] Move `ICustomerRepository` to Domain/Repositories
- [ ] Move `IOrderRepository` to Domain/Repositories
- [ ] Move `IProductRepository` to Domain/Repositories

#### 2.4 Common Types
- [ ] Create `Result<T>` class for error handling
- [ ] Create `IEntity` interface

---

### Phase 3: Application Layer

#### 3.1 Setup MediatR
- [ ] Configure MediatR in DependencyInjection
- [ ] Create `ValidationBehaviour<TRequest, TResponse>`
- [ ] Create `LoggingBehaviour<TRequest, TResponse>`

#### 3.2 Customer Use Cases
- [ ] Create `LoginOrRegisterCustomerCommand` with handler and validator
- [ ] Create `GetCustomerByIdQuery` with handler
- [ ] Create `CustomerDto`

#### 3.3 Order Use Cases
- [ ] Create `ConcludeOrderCommand` with handler and validator
- [ ] Create `GetOrdersByCustomerIdQuery` with handler
- [ ] Create `OrderDto` and `OrderProductDto`

#### 3.4 Product Use Cases
- [ ] Create `GetProductsByIdsQuery` with handler
- [ ] Create `CreateProductsCommand` with handler
- [ ] Create `ProductDto`

#### 3.5 AutoMapper Configuration
- [ ] Create `MappingProfile` with all mappings

---

### Phase 4: Infrastructure Layer

#### 4.1 EF Core Entities
- [ ] Create `CustomerEntity.cs` (separate from domain)
- [ ] Create `OrderEntity.cs`
- [ ] Create `ProductEntity.cs`
- [ ] Create `OrderProductEntity.cs`

#### 4.2 EF Core Configurations
- [ ] Create `CustomerConfiguration` using Fluent API
- [ ] Create `OrderConfiguration`
- [ ] Create `ProductConfiguration`
- [ ] Create `OrderProductConfiguration`

#### 4.3 Mappers (Entity ↔ Domain)
- [ ] Create `CustomerMapper`
- [ ] Create `OrderMapper`
- [ ] Create `ProductMapper`

#### 4.4 Repository Implementations
- [ ] Refactor `CustomerRepository` to use mappers
- [ ] Refactor `OrderRepository` to use mappers
- [ ] Refactor `ProductRepository` to use mappers

#### 4.5 ApplicationDbContext
- [ ] Update to use entity configurations
- [ ] Implement `IApplicationDbContext` interface
- [ ] Update to use separate entity classes

#### 4.6 Dependency Injection
- [ ] Create `DependencyInjection.cs` extension method

---

### Phase 5: Presentation Layer (API)

#### 5.1 Base API Controller
- [ ] Create `ApiController` base class with MediatR
- [ ] Create `HandleResult<T>` method

#### 5.2 Refactor Controllers
- [ ] Refactor `CustomerController` to use MediatR
- [ ] Refactor `OrderController` to use MediatR
- [ ] Add comprehensive Swagger documentation

#### 5.3 Exception Handling
- [ ] Create `ApiExceptionFilterAttribute`
- [ ] Register in `Program.cs`

#### 5.4 Program.cs Refactoring
- [ ] Add Serilog configuration
- [ ] Register all layers (Domain, Application, Infrastructure)
- [ ] Configure Swagger with detailed documentation

---

### Phase 6: Testing

#### 6.1 Domain Tests
- [ ] Refactor `CustomerTests.cs` with FluentAssertions
- [ ] Refactor `OrderTests.cs` with FluentAssertions

#### 6.2 Application Tests
- [ ] Create `LoginOrRegisterCustomerCommandHandlerTests.cs`
- [ ] Create `ConcludeOrderCommandHandlerTests.cs`
- [ ] Use NSubstitute for mocking

#### 6.3 Infrastructure Tests
- [ ] Create `CustomerRepositoryTests.cs` with in-memory DB
- [ ] Create `OrderRepositoryTests.cs`

#### 6.4 API Integration Tests
- [ ] Create `CustomerControllerTests.cs` with WebApplicationFactory
- [ ] Create `OrderControllerTests.cs`

---

### Phase 7: Docker & Deployment

#### 7.1 Update Dockerfile
```dockerfile
FROM mcr.microsoft.com/dotnet/sdk:9.0 AS build
WORKDIR /src
COPY ["src/VipersEcommerce.Api/VipersEcommerce.Api.csproj", "VipersEcommerce.Api/"]
COPY ["src/VipersEcommerce.Application/VipersEcommerce.Application.csproj", "VipersEcommerce.Application/"]
COPY ["src/VipersEcommerce.Domain/VipersEcommerce.Domain.csproj", "VipersEcommerce.Domain/"]
COPY ["src/VipersEcommerce.Infrastructure/VipersEcommerce.Infrastructure.csproj", "VipersEcommerce.Infrastructure/"]
RUN dotnet restore "VipersEcommerce.Api/VipersEcommerce.Api.csproj"
COPY src/ .
RUN dotnet build "VipersEcommerce.Api/VipersEcommerce.Api.csproj" -c Release -o /app/build
RUN dotnet publish "VipersEcommerce.Api/VipersEcommerce.Api.csproj" -c Release -o /app/publish

FROM mcr.microsoft.com/dotnet/aspnet:9.0
WORKDIR /app
COPY --from=build /app/publish .
ENTRYPOINT ["dotnet", "VipersEcommerce.Api.dll"]
```

- [ ] Update Dockerfile for new project structure
- [ ] Update docker-compose.yml

---

## 🔍 Key Improvements

### Separation of Concerns

**Before (Current):**
```csharp
// Mixed concerns - EF Core + Business Logic
public class Customer
{
    public int Id { get; set; }  // Persistence
    public string Name { get; private set; }
    private static void Validate() { } // Business logic
}
```

**After (Clean Architecture):**
```csharp
// Domain Entity - Pure business logic
public sealed class Customer
{
    public int Id { get; private set; }
    public string Name { get; private set; }
    
    public static Customer Create(string name, string email)
    {
        Validate(name, email);
        return new Customer(0, name, email);
    }
}

// Infrastructure Entity - Pure persistence
public class CustomerEntity
{
    public int Id { get; set; }
    public string Name { get; set; } = string.Empty;
    public string Email { get; set; } = string.Empty;
}
```

### CQRS with MediatR

**Before:**
```csharp
public class CustomerService : ICustomerService
{
    public async Task<CustomerDto> LoginOrRegisterAsync(CustomerDto dto) { }
    public async Task<Customer?> GetByIdAsync(int id) { }
}
```

**After:**
```csharp
// Command
public record LoginOrRegisterCustomerCommand(string Name, string Email) 
    : IRequest<Result<CustomerDto>>;

// Query
public record GetCustomerByIdQuery(int Id) 
    : IRequest<Result<CustomerDto>>;
```

### Result Pattern

**Before:**
```csharp
try { }
catch (BusinessException e) { return Unauthorized(e.Message); }
catch (ValidationException e) { return UnprocessableEntity(e.Message); }
```

**After:**
```csharp
var result = await Mediator.Send(command);
return HandleResult(result); // Centralized error handling
```

---

## ✅ Validation Checklist

- [ ] All API endpoints return same responses
- [ ] All business logic preserved
- [ ] All unit tests pass
- [ ] All integration tests pass
- [ ] Docker build succeeds
- [ ] Frontend works without changes
- [ ] Swagger documentation complete

---

## 🚀 Execution Timeline

| Phase | Estimated Time | Priority |
|-------|---------------|----------|
| Phase 1: Setup | 2-3 hours | High |
| Phase 2: Domain | 4-5 hours | High |
| Phase 3: Application | 6-8 hours | High |
| Phase 4: Infrastructure | 5-6 hours | High |
| Phase 5: API | 3-4 hours | High |
| Phase 6: Testing | 6-8 hours | High |
| Phase 7: Docker | 2-3 hours | Medium |
| **Total** | **28-37 hours** | - |

---

## 📚 References

- [Clean Architecture by Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [.NET 9 Documentation](https://learn.microsoft.com/en-us/dotnet/core/whats-new/dotnet-9/overview)
- [MediatR Documentation](https://github.com/jbogard/MediatR)
- [FluentValidation Documentation](https://docs.fluentvalidation.net/)

---

**Document Version:** 1.0  
**Created:** October 2025  
**Branch:** `feat/clean-architecture-refactor`  
**Status:** Ready for Implementation
