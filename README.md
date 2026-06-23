# Horizon Campus Student Management System

## Overview

Horizon Campus Student Management System is a desktop application developed using Java and MySQL. The system allows administrators to manage student records, courses, attendance, marks, and user accounts efficiently.

## Features

- Student Registration
- Student Profile Management
- Course Management
- Attendance Management
- Marks Management
- User Login and Sign Up
- MySQL Database Integration

## Technologies Used

- Java
- Java Swing
- MySQL
- JDBC
- NetBeans IDE

## Project Structure

```
src/
├── Code/
├── INF/
└── horizoncampussms/
```

## Database Setup

1. Open XAMPP and start MySQL.
2. Create a database:

```sql
CREATE DATABASE horizoncampus_db;
```

3. Import the provided:

```text
database.sql
```

file into MySQL.

## Configuration

Update database settings in:

```java
DBconnection.java
```

```java
String SUrl = "Jdbc:MySQL://localhost:3306/horizoncampus_db";
String SUser = "root";
String SPass = "";
```

according to your environment.

## How to Run

1. Open the project in NetBeans.
2. Add MySQL JDBC Driver.
3. Import database.sql.
4. Build and Run the project.

## Screenshots

Add screenshots here.

### Login Page

![Login](screenshots/login.png)

### Dashboard

![Dashboard](screenshots/dashboard.png)

## Author

Akidu Dehan

## License

This project is developed for educational purposes.