# ⚡ Quick Reference Card

## 🚀 Start Commands

```bash
# Start everything (Recommended)
docker-compose up --build

# Or use convenience scripts:
.\start-all.ps1     # Windows
./start-all.sh      # Linux/macOS
```

## 🌐 Access URLs

| Service | URL |
|---------|-----|
| Frontend | http://localhost:3000 |
| Backend API | http://localhost:8080/api |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| PostgreSQL | localhost:5432 |

## 📡 API Endpoints

### Customer
- `POST /api/customer/login` - Login/Register
- `GET /api/customer/{id}` - Get customer
- `GET /api/customer` - List all

### Order  
- `POST /api/order` - Create order
- `GET /api/order/customer/{id}` - Get orders

## 🛑 Stop Commands

```bash
docker-compose down
```

## 🧪 Quick Tests

```bash
# Test backend
curl http://localhost:8080/api/customer

# View logs
docker-compose logs -f backend
```

## 📚 Documentation

- [INTEGRATION_COMPLETE.md](INTEGRATION_COMPLETE.md) - Integration summary
- [INTEGRATION_GUIDE.md](INTEGRATION_GUIDE.md) - Full guide
- [backend-java/README.md](backend-java/README.md) - Backend docs
- [backend-java/GETTING_STARTED.md](backend-java/GETTING_STARTED.md) - Setup

## 🔧 Local Development

```bash
# Backend only
cd backend-java && mvn spring-boot:run

# Frontend only  
cd frontend/vipers-ecommerce-ui && npm run dev

# Database only
docker run -d -p 5432:5432 \
  -e POSTGRES_USER=vipers \
  -e POSTGRES_PASSWORD=vipers123 \
  -e POSTGRES_DB=vipersdb \
  postgres:latest
```

## 🐛 Common Issues

| Problem | Solution |
|---------|----------|
| Port 8080 in use | `netstat -ano \| findstr :8080` then kill process |
| Cannot connect | Check backend: `docker ps` |
| CORS errors | Verify CORS config allows localhost:3000 |
| DB error | Check PostgreSQL: `docker ps \| grep postgres` |

## ⚙️ Environment Variables

**Frontend (.env.local):**
```env
NEXT_PUBLIC_VIPERS_API_BASE_URL=http://localhost:8080/api
```

**Backend (application.yml):**
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/vipersdb
    username: vipers
    password: vipers123
```

## 🔑 Default Credentials

- **DB User:** vipers
- **DB Password:** vipers123
- **DB Name:** vipersdb

---

**That's it! You're ready to go! 🎉**
