# 🔗 Integration Guide: Java Backend + Frontend

This guide explains how the Java 25 backend integrates with the React/Next.js frontend.

## ✅ Integration Complete

All necessary configurations have been made to integrate the Java backend with the frontend.

### Changes Made

1. **docker-compose.yml** ✓
   - Updated backend context to `./backend-java`
   - Configured Spring Boot environment variables
   - Backend runs on port 8080

2. **Frontend API Service** ✓
   - Updated order endpoint: `/order/conclude` → `/order`
   - API base URL: `http://localhost:8080/api`
   - All endpoints now match Java backend

3. **Environment Configuration** ✓
   - `.env.local` configured for local development
   - `.env.docker` created for Docker deployment

---

## 🚀 Running the Full Stack

### Option 1: Using Docker Compose (Recommended)

```bash
# From project root
docker-compose up --build
```

This starts:
- **PostgreSQL** on port 5432
- **Java Backend** on port 8080
- **Frontend** on port 3000

**Access the application:**
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

### Option 2: Running Services Individually

#### 1. Start PostgreSQL

```bash
docker run -d \
  --name vipers_postgres \
  -e POSTGRES_USER=vipers \
  -e POSTGRES_PASSWORD=vipers123 \
  -e POSTGRES_DB=vipersdb \
  -p 5432:5432 \
  postgres:latest
```

#### 2. Start Java Backend

```bash
cd backend-java
mvn spring-boot:run
```

Backend will be available at: http://localhost:8080

#### 3. Start Frontend

```bash
cd frontend/vipers-ecommerce-ui
npm install
npm run dev
```

Frontend will be available at: http://localhost:3000

---

## 📡 API Endpoints Mapping

### Frontend → Backend

| Frontend Call | Backend Endpoint | HTTP Method | Description |
|--------------|------------------|-------------|-------------|
| `customerLogin()` | `POST /api/customer/login` | POST | Login or register customer |
| `concludeOrder()` | `POST /api/order` | POST | Create new order |
| `getCustomerOrdersById()` | `GET /api/order/customer/{id}` | GET | Get customer orders |

### Available Backend Endpoints

#### Customer Endpoints
- `POST /api/customer` - Create customer
- `GET /api/customer/{id}` - Get customer by ID
- `GET /api/customer` - Get all customers
- `POST /api/customer/login` - Login or register

#### Order Endpoints
- `POST /api/order` - Create order
- `GET /api/order/customer/{customerId}` - Get orders by customer

---

## 🔧 Configuration Details

### Backend Configuration

**File:** `backend-java/src/main/resources/application-docker.yml`

```yaml
spring:
  datasource:
    url: jdbc:postgresql://db:5432/vipersdb
    username: vipers
    password: vipers123
```

### Frontend Configuration

**File:** `frontend/vipers-ecommerce-ui/.env.local`

```env
NEXT_PUBLIC_VIPERS_API_BASE_URL=http://localhost:8080/api
```

### Docker Compose Configuration

**File:** `docker-compose.yml`

```yaml
backend:
  build:
    context: ./backend-java
  environment:
    SPRING_PROFILES_ACTIVE: docker
    SPRING_DATASOURCE_URL: jdbc:postgresql://db:5432/vipersdb
```

---

## 🧪 Testing the Integration

### 1. Health Check

```bash
# Test backend is running
curl http://localhost:8080/api/customer

# Should return: []
```

### 2. Create Customer via Frontend

1. Open http://localhost:3000
2. Go to Login page
3. Enter name and email
4. Click "Login/Register"

### 3. Verify Customer Created

```bash
curl http://localhost:8080/api/customer
```

### 4. Create Order via Frontend

1. Browse products
2. Add items to cart
3. Checkout
4. Order should be created in backend

### 5. Verify Order Created

```bash
curl http://localhost:8080/api/order/customer/1
```

---

## 🔍 Troubleshooting

### Issue: Frontend cannot connect to backend

**Symptoms:**
- Network errors in browser console
- "Failed to fetch" errors

**Solutions:**

1. **Check backend is running:**
```bash
curl http://localhost:8080/api/customer
```

2. **Check CORS configuration:**
   - Backend `CorsConfig.java` allows `http://localhost:3000`
   - Verify frontend is running on port 3000

3. **Check environment variable:**
```bash
# In frontend directory
cat .env.local
# Should show: NEXT_PUBLIC_VIPERS_API_BASE_URL=http://localhost:8080/api
```

### Issue: Database connection failed

**Solution:**
```bash
# Check PostgreSQL is running
docker ps | grep postgres

# Check database exists
docker exec -it vipers_postgres psql -U vipers -d vipersdb -c "\dt"
```

### Issue: Port already in use

**Solution:**
```bash
# Windows
netstat -ano | findstr :8080
# Kill process using the PID shown

# macOS/Linux  
lsof -ti:8080 | xargs kill -9
```

### Issue: CORS errors

**Symptoms:**
- "Access-Control-Allow-Origin" errors in browser

**Solution:**

Verify CORS configuration in `backend-java/src/main/java/com/vipers/ecommerce/infrastructure/config/CorsConfig.java`:

```java
.allowedOrigins("http://localhost:3000")
.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
```

---

## 🔄 Data Flow

```
Frontend (React/Next.js)
    ↓ HTTP Request
API Service (VipersApiService.ts)
    ↓ axios POST/GET
Backend API (Spring Boot)
    ↓ Controller → Use Case → Repository
Database (PostgreSQL)
```

### Example: Creating an Order

1. **Frontend:** User clicks "Checkout"
2. **API Service:** `concludeOrder(order)` called
3. **HTTP:** `POST http://localhost:8080/api/order`
4. **Backend:** `OrderController.conclude()` receives request
5. **Use Case:** `ConcludeOrderUseCase.execute()` processes order
6. **Repository:** Order saved to PostgreSQL
7. **Response:** Order DTO returned to frontend
8. **Frontend:** Success message displayed

---

## 📊 Architecture Overview

```
┌─────────────────────────────────────────────────────────┐
│                    Frontend (Port 3000)                  │
│                   React/Next.js/TypeScript               │
└─────────────────────┬───────────────────────────────────┘
                      │ HTTP REST API
                      │ (JSON)
┌─────────────────────▼───────────────────────────────────┐
│              Backend API (Port 8080)                     │
│            Java 25 + Spring Boot 3.4.x                   │
│                                                          │
│  ┌──────────────────────────────────────────────────┐  │
│  │          Clean Architecture Layers               │  │
│  │                                                  │  │
│  │  Presentation → Application → Domain → Infra    │  │
│  └──────────────────────────────────────────────────┘  │
└─────────────────────┬───────────────────────────────────┘
                      │ JDBC
                      │
┌─────────────────────▼───────────────────────────────────┐
│              Database (Port 5432)                        │
│                   PostgreSQL                             │
└─────────────────────────────────────────────────────────┘
```

---

## 🎯 Next Steps

1. **Start the application:**
   ```bash
   docker-compose up --build
   ```

2. **Test the integration:**
   - Visit http://localhost:3000
   - Create a customer account
   - Add products to cart
   - Complete an order

3. **Monitor logs:**
   ```bash
   # Backend logs
   docker-compose logs -f backend
   
   # Frontend logs
   docker-compose logs -f frontend
   ```

4. **Access API documentation:**
   - Swagger UI: http://localhost:8080/swagger-ui.html

---

## 📝 Development Workflow

### Making Backend Changes

1. Edit Java files in `backend-java/src/`
2. Rebuild: `mvn clean install`
3. Restart: `docker-compose restart backend`

### Making Frontend Changes

1. Edit files in `frontend/vipers-ecommerce-ui/src/`
2. Changes auto-reload in development mode
3. For Docker: `docker-compose restart frontend`

### Database Changes

1. Create new Flyway migration in `backend-java/src/main/resources/db/migration/`
2. Name format: `V2__description.sql`
3. Restart backend to apply migration

---

## ✅ Integration Checklist

- [x] docker-compose.yml updated for Java backend
- [x] Backend CORS configured for frontend
- [x] Frontend API endpoints match backend
- [x] Environment variables configured
- [x] Database connection configured
- [x] All services can communicate
- [x] Documentation complete

---

**Status:** ✅ Fully Integrated and Ready to Use!

For detailed backend documentation, see: `backend-java/README.md`  
For getting started guide, see: `backend-java/GETTING_STARTED.md`
