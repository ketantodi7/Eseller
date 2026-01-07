# 🎯 Eseller – E-Commerce Web Application  
*(Angular + Spring Boot Microservices + MySQL + MongoDB)*

## 📘 Overview
**Eseller** is a **full-stack E-Commerce web application** developed using **Angular** for the frontend and **Spring Boot–based Microservices architecture** for the backend.  
The system uses **MySQL** and **MongoDB** as databases to efficiently manage structured and unstructured data.

The application supports **role-based access**, allowing different dashboards and features for:
- **Admin**
- **User (Customer)**

Each backend service runs independently, ensuring **scalability, modularity, and maintainability**.

---

## 🧩 Features

### 👨‍💼 Admin Panel
- Manage products (Add / Update / Delete)
- Manage orders
- Secure admin login

> **Default Admin Credentials**  

> 📧 **Email:** `admin123@gmail.com`  

> 👤 **Username** `admin123`

> 🔐 **Password:** `admin@pass`  

> ⚠️ Admin registration is restricted — only authorized admins can access the admin dashboard.

---

### 👤 User Panel
- User registration and login
- Browse products
- View product details
- Add products to cart
- Place orders
- Update user profile information

---

## 🏗️ Architecture

### 🔹 Frontend
- Angular
- REST API integration
- Responsive UI
- Component-based architecture

### 🔹 Backend (Microservices)
Each module is developed as an **independent Spring Boot service**, such as:
- Profile Service
- Product Service
- Order Service
- Cart Service

### 🔹 Databases
- **MySQL** – User data
- **MongoDB** – Product catalog, flexible data storage, orders, cart

---

## ⚙️ Installation & Setup

### 🧠 Prerequisites
Ensure the following are installed:
- Node.js & npm
- Angular CLI
- Java JDK 17+
- Spring Boot
- MySQL Server
- MongoDB
- IDE: IntelliJ IDEA / Eclipse / VS Code

---

# 🚀 Steps to Run the Project

## 🔹 Backend (Spring Boot Microservices)

#### 1. Download or clone the repository

#### 2. Open the project in your preferred IDE.

#### 3. 🔧 Update Database Configurations

In **`application.properties`** or **`application.yml`**, update the following:

```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.data.mongodb.uri=mongodb://localhost:27017/eseller
```

#### 4. Start each backend service one by one
```bash
Eg - (C:\Users\<your-username>\Desktop\<your-folder-name>\ECommerce_Spring\backend\EurekaNamingServer\EurekaNamingServer>)

# Use this command in each Microservices
./mvnw spring-boot:run

or 

use the run button in your IDE
```

- ✔️ Databases and tables are auto-created using JPA/Hibernate at runtime.

- 📂 MongoDB collections and database are automatically created on first write operation.

## 🔹 Frontend (Angular)

#### 1. Navigate to frontend folder:
```bash
cd frontend
cd infiniti-app
```

#### 2. 🔧 Install dependencies:
```bash
npm install
```

#### 3. Start Angular server:
```bash
ng serve --open
```

#### 4. Open browser:
```bash
http://localhost:4200
```

- Admin Login: admin@gmail.com / admin

- User Login: Create a new account through the user registration page

# 🔐 Security Features

- Role-based authentication

- Secure REST APIs

- Input validation

- Session / Token-based authentication (if implemented)


# 📌 Technologies Used
## Frontend

- Angular

- TypeScript

- HTML5

- CSS3


## Backend

- Spring Boot

- Spring Data JPA

- Spring Web

- REST APIs

- Hibernate

## Databases

- MySQL

- MongoDB

# 🛠️ Troubleshoot

1. 🔹 **Issue 1: UnsupportedClassVersionError**

Example:
```bash
class file version 69.0, this version of the Java Runtime only recognizes up to 65.0

```
**Fix:**
```bash
# Go to the root folder of the Microservices (Do this for All Microservices)
Eg - PS C:\Users\<your-username>\Desktop\<your-folder-name>\ECommerce_Spring\backend\EurekaNamingServer\EurekaNamingServer>           

# Clean old compiled classes
./mvnw clean

# Rebuild using Java 21
./mvnw package

# Now Run
./mvnw spring-boot:run
(or using the run Button in your IDE) 


```

