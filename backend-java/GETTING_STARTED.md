# 🚀 Getting Started with Java 25 Backend

This guide will help you get the Java 25 + Spring Boot backend up and running.

## ✅ Prerequisites Checklist

Before starting, ensure you have:

- [ ] **JDK 25** installed ([Download here](https://jdk.java.net/25/))
- [ ] **Maven 3.9+** installed
- [ ] **PostgreSQL 14+** running
- [ ] **Git** for version control
- [ ] IDE with Java 25 support (IntelliJ IDEA, Eclipse, VS Code)

## 🔧 Step-by-Step Setup

### 1. Verify Java Installation

```bash
java -version
# Should show: java version "25" or higher

mvn -version
# Should show: Apache Maven 3.9.x or higher
```

### 2. Set up PostgreSQL Database

```bash
# Create database
createdb vipersdb

# Or using psql:
psql -U postgres
CREATE DATABASE vipersdb;
\q
```

### 3. Configure Application

Edit `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/vipersdb
    username: your_username
    password: your_password
```

### 4. Build the Project

```bash
cd backend-java
mvn clean install
```

**Expected output:**
- All dependencies downloaded
- Compilation successful
- BUILD SUCCESS

### 5. Run the Application

```bash
mvn spring-boot:run
```

**The application should start on:** `http://localhost:8080`

### 6. Verify Installation

Open your browser and navigate to:

**Swagger UI:**
```
http://localhost:8080/swagger-ui.html
```

**API Docs:**
```
http://localhost:8080/v3/api-docs
```

**Health Check:**
```
curl http://localhost:8080/api/customer
```

## 🧪 Testing the API

### Create a Customer

```bash
curl -X POST http://localhost:8080/api/customer \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","email":"john@example.com"}'
```

### Get All Customers

```bash
curl http://localhost:8080/api/customer
```

### Create an Order

```bash
curl -X POST http://localhost:8080/api/order \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "orderProducts": [
      {
        "product": {
          "title": "Product 1",
          "price": 99.99
        },
        "quantity": 2
      }
    ]
  }'
```

## 🐳 Docker Setup (Alternative)

### Build Docker Image

```bash
docker build -t vipers-ecommerce-java .
```

### Run with Docker

```bash
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/vipersdb \
  -e SPRING_DATASOURCE_USERNAME=your_username \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  vipers-ecommerce-java
```

### Using Docker Compose

From project root:

```bash
docker-compose up
```

This starts:
- PostgreSQL database
- Java backend API  
- Frontend (if configured)

## 🔍 Troubleshooting

### Issue: Java 25 not found

**Solution:**
```bash
# Install JDK 25
# Update JAVA_HOME environment variable
export JAVA_HOME=/path/to/jdk-25
export PATH=$JAVA_HOME/bin:$PATH
```

### Issue: Database connection failed

**Solution:**
1. Verify PostgreSQL is running: `pg_isready`
2. Check credentials in `application.yml`
3. Ensure database `vipersdb` exists

### Issue: Port 8080 already in use

**Solution:**
```bash
# Find process using port 8080
lsof -i :8080  # macOS/Linux
netstat -ano | findstr :8080  # Windows

# Kill the process or change port in application.yml
server:
  port: 8081
```

### Issue: Maven build fails

**Solution:**
```bash
# Clean Maven cache
mvn clean

# Force update dependencies
mvn clean install -U

# Skip tests if needed
mvn clean install -DskipTests
```

### Issue: IDE shows syntax errors

**Cause:** IDE not configured for Java 25

**Solution:**
1. **IntelliJ IDEA:** Settings → Build, Execution, Deployment → Compiler → Java Compiler → Project bytecode version: 25
2. **Eclipse:** Project Properties → Java Compiler → Compiler compliance level: 25
3. **VS Code:** Update `settings.json`:
```json
{
  "java.configuration.runtimes": [
    {
      "name": "JavaSE-25",
      "path": "/path/to/jdk-25"
    }
  ]
}
```

## 📊 Development Workflow

### 1. Make Code Changes

Edit files in `src/main/java/com/vipers/ecommerce/`

### 2. Hot Reload (Spring Boot DevTools)

Add to `pom.xml`:
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-devtools</artifactId>
    <optional>true</optional>
</dependency>
```

### 3. Run Tests

```bash
mvn test
```

### 4. Package Application

```bash
mvn package
java -jar target/ecommerce-1.0.0.jar
```

## 🎯 Next Steps

- [ ] Explore Swagger UI to understand all endpoints
- [ ] Review Clean Architecture structure in codebase
- [ ] Add custom business logic to use cases
- [ ] Implement unit tests
- [ ] Configure production database
- [ ] Set up CI/CD pipeline

## 📚 Additional Resources

- [Spring Boot Reference](https://docs.spring.io/spring-boot/docs/current/reference/html/)
- [Java 25 Features](https://openjdk.org/projects/jdk/25/)
- [Maven Documentation](https://maven.apache.org/guides/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)

## 💡 Tips

1. **Use Profiles:** Switch between `dev`, `docker`, `test` profiles
2. **Check Logs:** Look in console for detailed error messages
3. **Database Migrations:** Flyway runs automatically on startup
4. **API Testing:** Use Postman or Thunder Client for testing

---

**Happy Coding! 🎉**

If you encounter any issues not covered here, check the main README.md or open an issue on GitHub.
