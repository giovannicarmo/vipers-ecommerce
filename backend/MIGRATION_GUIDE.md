# Migration Guide: From Layered to Clean Architecture

## 🎯 Overview

This guide explains how the Vipers E-Commerce backend was migrated from a layered architecture to Clean Architecture.

## 📊 Architecture Comparison

### Before (Layered Architecture)
```
VipersECommerceApi/
├── Controllers/
├── Services/
├── Repositories/
├── Models/
│   ├── Domain/
│   └── DTOs/
├── Data/
└── Exceptions/
```

### After (Clean Architecture)
```
src/
├── VipersEcommerce.Domain/         # Core business logic
├── VipersEcommerce.Application/    # Use cases (CQRS)
├── VipersEcommerce.Infrastructure/ # Data access
└── VipersEcommerce.Api/            # HTTP endpoints
```

## 🔄 Key Changes

### 1. Domain Layer
- **Before**: Domain models mixed with EF Core annotations
- **After**: Pure domain entities with factory methods and validation

```csharp
// Before
public class Customer
{
    public int Id { get; set; }
    public string Name { get; private set; }
    // Mixed with EF concerns
}

// After
public sealed class Customer : IEntity
{
    private Customer(int id, string name, string email) { ... }
    public static Customer Create(string name, string email) { ... }
    public static Customer Restore(int id, string name, string email) { ... }
}
```

### 2. Application Layer
- **Before**: Service classes with multiple responsibilities
- **After**: CQRS pattern with MediatR

```csharp
// Before
public class CustomerService : ICustomerService
{
    public async Task<CustomerDto> LoginOrRegisterAsync(CustomerDto dto) { ... }
}

// After
public record LoginOrRegisterCustomerCommand(string Name, string Email) 
    : IRequest<Result<CustomerDto>>;

public class LoginOrRegisterCustomerCommandHandler 
    : IRequestHandler<LoginOrRegisterCustomerCommand, Result<CustomerDto>> { ... }
```

### 3. Infrastructure Layer
- **Before**: DbContext directly used domain models
- **After**: Separate persistence entities with mappers

```csharp
// Before
public DbSet<Customer> Customers => Set<Customer>();

// After
public DbSet<CustomerEntity> Customers => Set<CustomerEntity>();
// + CustomerMapper to convert between domain and persistence models
```

### 4. API Layer
- **Before**: Controllers with try-catch blocks
- **After**: Base controller with Result pattern

```csharp
// Before
try {
    return await _service.LoginOrRegisterAsync(dto);
} catch (BusinessException e) {
    return Unauthorized(e.Message);
}

// After
var result = await Mediator.Send(command);
return HandleResult(result);
```

## 📦 New Dependencies

### Application Layer
- `MediatR` (12.4.1) - CQRS pattern
- `FluentValidation` (11.11.0) - Input validation
- `AutoMapper` (13.0.1) - DTO mapping

### Infrastructure Layer
- Same EF Core packages as before

### API Layer
- `Serilog.AspNetCore` (8.0.3) - Structured logging
- `Swashbuckle.AspNetCore` (6.10.2) - API documentation

## 🚀 Migration Steps

### Step 1: Create New Projects
```bash
dotnet new classlib -n VipersEcommerce.Domain -o src/VipersEcommerce.Domain
dotnet new classlib -n VipersEcommerce.Application -o src/VipersEcommerce.Application
dotnet new classlib -n VipersEcommerce.Infrastructure -o src/VipersEcommerce.Infrastructure
dotnet new webapi -n VipersEcommerce.Api -o src/VipersEcommerce.Api
```

### Step 2: Add Project References
```bash
# Application references Domain
dotnet add src/VipersEcommerce.Application reference src/VipersEcommerce.Domain

# Infrastructure references Domain and Application
dotnet add src/VipersEcommerce.Infrastructure reference src/VipersEcommerce.Domain
dotnet add src/VipersEcommerce.Infrastructure reference src/VipersEcommerce.Application

# API references Application and Infrastructure
dotnet add src/VipersEcommerce.Api reference src/VipersEcommerce.Application
dotnet add src/VipersEcommerce.Api reference src/VipersEcommerce.Infrastructure
```

### Step 3: Create Initial Migration
```bash
cd src/VipersEcommerce.Infrastructure
dotnet ef migrations add InitialCreate \
    --startup-project ../VipersEcommerce.Api \
    --context ApplicationDbContext \
    --output-dir Persistence/Migrations
```

### Step 4: Update Connection String
Update `appsettings.json` in the API project to match your database configuration.

### Step 5: Run the Application
```bash
cd src/VipersEcommerce.Api
dotnet run
```

## ✅ Benefits Achieved

1. **Better Separation of Concerns**: Each layer has a single, well-defined responsibility
2. **Improved Testability**: Domain logic can be tested without infrastructure dependencies
3. **CQRS Pattern**: Separate read and write operations for better scalability
4. **Result Pattern**: Consistent error handling across the application
5. **Dependency Rule**: Dependencies point inward (API → Application → Domain)
6. **Framework Independence**: Domain layer has no external dependencies

## 🔍 Validation

### API Compatibility
All existing API endpoints remain the same:
- `POST /api/customer/login`
- `POST /api/order/conclude`
- `GET /api/order/customer/{customerId}`

### Frontend Compatibility
No changes required in the frontend - all API contracts are preserved.

## 📝 Notes

- The old `VipersECommerceApi/` folder can be archived after successful migration
- Database schema remains unchanged - no data migration needed
- All business logic has been preserved and enhanced with better validation
- Error handling is now centralized and consistent
