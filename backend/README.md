# Vipers E-Commerce Backend - Clean Architecture

## 🏗️ Architecture Overview

This project follows **Clean Architecture** principles with clear separation of concerns:

```
├── src/
│   ├── VipersEcommerce.Domain/          # Enterprise Business Rules
│   ├── VipersEcommerce.Application/     # Application Business Rules (Use Cases)
│   ├── VipersEcommerce.Infrastructure/  # External Interfaces (Database, etc.)
│   └── VipersEcommerce.Api/             # Presentation Layer (Controllers)
└── tests/
```

## 🚀 Getting Started

### Prerequisites
- .NET 9 SDK
- PostgreSQL (via Docker)
- Docker & Docker Compose

### Running the Application

1. **Start the database:**
```bash
docker-compose up -d
```

2. **Create initial migration (first time only):**
```bash
cd src/VipersEcommerce.Infrastructure
dotnet ef migrations add InitialCreate --startup-project ../VipersEcommerce.Api --context ApplicationDbContext
```

3. **Run the API:**
```bash
cd src/VipersEcommerce.Api
dotnet run
```

The API will be available at:
- HTTP: `http://localhost:5000`
- Swagger UI: `http://localhost:5000/swagger`

### Building with Docker

```bash
docker build -t vipers-ecommerce-api -f src/VipersEcommerce.Api/Dockerfile .
```

## 📚 Key Patterns

### CQRS with MediatR
Commands and Queries are separated for better scalability and maintainability.

**Example Command:**
```csharp
var command = new LoginOrRegisterCustomerCommand("John Doe", "john@example.com");
var result = await Mediator.Send(command);
```

### Result Pattern
All use cases return a `Result<T>` for consistent error handling:
```csharp
if (result.IsSuccess)
    return Ok(result.Value);
else
    return HandleError(result.ErrorType, result.Error);
```

### Domain-Driven Design
- **Domain Entities**: Pure business logic, no infrastructure concerns
- **Persistence Entities**: EF Core-specific entities for database mapping
- **Mappers**: Convert between domain and persistence models

## 🧪 Testing

Run all tests:
```bash
dotnet test
```

## 📖 API Endpoints

### Customer
- `POST /api/customer/login` - Login or register a customer

### Order
- `POST /api/order/conclude` - Create a new order
- `GET /api/order/customer/{customerId}` - Get all orders for a customer

## 🔧 Configuration

Update `appsettings.json` to configure:
- Database connection string
- Logging levels
- CORS policies

## 📝 Migration from Old Architecture

The previous layered architecture has been refactored to Clean Architecture:
- **Old**: `VipersECommerceApi/` (monolithic structure)
- **New**: `src/` with separate projects for each layer

All business logic has been preserved, with improved:
- Testability
- Maintainability
- Separation of concerns
- Error handling
