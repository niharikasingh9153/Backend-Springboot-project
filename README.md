# 📬 Simple Feedback API

A basic Spring Boot REST API to collect and view user feedback. Built with Java 17+, Spring Boot 3.x, PostgreSQL, Spring Data JPA, and JUnit.

---

## 🚀 Features

- 📩 Submit feedback (name, email, message)
- 📋 View all feedback
- ✅ Input validation with annotations
- 🧪 Unit test for service layer (JUnit + Mockito)

---

## ⚙️ Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Web + Spring Data JPA
- PostgreSQL
- JUnit 5 + Mockito
- Maven

---


---

## ⚙️ Setup & Configuration

### 1️⃣ Prerequisites

- Java 17 or higher installed
- Maven installed
- PostgreSQL installed and running
- PostgreSQL database created (e.g. `feedback_db`)

---

### Start PostgreSQL

CREATE DATABASE feedback_db;


### 2️⃣ Configure Database

Edit the `src/main/resources/application.properties` file:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/feedback_db
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

---

###🚀 How to Run the Application

Step-by-step:
Open a terminal.
Navigate to the project directory.
Run the following command:

mvn spring-boot:run
The application will start on:
📍 http://localhost:8080


###📌 API Endpoints

1. Submit Feedback
POST /feedback
Submit a feedback entry.
curl -X POST http://localhost:8080/feedback \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Niharika",
    "email": "niharika@example.com",
    "message": "Great course!"
  }'


2. Get All Feedback
GET /feedback
Returns all submitted feedback entries.
(curl http://localhost:8080/feedback



###🧪 Running Tests

To execute unit tests:
mvn test

