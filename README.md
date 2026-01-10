🔐 AuthApp Backend (Spring Boot + Spring Security + JWT)

This repository contains the backend API for an educational authentication application built with Spring Boot, Spring Security, and JWT (JSON Web Tokens).

It is designed to help learners understand how authentication works behind the scenes when an Android app communicates with a secured Spring Boot API.

⚠️ This project is for educational purposes only.
It focuses on clarity and learning, not production hardening.

🎯 What This Backend Teaches

This backend demonstrates:

Spring Boot REST API fundamentals

User authentication with Spring Security

Stateless authentication using JWT

Login and signup endpoints

Securing API endpoints

Connecting to H2 (dev) and PostgreSQL (prod-like)

Clean separation of security concerns

🧱 Tech Stack

Java 21

Spring Boot 3.5.x

Spring Security

Spring Data JPA

JWT (jjwt 0.11.5)

H2 Database (development)

PostgreSQL (runtime / production-style)

Maven

📦 Key Dependencies Explained
Core Spring Dependencies

spring-boot-starter-web
→ REST API support

spring-boot-starter-security
→ Authentication & authorization

spring-boot-starter-data-jpa
→ Database access via JPA/Hibernate

JWT (Authentication Tokens)

jjwt-api

jjwt-impl

jjwt-jackson

These are used to:

Generate JWT tokens on login

Validate tokens on protected requests

Extract user information from tokens

Database

H2 (in-memory, development/testing)

PostgreSQL (runtime, production-like setup)

🔐 Authentication Flow (Step-by-Step)

This backend follows a JWT-based stateless authentication flow:

User sends credentials (email, password) to /auth/login

Spring Security authenticates the user

Backend generates a JWT token

Token is returned to the client

Client sends token in Authorization: Bearer <token>

JWT filter validates token on each request

Protected endpoints are accessible only with a valid token

📡 API Endpoints (Example)
Method	Endpoint	Description	Auth Required
POST	/auth/register	Register a new user	❌ No
POST	/auth/login	Authenticate user	❌ No
GET	/api/hello	Test secured endpoint	✅ Yes

Endpoint names may vary depending on implementation.

⚙️ Configuration
Database Configuration

You can switch between H2 and PostgreSQL using application.properties.

Example (H2):

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect


Example (PostgreSQL):

spring.datasource.url=jdbc:postgresql://localhost:5432/authdb
spring.datasource.username=postgres
spring.datasource.password=postgres

🚀 Running the Backend

Clone the repository

Open in IntelliJ / IDE of choice

Make sure Java 21 is installed

Run:

mvn spring-boot:run


The API will start on:

http://localhost:8080

🔗 Frontend Integration

This backend is consumed by an Android (Java) frontend app located in a separate repository.

The Android app:

Sends login/signup requests

Receives JWT tokens

Uses tokens to call secured endpoints

⚠️ Important Notes (For Learners)

JWT secrets are simplified

Error handling is minimal

No refresh tokens (for simplicity)

No OAuth2 / social login

No advanced role-based access control

These are intentional, to keep the learning curve smooth.

👨‍🏫 Who This Project Is For

This backend is ideal if you are learning:

Spring Boot fundamentals

Spring Security basics

JWT authentication

REST API security

Android ↔ Backend communication

📚 Next Learning Steps

After understanding this project, you should explore:

Refresh tokens

Role-based authorization

OAuth2 / OpenID Connect

Rate limiting

CSRF & CORS configurations

Production security hardening
