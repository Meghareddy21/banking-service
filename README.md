# Banking System Simulator – Microservices Architecture  
### Virtusa Practice Project – Phase 2  
### **Technologies:** Spring Boot, Spring Cloud, Eureka, API Gateway, OpenFeign, Resilience4j, MongoDB, Docker, Docker Compose

---

## 📌 Overview
This project is a **Microservices-based Banking System** refactored from a monolithic architecture.  
The system simulates real-world banking operations such as:

- Creating accounts  
- Deposits  
- Withdrawals  
- Transfers  
- Sending notifications  
- Recording all transactions  

Each microservice is independently deployable and communicates via REST APIs.  
The application uses **Spring Cloud Netflix Eureka** for service discovery and **Spring Cloud Gateway** for routing.

---

# 📘 Architecture Diagram  
![Architecture](architecture/architecture-diagram.png)


### Microservices Included:
| Service | Description | Port | Database |
|--------|-------------|-------|----------|
| **Eureka Server** | Service registry for all microservices | 8761 | — |
| **API Gateway** | Routes all incoming requests to specific services | 8080 | — |
| **Account Service** | Creates accounts and updates balances | 8081 | MongoDB (accounts_db) |
| **Transaction Service** | Handles deposits, withdrawals, transfers | 8082 | MongoDB (transactions_db) |
| **Notification Service** | Logs/sends transaction notifications | 8083 | — |

---

## 🔧 Technology Stack
- **Java 17**
- **Spring Boot 3.2**
- **Spring Cloud Netflix (Eureka, Gateway)**
- **Spring Data MongoDB**
- **OpenFeign** (inter-service communication)
- **Resilience4j** (Circuit Breaker)
- **Docker & Docker Compose**
- **Postman** for testing

---

## 🚀 How to Run the Application (Docker)

### **1. Build all microservices**
Navigate into each service and run:

```
mvnw.cmd clean package -DskipTests
```

### **2. Start all containers**

```
docker-compose up --build
```

### **3. Access the Eureka Dashboard**

👉 http://localhost:8761

You should see:

- ACCOUNT-SERVICE  
- TRANSACTION-SERVICE  
- NOTIFICATION-SERVICE  
- API-GATEWAY  

All marked as **UP(1)**.

---

## 📚 API Endpoints

### ✔ **Account Service**
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/accounts` | Create new account |
| GET | `/api/accounts/{accNumber}` | Get account details |
| PUT | `/api/accounts/{accNumber}/balance` | Update balance (used by Transaction service) |
| PUT | `/api/accounts/{accNumber}/status` | Activate / Deactivate account |

---

### ✔ **Transaction Service**
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/transactions/deposit` | Add funds |
| POST | `/api/transactions/withdraw` | Withdraw funds |
| POST | `/api/transactions/transfer` | Transfer between accounts |
| GET | `/api/transactions/account/{accNumber}` | Get all transactions for an account |

---

### ✔ **Notification Service**
| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/notifications/send` | Send / Log notification |

---

## 🧪 Postman Testing Flow

### 1️⃣ Create Accounts
```
POST http://localhost:8080/api/accounts
{
  "accountNumber": "A100",
  "holderName": "John",
  "balance": 1000
}
```

```
POST http://localhost:8080/api/accounts
{
  "accountNumber": "A200",
  "holderName": "Mary",
  "balance": 500
}
```

### 2️⃣ Deposit
```
POST http://localhost:8080/api/transactions/deposit
{
  "accountNumber": "A100",
  "amount": 300
}
```

### 3️⃣ Withdraw
```
POST http://localhost:8080/api/transactions/withdraw
{
  "accountNumber": "A100",
  "amount": 100
}
```

### 4️⃣ Transfer
```
POST http://localhost:8080/api/transactions/transfer
{
  "sourceAccount": "A100",
  "destinationAccount": "A200",
  "amount": 400
}
```

---

## 📦 Docker Compose Structure

```
version: '3.8'
services:
  mongo:
  eureka-server:
  account-service:
  transaction-service:
  notification-service:
  api-gateway:
```

All services communicate internally using:

```
http://<service-name>:<port>
```

---

## 🔐 Fault Tolerance (Resilience4j)

- Circuit breaker added to all Feign calls  
- Fallback method logs failed transactions  
- Ensures system stability during service outages  

---

## 🗂️ Project Directory Structure

```
Banking-Services/
│
├── account-service/
├── transaction-service/
├── notification-service/
├── api-gateway/
├── eureka-server/
└── docker-compose.yml
```

---

## 📝 Conclusion

This Microservices Banking System demonstrates:

✔ Distributed service architecture  
✔ Service discovery  
✔ API gateway routing  
✔ Inter-service communication with Feign  
✔ Fault tolerance  
✔ Independent MongoDB per service  
✔ Dockerized deployment  

All requirements of **Virtusa Phase-2 Microservices Project** are successfully implemented.

---

## 👤 Author
**SivaMeghana** 
Microservices & Spring Boot Developer  
Virtusa Phase Project Submission  
