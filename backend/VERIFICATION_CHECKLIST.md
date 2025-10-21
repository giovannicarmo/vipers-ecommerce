# ✅ Verification Checklist

## Pre-Deployment Checklist

### 🏗️ Build & Compilation
- [ ] Run `dotnet restore VipersEcommerce.sln` - All packages restored
- [ ] Run `dotnet build VipersEcommerce.sln` - Solution builds successfully
- [ ] No compilation errors
- [ ] No compilation warnings (or acceptable warnings documented)

### 🗄️ Database
- [ ] PostgreSQL container running (`docker-compose up -d`)
- [ ] Connection string configured in `appsettings.json`
- [ ] Initial migration created (`.\create-migration.ps1`)
- [ ] Database schema matches expectations
- [ ] Test data can be inserted

### 🚀 Application Startup
- [ ] API starts without errors (`.\run-local.ps1` or `dotnet run`)
- [ ] Migrations applied automatically on startup
- [ ] Serilog logging working
- [ ] No startup exceptions in logs

### 🌐 API Endpoints
- [ ] Health check endpoint accessible: `GET http://localhost:5000/api`
- [ ] Swagger UI accessible: `http://localhost:5000/swagger`
- [ ] All endpoints documented in Swagger

### 🧪 Functional Testing

#### Customer Endpoints
- [ ] **POST** `/api/customer/login` - Register new customer
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com"
  }
  ```
  Expected: 200 OK with customer data

- [ ] **POST** `/api/customer/login` - Login existing customer
  Expected: 200 OK with customer data

- [ ] **POST** `/api/customer/login` - Invalid email format
  Expected: 422 Unprocessable Entity

- [ ] **POST** `/api/customer/login` - Wrong name for existing email
  Expected: 401 Unauthorized

#### Order Endpoints
- [ ] **POST** `/api/order/conclude` - Create order with new products
  ```json
  {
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
  }
  ```
  Expected: 200 OK with order data

- [ ] **POST** `/api/order/conclude` - Create order with existing products
  Expected: 200 OK with order data

- [ ] **POST** `/api/order/conclude` - Invalid customer ID
  Expected: 404 Not Found

- [ ] **GET** `/api/order/customer/{customerId}` - Get customer orders
  Expected: 200 OK with list of orders

### 🔒 Error Handling
- [ ] Validation errors return 422 status
- [ ] Business errors return 401 status
- [ ] Not found errors return 404 status
- [ ] Error messages are descriptive
- [ ] No sensitive data in error responses

### 📝 Logging
- [ ] Startup logs visible in console
- [ ] Request logs captured (Serilog)
- [ ] Error logs include stack traces
- [ ] Log levels appropriate (Debug/Info/Warning/Error)

### 🐳 Docker
- [ ] Dockerfile builds successfully
  ```bash
  docker build -t vipers-api -f src/VipersEcommerce.Api/Dockerfile .
  ```
- [ ] Container runs successfully
- [ ] Docker Compose file works (if using full stack)

### 🔄 CORS
- [ ] Frontend can connect from `http://localhost:3000`
- [ ] CORS headers present in responses
- [ ] Preflight requests handled correctly

### 📊 Architecture Validation
- [ ] Domain layer has no external dependencies
- [ ] Application layer depends only on Domain
- [ ] Infrastructure depends on Domain and Application
- [ ] API depends on Application and Infrastructure
- [ ] No circular dependencies

### 🎯 Backward Compatibility
- [ ] All original API endpoints preserved
- [ ] Request/response formats unchanged
- [ ] Frontend works without modifications
- [ ] Database schema compatible (can reuse existing data)

---

## Post-Deployment Monitoring

### First 24 Hours
- [ ] Monitor error logs
- [ ] Check performance metrics
- [ ] Verify all critical paths working
- [ ] Monitor database connection pool
- [ ] Check memory usage

### Ongoing
- [ ] Set up health check monitoring
- [ ] Configure alerts for errors
- [ ] Regular log review
- [ ] Performance profiling

---

## Known Issues / Limitations

Document any known issues here:

- [ ] _Issue 1_: Description and workaround
- [ ] _Issue 2_: Description and workaround

---

## Sign-Off

- [ ] Development team tested
- [ ] Code reviewed
- [ ] Documentation updated
- [ ] Stakeholders informed
- [ ] Ready for deployment

**Tested by:** _____________  
**Date:** _____________  
**Approved by:** _____________  
**Date:** _____________
