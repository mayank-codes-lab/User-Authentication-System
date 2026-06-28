# 🔐 User Authentication System

A console-based **User Authentication System** developed using **Java, JDBC, MySQL, and BCrypt**. This project demonstrates secure user registration and login by storing encrypted passwords in a MySQL database and authenticating users using BCrypt password verification.

The project follows the **DAO (Data Access Object) Design Pattern** to separate database operations from business logic and provides a clean, modular project structure.

---

# 📌 Project Overview

The User Authentication System allows users to create an account, securely store their personal information, and log in using their email and password.

Instead of storing passwords in plain text, the application encrypts passwords using the BCrypt hashing algorithm before saving them to the database. During login, the entered password is verified against the stored BCrypt hash, following secure authentication practices.

This project demonstrates the fundamentals of backend development, secure password handling, JDBC programming, and relational database integration.

---

# ✨ Features

* User Registration
* Secure Password Hashing using BCrypt
* User Login Authentication
* Profile Information Retrieval
* MySQL Database Integration
* JDBC Connectivity
* PreparedStatement to prevent SQL Injection
* DAO Pattern Implementation
* Object-Oriented Design
* Console-Based User Interface

---

# 🛠️ Tech Stack

* Java
* JDBC
* MySQL
* BCrypt (jBCrypt)
* Object-Oriented Programming

---

# 📂 Project Structure

```text
User_Authentication/
│
├── dao/
│   └── UserDAO.java
│
├── model/
│   └── User.java
│
├── util/
│   └── DBConnection.java
│
├── main/
│   └── MainApp.java
│
└── README.md
```

---

# 🗄️ Database

Database: **MySQL**

Table:

```
user_auth
```

The application stores user details such as:

* Name
* Father's Name
* Address
* National ID
* Gender
* Age
* Nationality
* Course
* Email
* Encrypted Password (BCrypt Hash)

---

# 🔒 Security Features

* Passwords are never stored in plain text.
* BCrypt hashing is used before saving passwords.
* Password verification is performed using BCrypt.
* PreparedStatement is used to reduce SQL Injection risks.

---

# ⚙️ How It Works

### Registration

1. User enters personal details.
2. Password is encrypted using BCrypt.
3. User information is stored in the MySQL database.

### Login

1. User enters email and password.
2. System retrieves the stored BCrypt hash.
3. BCrypt verifies the entered password.
4. If authentication succeeds, the user's profile is displayed.

---

# ▶️ How to Run

1. Clone this repository.
2. Create the MySQL database.
3. Create the `user_auth` table.
4. Update database credentials in `DBConnection.java`.
5. Add the MySQL JDBC Driver and jBCrypt library.
6. Compile and run `MainApp.java`.

---

# 📚 Java Concepts Demonstrated

* Classes & Objects
* Encapsulation
* DAO Pattern
* JDBC API
* PreparedStatement
* ResultSet
* Exception Handling
* Password Hashing
* Database Connectivity
* Object-Oriented Programming

---

# 🚀 Future Enhancements

* Email Validation
* Duplicate Email Checking
* Forgot Password Module
* Password Reset
* OTP Verification
* Role-Based Authentication
* Admin Dashboard
* Logging Framework
* Configuration File Support
* Input Validation
* JUnit Test Cases
* Spring Boot Migration
* REST API Implementation
* JWT Authentication

---

# 🎯 Learning Outcomes

This project helped strengthen my understanding of:

* Java Backend Development
* JDBC Programming
* MySQL Integration
* Secure Password Storage
* Authentication Workflow
* DAO Design Pattern
* Clean Code Organization

---

# 👨‍💻 Author

**Mayank Kumar**

Java Developer

---

# 📄 License

This project is created for learning and educational purposes.
