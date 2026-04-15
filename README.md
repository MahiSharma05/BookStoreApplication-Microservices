# 📚 BookStore Application - Microservices Architecture

A scalable and modular **BookStore Application** built using **Spring Boot Microservices**, following modern backend architecture practices like **Service Discovery, API Gateway, and JWT Authentication**.

---

## 🚀 Project Overview

This project demonstrates how to design and develop a **microservices-based backend system** for an online bookstore. Each service is independent, scalable, and communicates via REST APIs.

---

## 🏗️ Architecture

* **Eureka Server** → Service Registry
* **API Gateway** → Central entry point
* **User Service** → Authentication & user management
* **(Future Scope)** → Book Service, Order Service, Cart Service

---

## 📂 Project Structure

```
BookStoreApplication-Microservices/
│
├── eureka-server/        # Service Registry
├── user-service/         # User Authentication & Management
├── api-gateway/          # Gateway for routing requests
├── README.md
```

---

## ⚙️ Technologies Used

* Java 17+
* Spring Boot
* Spring Cloud (Eureka, Gateway)
* Spring Security + JWT
* MySQL Database
* Maven
* REST APIs

---

## 🔧 Microservices Details

### 🧩 Eureka Server

* Registers all microservices
* Enables service discovery

📍 Default URL:

```
http://localhost:8761
```

---

### 👤 User Service

* User Registration & Login
* JWT Token Generation
* OAuth2 Login (Google - optional)

📍 Runs on:

```
http://localhost:8081
```

---

### 🌐 API Gateway

* Routes all incoming requests
* Applies JWT Authentication Filter

📍 Runs on:

```
http://localhost:8080
```

---

## 🔐 Authentication Flow

1. User logs in via `/auth/login`
2. Receives JWT Token
3. Token is passed in headers:


---

## 🔄 Future Enhancements

* 📚 Book Service (CRUD operations)
* 🛒 Cart Service
* 📦 Order Service
* 💳 Payment Integration
* 📊 Admin Dashboard
* 🐳 Docker Deployment
* ☁️ Cloud Deployment (AWS)

---

## 🧠 Learning Outcomes

* Microservices architecture design
* Service communication
* API Gateway & Routing
* JWT Authentication
* Spring Cloud ecosystem

---


