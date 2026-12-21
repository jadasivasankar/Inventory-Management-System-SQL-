# Inventory Management System

A Java-based web application to manage inventory items, monitor stock quantities, and maintain item prices using JSP, Servlets, JDBC and MySQL.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Objectives](#objectives)
3. [Key Features](#key-features)
4. [Stock Availability Rules](#stock-availability-rules)
5. [Technology Stack](#technology-stack)
6. [Application Architecture](#application-architecture)
7. [Project Structure](#project-structure)
8. [Database Setup](#database-setup)
9. [Configuration](#configuration)
10. [How to Run](#how-to-run)
11. [Default Admin Login](#default-admin-login)
12. [Main Application URLs](#main-application-urls)
13. [Validation Rules](#validation-rules)
14. [Future Enhancements](#future-enhancements)
15. [Author](#author)

---

## Project Overview

The **Inventory Management System** is a Java-based web application developed to help an organization maintain and monitor its inventory efficiently.

It stores item details such as item name, stock quantity and price in a MySQL database. The application provides an admin dashboard to monitor stock levels and perform inventory operations through a simple web interface.

The application follows a layered MVC-style architecture using JSP, Servlets, JDBC, DAO and Service classes.

## Objectives

- Reduce manual inventory tracking.
- Maintain item details in a centralized database.
- Monitor available, low and out-of-stock items.
- Allow administrators to add, view, update and delete inventory items.
- Provide normal users with read-only inventory access.
- Improve inventory accuracy through input validation.

## Key Features

### Admin Features

- Admin login and logout.
- Dashboard showing total, available, low-stock and out-of-stock items.
- Add new inventory items.
- View and manage inventory records.
- Search items.
- Update item details and quantities.
- Delete unnecessary items.
- Duplicate item-name validation.
- Input validation for item name, quantity and price.

### Normal User Features

- User registration and login.
- View inventory items.
- View item names, quantities, prices and availability.
- Read-only access to inventory information.

## Stock Availability Rules

| Quantity | Status |
|---|---|
| 0 | Out of Stock |
| 1–9 | Low Stock |
| 10 or more | Available |

Availability is calculated from the item's quantity and is not stored as a separate database column.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | JSP, JSTL, HTML, CSS, JavaScript |
| Backend | Java, Servlets |
| Database Connectivity | JDBC |
| Database | MySQL |
| Web Server | Apache Tomcat 9 |
| IDE | Eclipse |
| Architecture | MVC with DAO and Service layers |

## Application Architecture

```text
Browser
   |
JSP Pages (View)
   |
Authentication Filter
   |
Servlets (Controller)
   |
Service Layer
   |
DAO Layer
   |
JDBC
   |
MySQL Database
```

### Architecture Components

- **Model:** User and Item classes represent application data.
- **View:** JSP pages display forms, dashboards and inventory information.
- **Controller:** Servlets handle browser requests.
- **Service:** Handles validation and business rules.
- **DAO:** Executes SQL queries and database operations.
- **Filter:** Checks login sessions and access permissions.
- **JDBC:** Establishes communication between Java and MySQL.

## Project Structure

```text
InventoryManagement/
└── src/
    └── main/
        ├── java/
        │   └── com/demo/
        │       ├── bootstrap/
        │       │   └── AdminBootstrap.java
        │       ├── controller/
        │       │   ├── RegisterServlet.java
        │       │   ├── LoginServlet.java
        │       │   ├── LogoutServlet.java
        │       │   └── ItemServlet.java
        │       ├── dao/
        │       │   ├── UserDao.java
        │       │   ├── UserDaoImpl.java
        │       │   ├── ItemDao.java
        │       │   └── ItemDaoImpl.java
        │       ├── exceptions/
        │       ├── filter/
        │       │   └── AuthenticationFilter.java
        │       ├── model/
        │       │   ├── User.java
        │       │   └── Item.java
        │       ├── service/
        │       │   ├── UserService.java
        │       │   ├── UserServiceImpl.java
        │       │   ├── ItemService.java
        │       │   └── ItemServiceImpl.java
        │       └── util/
        │           └── DBConnection.java
        └── webapp/
            ├── index.jsp
            ├── login.jsp
            ├── register.jsp
            ├── CSS/
            │   └── style.css
            └── WEB-INF/
                ├── web.xml
                ├── lib/
                │   ├── mysql-connector-j-9.7.0.jar
                │   └── jstl-1.2.jar
                └── views/
                    ├── dashboard.jsp
                    ├── item-list.jsp
                    ├── item-form.jsp
                    ├── user-items.jsp
                    └── error.jsp
```

## Database Setup

1. Open MySQL Workbench.
2. Create the database and tables using the following SQL script.

```sql
CREATE DATABASE IF NOT EXISTS inventory_db;

USE inventory_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fullname VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    contact VARCHAR(15) NOT NULL,
    role VARCHAR(10) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL UNIQUE,
    quantity INT NOT NULL,
    price DECIMAL(10,2) NOT NULL
);

INSERT INTO users
(fullname, email, password, contact, role)
VALUES
('Inventory Admin', 'admin@inventory.com',
 'Admin@123', '9999999999', 'ADMIN')
ON DUPLICATE KEY UPDATE
password = 'Admin@123',
role = 'ADMIN';
```

## Configuration

Open `DBConnection.java` and update your MySQL connection details.

```java
private static final String url =
    "jdbc:mysql://localhost:3306/inventory_db";

private static final String user = "root";

private static final String pwd = "YOUR_MYSQL_PASSWORD";
```

Make sure the MySQL Connector/J and JSTL JAR files are available to the web application.

## How to Run

1. Start the MySQL service.
2. Execute the database SQL script.
3. Update the database credentials in `DBConnection.java`.
4. Open the project in Eclipse.
5. Configure Apache Tomcat 9 as the targeted runtime.
6. Add the required JAR files.
7. Right-click the project.
8. Select **Run As → Run on Server**.
9. Choose Apache Tomcat 9.
10. Open the application in your browser:

```text
http://localhost:8080/InventoryManagement/
```

## Default Admin Login

| Field | Value |
|---|---|
| Email | admin@inventory.com |
| Password | Admin@123 |

Change the sample password before using the application beyond a local demonstration.

**Security note:** This demo stores passwords as plain text. Production applications should store securely hashed passwords, for example using BCrypt.

## Main Application URLs

| URL | Access | Purpose |
|---|---|---|
| `/login.jsp` | Public | Login page |
| `/register.jsp` | Public | Registration page |
| `/items/dashboard` | Admin | Inventory dashboard |
| `/items/list` | Admin | Manage inventory |
| `/items/new` | Admin | Add new item |
| `/items/edit?id=1` | Admin | Edit an item |
| `/items/view` | User/Admin | View inventory |
| `/logout` | User/Admin | Logout |

Prefix these paths with:

```text
http://localhost:8080/InventoryManagement
```

## Validation Rules

- Full name must contain at least 3 characters.
- Email must have a valid format and must not already be registered.
- Password must contain at least 8 characters.
- Contact number must be a valid 10-digit Indian mobile number.
- Item name is required and must be unique.
- Quantity cannot be negative.
- Price must be greater than zero.

## Future Enhancements

- Implement BCrypt password hashing.
- Add pagination and sorting.
- Add stock movement history and reports.
- Export inventory reports to Excel or PDF.
- Add low-stock notifications.

## Author

**Jada SivaSankar Reddy**

B.E. – Computer Science and Engineering
