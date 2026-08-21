# Digital Library Management System

A **full-stack web-based Digital Library Management System** developed using **Java Spring Boot, Spring Security, MySQL, HTML, CSS, and JavaScript** as part of the **Oasis Infobyte Java Development Internship — Task 5**.

The system provides separate **Admin** and **User** modules for managing books, issuing and returning books, tracking fines, reserving unavailable books, managing members, and handling contact queries.

---

## 📌 Project Description

The **Digital Library Management System** is designed to digitize common library operations through a web-based application.

The system provides two primary roles:

* **Admin** — Manages books, users, issued books, reservations, fines, and contact messages.
* **User** — Registers, logs in, browses books, searches the catalogue, issues and returns books, reserves unavailable books, tracks fines, and contacts the library.

The application follows a layered architecture:

```text
Frontend
   ↓
REST API
   ↓
Controller
   ↓
Service
   ↓
Repository
   ↓
MySQL Database
```

Authentication and authorization are implemented using **Spring Security and JWT**.

---

# ✨ Features

## 👨‍💼 Admin Module

### Admin Authentication

* Admin login.
* JWT-based authentication.
* Role-based authorization.
* Secure password hashing using BCrypt.
* Protected admin APIs.

### Book Management

* Add new books.
* Edit existing books.
* Delete books.
* View complete book catalogue.
* Manage:

  * Title
  * Author
  * ISBN
  * Category
  * Quantity
  * Available quantity

### Member Management

* View all registered users.
* View user details.
* View account status.
* Activate/deactivate member accounts where supported.

### Issued Books

Admin can view:

* Student/member.
* Book.
* Issue date.
* Due date.
* Return date.
* Current status.
* Overdue records.

### Fine Management

* View all generated fines.
* View overdue days.
* View fine amount.
* View paid/unpaid status.
* Mark unpaid fines as paid.

Default fine:

```text
₹5 per overdue day
```

### Reservation Management

* View all reservations.
* View student information.
* View reserved books.
* View reservation dates.
* View reservation status.

### Contact Messages

* View user queries.
* View message details.
* Mark messages as read.
* Track new/unread messages.

### Admin Dashboard

Displays important statistics such as:

```text
Total Books
Registered Members
Currently Issued Books
Pending Fines
Active Reservations
Unread Messages
```

---

# 👤 User Module

## Registration

Users can create an account using:

```text
Name
Email
Password
Confirm Password
```

New registrations automatically receive:

```text
Role: USER
```

Users cannot register themselves as administrators.

---

## Login

Users authenticate using:

```text
Email
Password
```

Successful authentication provides a JWT session.

---

## Book Catalogue

Users can browse the complete library catalogue.

Each book displays:

```text
Title
Author
ISBN
Category
Total Quantity
Available Quantity
Availability Status
```

---

## Search

Users can search for books by:

```text
Title
Author
```

Example:

```text
Search: Java
```

---

## Category Filtering

Books can be filtered by categories such as:

```text
Java
Programming
Database
Web Development
Artificial Intelligence
Data Structures
Computer Science
```

---

## Issue Books

Users can issue an available book.

When a book is issued:

```text
Available Quantity - 1
```

The system creates an issue record containing:

```text
Issue Date
Due Date
Status
```

Default borrowing period:

```text
14 days
```

A user cannot issue:

* An unavailable book.
* The same book multiple times while it is already issued to them.

---

## Return Books

Users can return currently issued books.

When returned:

```text
Available Quantity + 1
```

The system records the return date and calculates whether the book is overdue.

---

# 💰 Fine Management

The system automatically calculates fines when a book is returned after its due date.

### Fine Rate

```text
₹5 per overdue day
```

### Example

```text
Due Date     : August 15
Return Date  : August 18

Overdue Days : 3
Fine         : ₹15
```

If the book is returned on or before the due date:

```text
Fine: ₹0
```

Users can view their own fines.

Admins can view all fines and mark them as paid.

---

# 📚 Advance Booking / Reservation

If a book is currently unavailable:

```text
Available Quantity = 0
```

the user can reserve it.

Example:

```text
Book:
Clean Code

Status:
Unavailable

Action:
RESERVE BOOK
```

The system prevents unnecessary duplicate active reservations for the same user and book.

Reservations contain:

```text
Reservation ID
User
Book
Reservation Date
Status
```

Possible statuses:

```text
ACTIVE
FULFILLED
CANCELLED
```

When a reserved book becomes available, the backend can process the oldest active reservation according to the reservation queue logic.

---

# 📩 Contact / Query System

Users can send queries to the library through the contact form.

The form contains:

```text
Name
Email
Subject
Message
```

Messages are stored in the database.

Admins can:

* View messages.
* Read message details.
* Mark messages as read.

---

# 🔐 Security

The application uses **Spring Security** for authentication and authorization.

Security features include:

* JWT authentication.
* BCrypt password hashing.
* Role-based access control.
* Protected REST APIs.
* Admin-only endpoints.
* User-specific data access.
* No plain-text passwords in database responses.
* CORS configuration.
* Authentication validation.

Example authorization:

```text
USER
 ├── Browse books
 ├── Search books
 ├── Issue books
 ├── Return books
 ├── Reserve books
 ├── View own fines
 └── Contact library

ADMIN
 ├── All user features
 ├── Add/Edit/Delete books
 ├── Manage users
 ├── View issued books
 ├── Manage fines
 ├── Manage reservations
 └── Manage contact messages
```

Frontend authorization is used for navigation and user experience, while actual access control is enforced by the Spring Boot backend.

---

# 🛠️ Technology Stack

## Backend

```text
Java 17+
Spring Boot
Spring Web
Spring Security
Spring Data JPA
Hibernate
Maven
JWT
BCrypt
Jakarta Bean Validation
```

## Database

```text
MySQL
```

## Frontend

```text
HTML5
CSS3
JavaScript
Fetch API
Responsive Design
```

---

# 🏗️ Architecture

The project follows a layered architecture.

```text
                    ┌─────────────────────┐
                    │      Frontend       │
                    │ HTML/CSS/JavaScript │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     REST API        │
                    │    Controllers      │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      Services       │
                    │   Business Logic    │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    Repositories     │
                    │     Spring JPA      │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │       MySQL         │
                    │      Database       │
                    └─────────────────────┘
```

---

# 📁 Project Structure

```text
DigitalLibraryManagementSystem/
│
├── README.md
│
├── backend/
│   │
│   ├── pom.xml
│   │
│   └── src/
│       └── main/
│           │
│           ├── java/
│           │   └── com/
│           │       └── digitallibrary/
│           │           │
│           │           ├── DigitalLibraryApplication.java
│           │           │
│           │           ├── config/
│           │           │   ├── SecurityConfig.java
│           │           │   └── DataInitializer.java
│           │           │
│           │           ├── controller/
│           │           │   ├── AuthController.java
│           │           │   ├── BookController.java
│           │           │   ├── IssueController.java
│           │           │   ├── ReservationController.java
│           │           │   ├── FineController.java
│           │           │   ├── UserController.java
│           │           │   └── ContactController.java
│           │           │
│           │           ├── entity/
│           │           │   ├── User.java
│           │           │   ├── Book.java
│           │           │   ├── IssueRecord.java
│           │           │   ├── Reservation.java
│           │           │   ├── Fine.java
│           │           │   └── ContactMessage.java
│           │           │
│           │           ├── repository/
│           │           │   ├── UserRepository.java
│           │           │   ├── BookRepository.java
│           │           │   ├── IssueRepository.java
│           │           │   ├── ReservationRepository.java
│           │           │   ├── FineRepository.java
│           │           │   └── ContactRepository.java
│           │           │
│           │           ├── service/
│           │           │   ├── AuthService.java
│           │           │   ├── BookService.java
│           │           │   ├── IssueService.java
│           │           │   ├── ReservationService.java
│           │           │   ├── FineService.java
│           │           │   ├── UserService.java
│           │           │   └── ContactService.java
│           │           │
│           │           ├── dto/
│           │           │   ├── LoginRequest.java
│           │           │   ├── RegisterRequest.java
│           │           │   ├── BookRequest.java
│           │           │   └── ContactRequest.java
│           │           │
│           │           ├── exception/
│           │           │   ├── GlobalExceptionHandler.java
│           │           │   ├── ResourceNotFoundException.java
│           │           │   └── BusinessException.java
│           │           │
│           │           └── security/
│           │               ├── CustomUserDetailsService.java
│           │               └── CustomUserDetails.java
│           │
│           └── resources/
│               └── application.properties
│
└── frontend/
    │
    ├── index.html
    ├── login.html
    ├── register.html
    ├── catalogue.html
    ├── profile.html
    ├── my-books.html
    ├── my-reservations.html
    ├── my-fines.html
    ├── contact.html
    │
    ├── admin/
    │   ├── dashboard.html
    │   ├── books.html
    │   ├── users.html
    │   ├── issued-books.html
    │   ├── fines.html
    │   ├── reservations.html
    │   └── messages.html
    │
    ├── css/
    │   ├── style.css
    │   ├── auth.css
    │   ├── dashboard.css
    │   ├── catalogue.css
    │   └── responsive.css
    │
    └── js/
        ├── api.js
        ├── auth.js
        ├── navigation.js
        ├── catalogue.js
        ├── profile.js
        ├── books.js
        ├── reservations.js
        ├── fines.js
        ├── contact.js
        │
        └── admin/
            ├── dashboard.js
            ├── books.js
            ├── users.js
            ├── issued-books.js
            ├── fines.js
            ├── reservations.js
            └── messages.js
```

---

# 🗄️ Database Design

The application uses MySQL with the following primary entities:

```text
users
books
issue_records
reservations
fines
contact_messages
```

### Users

Stores registered members and administrators.

```text
id
name
email
password
role
created_at
active
```

### Books

Stores library catalogue information.

```text
id
title
author
isbn
category
quantity
available_quantity
created_at
```

### Issue Records

Tracks book borrowing and returns.

```text
id
user_id
book_id
issue_date
due_date
return_date
status
```

### Reservations

Tracks advance bookings.

```text
id
user_id
book_id
reservation_date
status
```

### Fines

Stores overdue penalties.

```text
id
issue_record_id
user_id
amount
days_overdue
status
created_at
paid_at
```

### Contact Messages

Stores queries submitted by users.

```text
id
name
email
subject
message
created_at
status
```

---

# 🔗 REST API Overview

## Authentication

```http
POST /api/auth/register
POST /api/auth/login
```

## Books

```http
GET    /api/books
GET    /api/books/{id}
GET    /api/books/search?query={query}
GET    /api/books/category/{category}
POST   /api/books
PUT    /api/books/{id}
DELETE /api/books/{id}
```

## Issues

```http
POST /api/issues/{bookId}
PUT  /api/issues/{issueId}/return
GET  /api/users/my-issues
GET  /api/admin/issues
```

## Reservations

```http
POST   /api/reservations/{bookId}
GET    /api/reservations/my
DELETE /api/reservations/{id}
```

## Fines

```http
GET /api/fines/my
GET /api/fines
PUT /api/fines/{id}/pay
```

## Users

```http
GET /api/users/me
GET /api/users
PUT /api/users/{id}/status
```

## Contact

```http
POST /api/contact
GET  /api/contact
PUT  /api/contact/{id}/read
```

> The exact endpoint paths should match the final backend implementation.

---

# ⚙️ Requirements

Install the following before running the project:

* **JDK 17 or later**
* **Maven**
* **MySQL 8+**
* A modern web browser
* IDE such as IntelliJ IDEA, Eclipse, VS Code, or NetBeans

Optional:

* Postman for API testing.
* MySQL Workbench for database management.

---

# 🗃️ Database Setup

Create the database:

```sql
CREATE DATABASE digital_library;
```

Then configure the backend connection.

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/digital_library
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Do not commit your actual database password to GitHub.

For better security, use environment variables for production.

---

# 🔑 Demo Credentials

## Admin

```text
Email: admin@library.com
Password: admin123
Role: ADMIN
```

## Sample User

If a sample user is initialized:

```text
Email: student@library.com
Password: student123
Role: USER
```

These credentials are intended for development and demonstration purposes only.

**Do not use these credentials in a production deployment.**

---

# ▶️ How to Run

## 1. Start MySQL

Make sure the MySQL server is running.

Create the database:

```sql
CREATE DATABASE digital_library;
```

---

## 2. Configure Backend

Navigate to:

```text
backend/
```

Configure:

```text
src/main/resources/application.properties
```

Set:

```text
Database URL
Database username
Database password
JWT secret
JWT expiration
```

---

## 3. Build the Backend

From the backend directory:

```bash
mvn clean
```

Then:

```bash
mvn test
```

Then:

```bash
mvn package
```

---

## 4. Start Spring Boot

Run:

```bash
mvn spring-boot:run
```

The backend will normally start at:

```text
http://localhost:8080
```

---

## 5. Start the Frontend

The frontend is static HTML/CSS/JavaScript. Serve it through a local HTTP server rather than opening files directly.

Open a **second terminal** and run one of:

```powershell
# Node.js (recommended)
cd frontend
npx serve -l 5500

# Python (if available)
cd frontend
python -m http.server 5500

# VS Code Live Server
# Right-click frontend/index.html → Open with Live Server
```

Then open:

```text
http://localhost:5500/index.html
```

---

# 🔄 Application Workflow

## User Workflow

```text
                    Landing Page
                         ↓
                     Register
                         ↓
                       Login
                         ↓
                  User Dashboard
                         ↓
                  Browse Catalogue
                         ↓
              Search / Category Filter
                         ↓
                   View Book
                    ↙       ↘
               Available    Unavailable
                  ↓              ↓
              Issue Book     Reserve Book
                  ↓              ↓
              My Books     My Reservations
                  ↓
              Return Book
                  ↓
          Fine Calculation
                  ↓
              My Fines
                  ↓
              Contact
                  ↓
               Logout
```

---

## Admin Workflow

```text
                    Admin Login
                         ↓
                 Admin Dashboard
                         ↓
       ┌─────────┬─────────┬─────────┐
       ↓         ↓         ↓         ↓
     Books     Users     Issues     Fines
       │         │         │         │
       ↓         ↓         ↓         ↓
     CRUD    Management  Tracking   Payment
                         │
                         ↓
                  Reservations
                         │
                         ↓
                    Messages
                         ↓
                      Logout
```

---

# 🧪 Testing

The application should be tested at three levels:

## Backend Testing

* [x] Spring Boot application startup.
* [x] MySQL connection.
* [x] Entity and JPA mappings.
* [x] User registration.
* [x] Authentication.
* [x] JWT generation/validation.
* [x] Role-based authorization.
* [x] Book CRUD.
* [x] Book search.
* [x] Category filtering.
* [x] Issue functionality.
* [x] Return functionality.
* [x] Fine calculation.
* [x] Fine payment.
* [x] Reservation functionality.
* [x] Contact message storage.
* [x] Exception handling.

## Frontend Testing

* [x] Landing page.
* [x] Login page.
* [x] Registration page.
* [x] User dashboard.
* [x] Book catalogue.
* [x] Search.
* [x] Category filtering.
* [x] Issue confirmation.
* [x] Return confirmation.
* [x] Reservation interface.
* [x] Fine interface.
* [x] Contact form.
* [x] Admin dashboard.
* [x] Admin book management.
* [x] User management.
* [x] Issued books.
* [x] Fine management.
* [x] Reservation management.
* [x] Contact messages.
* [x] Logout.

## Security Testing

* [x] Password hashing.
* [x] JWT authentication.
* [x] Protected APIs.
* [x] Admin-only endpoints.
* [x] User-specific data access.
* [x] Invalid authentication handling.
* [x] Unauthorized access handling.
* [x] CORS configuration.

## Responsive Testing

* [x] Desktop.
* [x] Laptop.
* [x] Tablet.
* [x] Mobile.

---

# 📊 Business Rules

The system follows these core rules:

```text
Correct book issue:
availableQuantity decreases by 1.

Correct book return:
availableQuantity increases by 1.

Unavailable book:
Cannot be issued.

Overdue return:
Fine = overdue days × ₹5.

On-time return:
Fine = ₹0.

Duplicate active issue:
Not allowed.

Duplicate active reservation:
Not allowed.

Paid fine:
Cannot be paid again.

User:
Cannot access admin-only operations.

Admin:
Can manage library resources.
```

---

# 🛡️ Error Handling

The application handles common errors including:

```text
400 Bad Request
401 Unauthorized
403 Forbidden
404 Not Found
409 Conflict
500 Internal Server Error
Network Errors
Database Errors
Expired JWT
Invalid Input
```

Users receive readable messages instead of raw backend exceptions or stack traces.

Examples:

```text
Invalid email or password.

Book is currently unavailable.

You do not have permission to perform this action.

Your session has expired. Please login again.

Unable to connect to the library server.
```

---

# 🧩 OOP and Design Concepts

The backend demonstrates:

### Encapsulation

Entities use private fields with appropriate accessors.

### Abstraction

Business operations are separated into service classes.

### Separation of Concerns

```text
Controller  → HTTP/API handling
Service     → Business logic
Repository  → Database operations
Entity      → Data model
DTO         → Request/response data
Security    → Authentication/authorization
```

### Dependency Injection

Spring's dependency injection is used to connect controllers, services, repositories, and security components.

### Layered Architecture

The system avoids placing all application logic inside controllers.

---

# 🚀 Future Enhancements

Possible improvements include:

* Email notifications for due dates.
* Email notifications when reserved books become available.
* Online fine payment.
* Razorpay/Stripe payment integration.
* PDF receipt generation.
* PDF examination/report generation.
* Book cover images.
* Barcode/QR-code-based book issuing.
* Advanced reservation queue management.
* Multiple library branches.
* Librarian role.
* Book reviews and ratings.
* Recommendation system.
* Advanced analytics dashboard.
* Automated overdue reminders.
* Cloud deployment.
* Docker containerization.
* CI/CD pipeline.
* Cloud database integration.
* Audit logs.
* Advanced reporting.

---

# 📚 Learning Outcomes

This project demonstrates practical experience with:

* Java backend development.
* Spring Boot.
* REST API development.
* Spring Security.
* JWT authentication.
* BCrypt password hashing.
* Spring Data JPA.
* Hibernate.
* MySQL database design.
* Entity relationships.
* CRUD operations.
* Role-based authorization.
* HTML/CSS.
* JavaScript.
* Fetch API.
* Frontend/backend integration.
* Responsive web design.
* Exception handling.
* Validation.
* Full-stack application architecture.

---

# 🎓 Internship Information

```text
Program:
Oasis Infobyte Java Development Internship

Task:
Task 5 — Digital Library Management System

Application Type:
Full-Stack Web Application

Backend:
Java + Spring Boot

Database:
MySQL

Frontend:
HTML + CSS + JavaScript

Authentication:
Spring Security + JWT

Architecture:
Layered REST API Architecture
```

---

# 👨‍💻 Author

**Poorna Kumar**

Computer Science Engineering — AI & ML

Developed as part of the **Oasis Infobyte Java Development Internship**.

---

# 📄 License

This project was developed for **educational and internship purposes** as part of the Oasis Infobyte Java Development Internship.

It may be modified and extended for learning and portfolio purposes.
