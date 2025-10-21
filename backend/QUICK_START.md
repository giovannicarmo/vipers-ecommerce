# ⚡ Quick Start Guide

## Prerequisites
- .NET 9 SDK
- Docker Desktop
- Your favorite IDE (VS Code, Visual Studio, Rider)

## 🚀 Get Started in 3 Steps

### 1️⃣ Build the Solution
```powershell
.\build.ps1
```

### 2️⃣ Create Database Migration
```powershell
.\create-migration.ps1
```

### 3️⃣ Run the Application
```powershell
.\run-local.ps1
```

**That's it!** 🎉

The API will be available at:
- **API**: http://localhost:5000
- **Swagger UI**: http://localhost:5000/swagger
- **Health Check**: http://localhost:5000/api

## 🧪 Test the API

### Login/Register a Customer
```bash
curl -X POST http://localhost:5000/api/customer/login \
  -H "Content-Type: application/json" \
  -d '{"name": "John Doe", "email": "john@example.com"}'
```

### Create an Order
```bash
curl -X POST http://localhost:5000/api/order/conclude \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "orderProducts": [
      {
        "product": {
          "id": 0,
          "title": "Product 1",
          "price": 29.99,
          "description": "Test product"
        },
        "quantity": 2
      }
    ]
  }'
```

### Get Customer Orders
```bash
curl http://localhost:5000/api/order/customer/1
```

## 📁 Project Structure

```
src/
├── VipersEcommerce.Domain/          # ✅ Pure business logic
├── VipersEcommerce.Application/     # ✅ Use cases (CQRS with MediatR)
├── VipersEcommerce.Infrastructure/  # ✅ Data access & external services
└── VipersEcommerce.Api/             # ✅ REST API endpoints
```

## 🛠️ Development Commands

### Build
```powershell
dotnet build VipersEcommerce.sln
```

### Run Tests (when available)
```powershell
dotnet test
```

### Create New Migration
```powershell
.\create-migration.ps1 -MigrationName "YourMigrationName"
```

### Stop Database
```powershell
docker-compose down
```

### Clean Database (Reset)
```powershell
docker-compose down -v
docker-compose up -d
.\create-migration.ps1
```

## 🐛 Troubleshooting

### Port 5000 Already in Use
Edit `src/VipersEcommerce.Api/Properties/launchSettings.json` and change the port.

### Database Connection Failed
1. Check if PostgreSQL is running: `docker ps`
2. Verify connection string in `src/VipersEcommerce.Api/appsettings.json`

### Migration Failed
Ensure the database is running and accessible before creating migrations.

## 📚 Learn More

- [README.md](./README.md) - Full documentation
- [MIGRATION_GUIDE.md](./MIGRATION_GUIDE.md) - Architecture migration details
- [Swagger UI](http://localhost:5000/swagger) - Interactive API documentation (when running)

## 🎯 What's Next?

1. Explore the Swagger UI at http://localhost:5000/swagger
2. Test the API endpoints with your frontend
3. Review the Clean Architecture structure
4. Add more features following the established patterns

Happy coding! 💻✨
