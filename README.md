# Complaint Management System

## 📌 Project Overview

The Complaint Management System is a full-stack web application designed to simplify the process of submitting, managing, and tracking complaints.

Users can register, log in, submit complaints, and track their complaint status. Administrators can view submitted complaints and manage them by updating their status.

The application is developed using React for the frontend, Spring Boot for the backend, and MySQL for database management.

## 🚀 Technologies Used

### Frontend

- React.js
- JavaScript
- HTML5
- CSS3
- Axios
- React Router

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security (if configured)
- REST APIs
- Maven

### Database

- MySQL 8

## ✨ Features

### User Module

- User Registration
- User Login
- Submit Complaints
- View Submitted Complaints
- Track Complaint Status

### Admin Module

- Admin Login
- View All Complaints
- Manage Complaints
- Update Complaint Status

## 📂 Project Structure

```text
ComplaintManagement/
│
├── complaint-frontend/
│   ├── public/
│   ├── src/
│   ├── package.json
│   └── ...
│
├── complaint-management/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
└── database/
    └── complaint_db.sql
```

## ⚙️ Installation and Setup

### 1. Clone the Repository

git clone https://github.com/shitalpawar-it/complaint-management-system.git


### 2. Backend Setup

Navigate to the backend folder:


cd complaint-management-system/complaint-management


Configure your MySQL database credentials and JWT secret using environment variables.

Run the Spring Boot application:


mvn spring-boot:run


Backend runs at:


http://localhost:8080


### 3. Frontend Setup

Open another terminal and navigate to the frontend folder:


cd complaint-management-system/complaint-frontend


Install dependencies:


npm install


Start the React application:


npm run dev


Frontend runs at:


http://localhost:5173


## 🗄️ Database Configuration

- Database: MySQL
- Database Name: complaint_db

Import the SQL file from the `database` folder into MySQL Workbench and configure the database connection before running the backend.

## 🔐 Security

- Passwords are stored using password hashing .
- Sensitive credentials are maintained outside the public repository.

## 👩‍💻 Developer

**Shital Motiram Pawar**

B.E. Information Technology

## 📄 License

This project is developed for educational and learning purposes.
