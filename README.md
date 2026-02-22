Bank Web Suite

Microservices-Based Bank Management System

A full-stack banking platform built using Spring Boot, React, and MySQL, designed with modern microservices architecture, secure JWT authentication, role-based access control, and concurrency-safe financial operations.

📌 Project Overview

Bank Web Suite simulates a real-world digital banking system where users can:

Register & login securely

Complete KYC verification

Open and manage accounts

Apply for loans & track EMI schedules

Perform deposits, withdrawals, and transfers

View transaction history

Access admin approval workflows

The system is structured as independent microservices communicating through an API Gateway and registered via Service Discovery.

🏗 Architecture Overview
React Frontend (bank-ui)
        │
        ▼
API Gateway
        │
        ▼
 ┌─────────────────────────────┐
 │  Auth & Account Service     │
 │  Loan Service               │
 │  Transaction Service        │
 │  KYC Verification Service   │
 │  Discovery Service (Eureka) │
 └─────────────────────────────┘
        │
        ▼
      MySQL
🧩 Microservices Breakdown
Service	Description
api-gateway	Central entry point & request routing
auth-account	User authentication & account management
loan-service	Loan processing & EMI schedule management
transaction-service	Deposit, withdraw, transfer, statement handling
kyc_valid	Aadhaar OTP verification service
discovery-service	Service registry using Eureka
bank-ui	React frontend application
🔐 Security Implementation

JWT-based authentication

Role-based access control (Admin / Customer)

Custom JWT authentication filters

Secure REST APIs

Protected frontend routes

Concurrency-safe transaction handling

Global exception handling

⚙️ Tech Stack
Backend

Java 17

Spring Boot

Spring Security

Spring Data JPA

JWT

Eureka (Service Discovery)

Maven

Frontend

React

React Router

Axios

Role-based protected routes

Modular component architecture

Database

MySQL

💳 Core Functionalities
👤 User & Account

User registration & login

Role-based access

Account approval system

Profile management

🧾 KYC Module

Aadhaar OTP verification

Admin review workflow

💰 Transactions

Deposit

Withdraw

Fund transfer

Transaction history

Statement generation

🏦 Loan Management

Loan application

Admin approval/rejection

EMI schedule generation

EMI payment tracking

🚀 How to Run the Project
1️⃣ Start Backend Services

Make sure MySQL is running and configured in application.properties.

For each microservice:

mvn spring-boot:run

Start in this order:

discovery-service

api-gateway

other services

2️⃣ Start Frontend
cd bank-ui
npm install
npm start

Frontend runs on:

http://localhost:3000
📈 Design Highlights

Clean layered architecture
Controller → Service → Repository

DTO mapping for request/response isolation

Centralized exception handling

RESTful API structure

Microservices modular separation

Scalable and maintainable project layout

🎯 Key Learning Outcomes

Designing microservices architecture

Implementing secure JWT authentication

Inter-service communication

Role-based access management

Handling concurrency in financial operations

Full-stack integration

👨‍💻 Author

Soham Ajmera
GitHub: https://github.com/Soham24aj

⭐ Future Enhancements

Docker & Docker Compose integration

CI/CD pipeline setup

Swagger/OpenAPI documentation

Cloud deployment (AWS / Azure)
