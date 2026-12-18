# Inventory Management System

## Project Overview

The **Inventory Management System** is a Java-based web application
developed to help an organization maintain and monitor its inventory
efficiently. It stores important item details such as item name, stock
quantity, and price in a MySQL database. The system provides an admin
dashboard to monitor stock levels and perform inventory operations
through a simple web interface.

The application follows a layered MVC-style architecture using JSP,
Servlets, JDBC, DAO, and Service classes. This separation makes the
application easier to maintain: JSP pages display information, servlets
handle browser requests, service classes validate input and apply
business rules, and DAO classes execute SQL queries.

The main objective is to reduce manual inventory tracking, make stock
information easy to access, and help the administrator identify items
that need attention.

## Key Features

### Admin Features

-   **Admin login and logout:** Admin can securely access the management
    pages using a session.
-   **Dashboard:** Displays total items, available items, low-stock
    items, and out-of-stock items.
-   **Add items:** Admin can add an item by entering its name, quantity,
    and price.
-   **View/manage items:** Displays the inventory records in a table.
-   **Search items:** Admin can search for items in the displayed list.
-   **Update items:** Admin can edit item details and change stock
    quantities.
-   **Delete items:** Admin can remove items that are no longer
    required.
-   **Duplicate-name validation:** Prevents adding another item with an
    existing name.
-   **Input validation:** Ensures item names are provided, quantity is
    not negative, and price is greater than zero.

### Normal User Features

-   **Registration and login:** A user can create an account and log in.
-   **View inventory:** A logged-in user can view item names,
    quantities, prices, and availability.
-   **Read-only access:** Normal users cannot add, update, or delete
    inventory items.

> The user role is an additional read-only feature in this
> implementation. The core inventory-management operations are performed
> by the admin.

## Stock Availability Rules

      Quantity Status
  ------------ --------------
             0 Out of Stock
          1--9 Low Stock
    10 or more Available

Availability is calculated from the item's quantity; it is not stored as
a separate database column.

## Technology Stack

  Layer                   Technology
  ----------------------- ----------------------------------
  Frontend                JSP, JSTL, HTML, CSS, JavaScript
  Backend                 Java, Servlets
  Database connectivity   JDBC
  Database                MySQL
  Web server              Apache Tomcat 9
  IDE                     Eclipse

## Application Architecture

The application uses an MVC-style structure with separate Service and
DAO layers.

``` text
Browser
   |
JSP Pages (View)
   |
Authentication Filter
   |
Servlets (Controller)
   |
Service Layer (validation and business rules)
   |
DAO Layer (SQL queries using JDBC)
   |
MySQL Database
```

-   **Model:** `User` and `Item` classes represent application data.
-   **View:** JSP pages display forms, the dashboard, and inventory
    information.
-   **Controller:** Servlets receive browser requests and coordinate
    application actions.
-   **Service:** Validates input and applies business rules.
-   **DAO:** Contains database operations and SQL queries.
-   **Filter:** Checks whether a user has an active login session.

## Project Structure

``` text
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

1.  Open MySQL Workbench.
2.  Run the following SQL script:

``` sql
CREATE DATABASE IF NOT EXISTS inventory_db;
USE inventory_db;

CREATE TABLE IF NOT EXISTS users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    fullname VARCHAR(100) NOT NULL,
    email    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    contact  VARCHAR(15) NOT NULL,
    role     VARCHAR(10) NOT NULL DEFAULT 'USER'
);

CREATE TABLE IF NOT EXISTS items (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(100) NOT NULL UNIQUE,
    quantity  INT NOT NULL,
    price     DECIMAL(10,2) NOT NULL
);

INSERT INTO users (fullname, email, password, contact, role)
VALUES ('Inventory Admin', 'admin@inventory.com',
        'Admin@123', '9999999999', 'ADMIN')
ON DUPLICATE KEY UPDATE
    password = 'Admin@123',
    role = 'ADMIN';
```

## Configuration

Open `DBConnection.java` and update the MySQL connection details to
match your computer:

``` java
private static final String url =
    "jdbc:mysql://localhost:3306/inventory_db";
private static final String user = "root";
private static final String pwd = "YOUR_MYSQL_PASSWORD";
```

Make sure the MySQL Connector/J and JSTL JAR files are available to the
web application.

## How to Run

1.  Start the MySQL service.
2.  Create the `inventory_db` database by running the SQL script above.
3.  Update the database username and password in `DBConnection.java`.
4.  In Eclipse, configure Apache Tomcat 9 as the project's targeted
    runtime.
5.  Make sure the required JAR files are included in the project.
6.  Right-click the project and select **Run As → Run on Server**.
7.  Choose **Apache Tomcat 9** and start the application.
8.  Open `http://localhost:8080/InventoryManagement/` in your browser.

## Default Admin Login

  Field      Value
  ---------- -----------------------
  Email      `siva@inventory.com`
  Password   `siva@123`

Change the sample password before using the application beyond a local
demonstration. This demo stores passwords as plain text; production
applications should store securely hashed passwords, for example using
BCrypt.

## Main Application URLs

  URL                  Access                    Purpose
  -------------------- ------------------------- --------------------------
  `/login.jsp`         Public                    Login page
  `/register.jsp`      Public                    Registration page
  `/items/dashboard`   Admin                     View inventory summary
  `/items/list`        Admin                     Manage inventory items
  `/items/new`         Admin                     Open the add-item form
  `/items/edit?id=1`   Admin                     Open an item for editing
  `/items/view`        Logged-in user or admin   View inventory items
  `/logout`            Logged-in user or admin   End the session

Prefix these paths with `http://localhost:8080/InventoryManagement`.

## Validation Rules

-   Full name must contain at least 3 characters.
-   Email must have a valid format and must not already be registered.
-   Password must contain at least 8 characters.
-   Contact number must be a valid 10-digit Indian mobile number.
-   Item name is required and must be unique.
-   Quantity cannot be negative.
-   Price must be greater than zero.

## Future Enhancements

-   Hash passwords using BCrypt.
-   Add pagination and sorting to the item list.
-   Add stock movement history and reports.
-   Export inventory reports to Excel or PDF.
-   Add low-stock notifications.

## Author

**Jada SivaSankar Reddy**\
B.E. -- Computer Science and Engineering
