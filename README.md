# 🛍️ Vipers E-Commerce

This repository contains the **full implementation** a Fullstack Developer Challenge — including a modern API, a clean React-based UI, and a fully containerized PostgreSQL database.

---

## 🛠 Tech Stack

| Layer           | Technology                                                            |
| --------------- | --------------------------------------------------------------------- |
| **Database**    | 🐘 PostgreSQL LTS (via Docker)                                        |
| **Backend API** | ⚙️ Kotlin + Spring Boot (Clean Architecture) & ASP.NET Core (.NET 9)    |
| **Frontend**    | ⚡ Next.js 15 with React 19                                           |
| **UI**          | 🎨 Tailwind Plus (UI blocks) (https://tailwindcss.com/plus/ui-blocks) |
| **Container**   | 🐳 Docker (via Docker Compose)                                        |

---

## 🚀 Getting Started - Container mode

### **📦 Requirements**

#### **You must have the following installed:**

- [🐳 Docker (and docker-compose) ↗](https://www.docker.com/get-started)

#### ** 1️⃣ Run the containers**

#### **From the root folder:**

```bash
docker compose up --build
```

###### or

```bash
docker compose up
```

### 2️⃣ Stopping the Container (when you finish to use the application)

```bash
docker compose down
```

## 🚀 Getting Started - Local Mode (For developers, enthusiasts and curious people)

### **📦 Requirements**

#### **You must have the following installed:**

###### **Obs.: by default, github does not open links in a new tab. So, click with the right mouse button on the links below to open them in a new tab.**

- [🐳 Docker (and docker-compose) ↗](https://www.docker.com/get-started)
- [.NET 9 SDK ↗](https://dotnet.microsoft.com/en-us/download/dotnet/9.0)
- [🟢 Node.js 22 ↗](https://nodejs.org/en)

---

### **1️⃣ Backend Setup**

#### **Start the Database**

```bash
cd backend
```

```bash
docker compose up
```

#### **Run the Kotlin API (alternative backend)**

```bash
cd backend
```

```bash
./gradlew bootRun
```

Swagger UI: <http://localhost:8080/swagger-ui>

#### **Run the API (in a new terminal)**

```bash
cd backend/VipersECommerceApi
```

```bash
dotnet watch run
```

### **2️⃣ Frontend Setup**

```bash
cd frontend/vipers-ecommerce-ui
```

```bash
npm install
```

###### or

```bash
pnpm install
```

#### **Run Development Server**

```bash
npm run dev --watch
```

### 3️⃣ Running Backend Unit Tests

#### **.NET API tests:**

```bash
dotnet test backend/tests/VipersECommerceApi.UnitTests/VipersECommerceApi.UnitTests.csproj
```

#### **Kotlin API tests:**

```bash
cd backend
./gradlew test
```

### 4️⃣ Stopping the Database (when you finish to use it)

```bash
docker compose down
```

### 📌 Useful Info

- Kotlin Backend API: http://localhost:8080/api (Spring Boot)
- .NET Backend API: https://localhost:8080/api (check launchSettings.json for ports)

- Frontend UI: http://localhost:3000

- Make sure Docker is running before starting the backend.
