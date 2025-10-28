# 🛍️ Vipers E-Commerce

This repository contains the **full implementation** of a Fullstack E-Commerce application — including a modern API with **Java 25 + Spring Boot**, a clean React-based UI, and a fully containerized PostgreSQL database.

> **🆕 New Backend Implementation:** This project now features a **Java 25 + Spring Boot** backend built with **Clean Architecture** principles, leveraging modern Java features like Records, Sealed Classes, Virtual Threads, and Pattern Matching.

---

## 🛠 Tech Stack

| Layer           | Technology                                                            |
| --------------- | --------------------------------------------------------------------- |
| **Database**    | 🐘 PostgreSQL LTS (via Docker)                                        |
| **Backend API** | ☕ Java 25 + Spring Boot 3.4.x (Clean Architecture)                  |
| **Frontend**    | ⚡ Next.js 15 with React 19                                           |
| **UI**          | 🎨 Tailwind Plus (UI blocks) (https://tailwindcss.com/plus/ui-blocks) |
| **Container**   | 🐳 Docker (via Docker Compose)                                        |

### Modern Java 25 Features Used
- 📦 **Records** - Immutable data carriers
- 🔒 **Sealed Classes** - Controlled inheritance
- 🎯 **Pattern Matching** - Enhanced switch expressions
- 📝 **Text Blocks** - Readable multi-line strings
- 🚀 **Virtual Threads** - Lightweight concurrency

---

## 🚀 Quick Start (Recommended)

### **📦 Requirements**

- [🐳 Docker Desktop](https://www.docker.com/get-started) - Required for containerized deployment

### **1️⃣ Start Everything with One Command**

#### **Windows (PowerShell):**
```powershell
.\start-all.ps1
```

#### **macOS/Linux:**
```bash
chmod +x start-all.sh
./start-all.sh
```

#### **Or manually:**
```bash
docker-compose up --build
```

This will start:
- 🐘 **PostgreSQL** database on port 5432
- ☕ **Java Backend** API on port 8080
- ⚡ **Frontend** UI on port 3000

### **2️⃣ Access the Application**

- **Frontend:** http://localhost:3000
- **Backend API:** http://localhost:8080/api
- **Swagger UI:** http://localhost:8080/swagger-ui.html

### **3️⃣ Stopping the Application**

```bash
docker-compose down
```

---

## 📚 Documentation

- **[Integration Guide](INTEGRATION_GUIDE.md)** - Complete integration documentation
- **[Backend README](backend-java/README.md)** - Java backend documentation
- **[Getting Started Guide](backend-java/GETTING_STARTED.md)** - Detailed setup instructions
- **[Implementation Status](backend-java/IMPLEMENTATION_STATUS.md)** - Development progress

## 💻 Local Development Mode

For developers who want to run services individually for development.

### **📦 Requirements**

- [☕ JDK 25](https://jdk.java.net/25/) - Java Development Kit
- [📦 Maven 3.9+](https://maven.apache.org/download.cgi) - Build tool
- [🟢 Node.js 22](https://nodejs.org/en) - Frontend runtime
- [🐳 Docker](https://www.docker.com/get-started) - For PostgreSQL

### **1️⃣ Start PostgreSQL**

```bash
docker run -d \
  --name vipers_postgres \
  -e POSTGRES_USER=vipers \
  -e POSTGRES_PASSWORD=vipers123 \
  -e POSTGRES_DB=vipersdb \
  -p 5432:5432 \
  postgres:latest
```

### **2️⃣ Start Java Backend**

```bash
cd backend-java
mvn spring-boot:run
```

**Backend will be available at:** http://localhost:8080

### **3️⃣ Start Frontend**

```bash
cd frontend/vipers-ecommerce-ui
npm install
npm run dev
```

**Frontend will be available at:** http://localhost:3000

### **4️⃣ Build & Test**

#### **Build Backend:**
```bash
cd backend-java
mvn clean install
```

#### **Run Backend Tests:**
```bash
mvn test
```

#### **Build Frontend:**
```bash
cd frontend/vipers-ecommerce-ui
npm run build
```

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────┐
│              Frontend (Next.js/React)               │
│                   Port 3000                         │
└───────────────────┬─────────────────────────────────┘
                    │ REST API (JSON)
┌───────────────────▼─────────────────────────────────┐
│         Java 25 + Spring Boot Backend               │
│              Clean Architecture                     │
│  Presentation → Application → Domain → Infra        │
│                   Port 8080                         │
└───────────────────┬─────────────────────────────────┘
                    │ JDBC
┌───────────────────▼─────────────────────────────────┐
│              PostgreSQL Database                    │
│                   Port 5432                         │
└─────────────────────────────────────────────────────┘
```

---

## 📌 API Endpoints

### Customer Management
- `POST /api/customer` - Create customer
- `GET /api/customer/{id}` - Get customer by ID
- `GET /api/customer` - List all customers
- `POST /api/customer/login` - Login or register

### Order Management
- `POST /api/order` - Create order
- `GET /api/order/customer/{id}` - Get customer orders

📖 **Full API Documentation:** http://localhost:8080/swagger-ui.html
