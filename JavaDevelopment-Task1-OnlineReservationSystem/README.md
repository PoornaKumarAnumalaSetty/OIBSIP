# 🚆 Online Train Reservation System

A desktop-based **Online Train Reservation System** developed using **Java Swing, JDBC, SQLite, and Maven**. The application provides a simple GUI for user authentication, train lookup, ticket reservation, automatic PNR generation, booking retrieval, and ticket cancellation.

The project follows a clean **Model–DAO–UI architecture** to separate the user interface, business/data models, and database operations.

---

## 📌 Project Overview

The Online Train Reservation System allows users to:

* Log in using registered credentials.
* Search for trains using a train number.
* Automatically retrieve train information.
* Enter passenger and journey details.
* Book train tickets.
* Generate a unique 10-digit PNR automatically.
* View booking confirmation details.
* Retrieve an existing booking using its PNR.
* Cancel an existing reservation.
* Store all reservation information persistently in an SQLite database.

The project was designed as a **Java desktop application** to demonstrate practical knowledge of **Core Java, Object-Oriented Programming, Swing GUI development, JDBC, SQL, database operations, validation, and DAO architecture**.

---

## ✨ Features

### 🔐 User Authentication

* Username and password-based login.
* Credentials are validated against the SQLite database.
* Invalid credentials are rejected.
* Empty fields are validated before database authentication.
* Default demo account is provided.

### 🚆 Train Lookup

* Enter a train number to retrieve train information.
* Train name is automatically populated from the database.
* Handles invalid/non-existent train numbers.
* Sample trains are preloaded into the database.

### 🎫 Ticket Reservation

Users can enter:

* Passenger Name
* Train Number
* Train Name
* Class Type
* Journey Date
* Source Station
* Destination Station

The system validates the entered information before booking.

### 🔢 Automatic PNR Generation

* Generates a unique 10-digit PNR automatically.
* PNR is stored as the unique identifier for each reservation.
* Users do not need to manually enter a PNR.

### ✅ Booking Confirmation

After a successful booking, the application displays:

* PNR
* Passenger Name
* Train Number
* Train Name
* Class
* Journey Date
* Source
* Destination
* Booking Time

### ❌ Reservation Cancellation

* Enter a PNR to retrieve the reservation.
* Displays complete booking details.
* Requires confirmation before cancellation.
* Removes the reservation from the SQLite database after confirmation.

### ✔️ Input Validation

The application validates:

* Empty fields
* Passenger names
* Train numbers
* Train existence
* Journey date format
* Past journey dates
* Source and destination stations
* Duplicate source/destination
* Class type
* PNR format

---

## 🛠️ Technologies Used

| Technology      | Purpose                           |
| --------------- | --------------------------------- |
| **Java**        | Core programming language         |
| **Java Swing**  | Desktop GUI                       |
| **JDBC**        | Database connectivity             |
| **SQLite**      | Local relational database         |
| **Maven**       | Dependency and project management |
| **SQL**         | Database operations               |
| **OOP**         | Application design                |
| **DAO Pattern** | Separation of database operations |

---

## 🏗️ Project Architecture

The project follows a simple layered architecture:

```text
                         ┌─────────────────────┐
                         │      Main.java      │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │      UI Layer       │
                         │                     │
                         │ LoginFrame          │
                         │ MainMenuFrame        │
                         │ ReservationFrame    │
                         │ CancellationFrame   │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │   Utility / Model   │
                         │                     │
                         │ ValidationUtil      │
                         │ PNRGenerator        │
                         │ User                │
                         │ Train               │
                         │ Reservation         │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │      DAO Layer      │
                         │                     │
                         │ UserDAO             │
                         │ TrainDAO            │
                         │ ReservationDAO      │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │ DatabaseConnection  │
                         └──────────┬──────────┘
                                    │
                                    ▼
                         ┌─────────────────────┐
                         │   SQLite Database   │
                         │   reservation.db    │
                         └─────────────────────┘
```

---

## 📂 Project Structure

```text
OnlineReservationSystem/
│
├── pom.xml
├── reservation.db
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── reservation/
                    │
                    ├── Main.java
                    │
                    ├── database/
                    │   ├── DatabaseConnection.java
                    │   └── DatabaseInitializer.java
                    │
                    ├── model/
                    │   ├── User.java
                    │   ├── Train.java
                    │   └── Reservation.java
                    │
                    ├── dao/
                    │   ├── UserDAO.java
                    │   ├── TrainDAO.java
                    │   └── ReservationDAO.java
                    │
                    ├── ui/
                    │   ├── LoginFrame.java
                    │   ├── MainMenuFrame.java
                    │   ├── ReservationFrame.java
                    │   └── CancellationFrame.java
                    │
                    └── util/
                        ├── PNRGenerator.java
                        └── ValidationUtil.java
```

---

## 🗄️ Database Design

The application uses **SQLite** and automatically creates the database file:

```text
reservation.db
```

### Users Table

Stores login credentials.

```text
users
├── id
├── username
└── password
```

### Trains Table

Stores available train information.

```text
trains
├── train_number
├── train_name
├── source
└── destination
```

### Reservations Table

Stores booking information.

```text
reservations
├── pnr
├── passenger_name
├── train_number
├── train_name
├── class_type
├── journey_date
├── source_station
├── destination_station
└── booking_time
```

---

## 🔑 Default Login Credentials

For demonstration purposes, the application includes:

```text
Username: admin
Password: admin123
```

> **Note:** This is a demo/academic credential. A production application should use secure password hashing and proper authentication mechanisms.

---

## 🚆 Sample Train Data

The application initializes sample trains such as:

| Train Number | Train Name          | Source        | Destination |
| -----------: | ------------------- | ------------- | ----------- |
|        12627 | Karnataka Express   | New Delhi     | Bengaluru   |
|        12839 | Chennai Howrah Mail | Chennai       | Howrah      |
|        12759 | Charminar Express   | Hyderabad     | Chennai     |
|        12727 | Godavari Express    | Visakhapatnam | Hyderabad   |

---

## 📋 Reservation Classes

The system currently supports:

```text
General
Sleeper
AC 3 Tier
AC 2 Tier
AC First Class
```

---

## 🔄 Application Flow

### Login

```text
Application Start
       ↓
Database Initialization
       ↓
Login Screen
       ↓
Validate Credentials
       ↓
Main Menu
```

### Booking

```text
Main Menu
    ↓
Make Reservation
    ↓
Enter Passenger Details
    ↓
Enter Train Number
    ↓
Retrieve Train Information
    ↓
Validate Details
    ↓
Generate Unique PNR
    ↓
Save Reservation
    ↓
Booking Confirmation
```

### Cancellation

```text
Main Menu
    ↓
Cancel Reservation
    ↓
Enter PNR
    ↓
Fetch Reservation
    ↓
Display Booking Details
    ↓
Confirm Cancellation
    ↓
Delete Reservation
    ↓
Cancellation Confirmation
```

---

## 🔒 Database & Security Practices

The project uses:

* `PreparedStatement` for database queries.
* Try-with-resources for database resource management.
* DAO classes for database operations.
* Input validation before database operations.
* Separation between GUI and database logic.

The application does not directly execute SQL queries from Swing UI classes.

> For a production-level system, additional security measures such as password hashing, role-based access control, secure session handling, and stronger input sanitization would be required.

---

## ▶️ How to Run

### Prerequisites

Install:

* **Java JDK**
* **Maven**
* IntelliJ IDEA, Eclipse, or VS Code

Verify Java:

```bash
java -version
```

Verify Maven:

```bash
mvn -version
```

---

### 1. Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

Navigate into the project:

```bash
cd OnlineReservationSystem
```

---

### 2. Open the Project

Open the project using:

* IntelliJ IDEA
* Eclipse
* VS Code

Make sure Maven dependencies are loaded successfully.

---

### 3. Build the Project

Run:

```bash
mvn clean install
```

---

### 4. Run the Application

Run:

```text
src/main/java/com/reservation/Main.java
```

The application will:

1. Initialize the SQLite database.
2. Create required tables.
3. Insert sample data if required.
4. Open the Login screen.

---

## 🧪 Testing

The following functionality has been tested:

### Authentication

* [x] Valid login
* [x] Invalid username
* [x] Invalid password
* [x] Empty username
* [x] Empty password

### Train Lookup

* [x] Existing train number
* [x] Multiple train numbers
* [x] Invalid train number
* [x] Non-existent train number

### Reservation

* [x] Valid reservation
* [x] Empty required fields
* [x] Invalid train number
* [x] Non-existent train
* [x] Invalid date
* [x] Past journey date
* [x] Same source and destination
* [x] Automatic PNR generation
* [x] Database insertion
* [x] Booking confirmation

### Cancellation

* [x] Valid PNR lookup
* [x] Invalid PNR
* [x] Non-existent PNR
* [x] Booking detail retrieval
* [x] Cancellation confirmation
* [x] Successful cancellation
* [x] Reservation deletion verification
* [x] Cancellation rejection using "NO"

---

## 🖥️ Screenshots

Add application screenshots here after completing the UI.

### Login Screen

```text
Add screenshot here
```

### Main Dashboard

```text
Add screenshot here
```

### Reservation Form

```text
Add screenshot here
```

### Booking Confirmation

```text
Add screenshot here
```

### Cancellation Screen

```text
Add screenshot here
```

---

## 🚀 Future Enhancements

Possible improvements for future versions include:

* Seat availability tracking
* Multiple passengers per booking
* Automatic fare calculation
* Seat/berth selection
* Admin dashboard
* Train schedule management
* Search and filter functionality
* Ticket generation as PDF
* Email booking confirmation
* Password hashing
* Role-based authentication
* Booking history
* Passenger profile management
* Real-time train availability
* Integration with a railway/transport API
* Cloud database support
* Web-based version using Spring Boot
* REST API integration

---

## 🎯 Learning Outcomes

This project helped demonstrate practical implementation of:

* Core Java
* Object-Oriented Programming
* Java Swing GUI development
* JDBC
* SQL
* SQLite database management
* CRUD operations
* DAO design pattern
* MVC-style separation
* Exception handling
* Input validation
* PreparedStatement
* Database persistence
* Event-driven programming
* Maven project management

---

## 📌 Project Status

**Status:** Completed ✅

**Type:** Java Desktop Application

**Database:** SQLite

**Architecture:** Model + DAO + UI

**Build Tool:** Maven

---

## 👨‍💻 Author

**Poorna Kumar**

B.Tech — Computer Science / Artificial Intelligence & Machine Learning

Interested in:

* Java Development
* Backend Development
* Software Engineering
* Database Systems
* AI/ML

---

## 📄 License

This project was created for **educational and portfolio purposes**.

You are free to study and modify the source code for learning purposes.
