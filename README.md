# ☕ Oasis Infobyte — Java Development Internship

This repository contains the projects completed as part of the **Oasis Infobyte Java Development Internship Program**.

The internship focuses on developing practical applications using **Core Java, Object-Oriented Programming, GUI development, database connectivity, input validation, collections, exception handling, and problem-solving techniques**.

---

## 🎯 Internship Track

The **Java Development** internship track consists of **5 assigned projects**, out of which interns are required to complete a minimum of **2 projects**.

The projects are designed to provide hands-on experience in building practical Java applications using different programming concepts and technologies.

---

# 📋 Tasks Overview

## 🚆 Task 1 — Online Reservation System

A GUI-based train reservation application developed using **Java Swing, JDBC, and SQLite**.

The application allows users to authenticate, make train reservations, generate unique PNR numbers, view booking details, and cancel reservations using a PNR number.

### 🛠️ Technologies

* Java
* Java Swing
* JDBC
* SQLite
* Maven
* SQL
* Object-Oriented Programming
* DAO Architecture

### ✨ Features

* User login with username and password authentication
* Database-based credential validation
* Main application dashboard
* Train number lookup
* Automatic train name retrieval
* Passenger information entry
* Train class selection
* Journey date validation
* Source and destination validation
* Automatic unique 10-digit PNR generation
* Reservation database storage
* Booking confirmation dialog
* PNR-based booking retrieval
* Complete booking details display
* Reservation cancellation
* Cancellation confirmation dialog
* Database record deletion after cancellation
* Input validation
* SQL injection prevention using `PreparedStatement`
* SQLite database persistence

### 🏗️ Architecture

```text
User Interface
      ↓
Validation / Models
      ↓
DAO Layer
      ↓
JDBC
      ↓
SQLite Database
```

### 📂 Project Structure

```text
Task-1-Online-Reservation-System/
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

# 🎲 Task 2 — Number Guessing Game

A Java-based number guessing game where the computer generates a random number and the player attempts to guess it within a limited number of attempts.

### 🛠️ Technologies

* Core Java
* `Scanner`
* `Random`
* Conditional Statements
* Loops
* Methods

### ✨ Features

* Random number generation
* User input for guesses
* "Too High" feedback
* "Too Low" feedback
* Correct answer detection
* Attempt counter
* Maximum attempt limit
* Win/loss result
* Play-again functionality
* Multiple-round support
* Score tracking
* Optional difficulty levels

### 🎮 Game Flow

```text
Start Game
    ↓
Generate Random Number
    ↓
Player Enters Guess
    ↓
Compare Guess
   ↙   ↓   ↘
Low  Correct  High
 ↓      ↓       ↓
Hint   Win     Hint
    ↓
Continue / End
```

---

# 🏧 Task 3 — ATM Interface

A console-based ATM simulation developed using **Core Java and Object-Oriented Programming principles**.

The application simulates basic banking operations including authentication, deposits, withdrawals, fund transfers, balance checking, and transaction history.

### 🛠️ Technologies

* Core Java
* Object-Oriented Programming
* `ArrayList`
* Exception Handling
* Console-based Interface

### ✨ Features

* User ID authentication
* PIN authentication
* Maximum three invalid login attempts
* Account balance management
* Deposit functionality
* Withdrawal functionality
* Insufficient balance validation
* Fund transfer
* Balance inquiry
* Transaction history
* Menu-driven interface
* Exception handling

### 🏗️ Suggested Class Structure

```text
ATM
 │
 ├── Account
 │
 ├── Transaction
 │
 ├── Bank
 │
 └── Main
```

### 🔄 ATM Flow

```text
Start
  ↓
User ID + PIN
  ↓
Authentication
  ↓
ATM Menu
  ├── Check Balance
  ├── Deposit
  ├── Withdraw
  ├── Transfer
  ├── Transaction History
  └── Exit
```

---

# 📚 Learning Outcomes

Through these projects, I gained practical experience in:

### Core Java

* Variables and data types
* Conditional statements
* Loops
* Methods
* Arrays and collections
* Exception handling
* Random number generation
* Input handling

### Object-Oriented Programming

* Classes and objects
* Encapsulation
* Constructors
* Methods
* Abstraction
* Separation of responsibilities

### GUI Development

* Java Swing
* `JFrame`
* `JPanel`
* `JLabel`
* `JTextField`
* `JPasswordField`
* `JComboBox`
* `JButton`
* `JOptionPane`
* Swing event handling
* Layout managers

### Database Development

* JDBC
* SQLite
* SQL
* CRUD operations
* Database connectivity
* Prepared Statements
* Database schema design
* DAO pattern

### Software Development Practices

* Input validation
* Exception handling
* Modular project structure
* Separation of concerns
* Debugging
* Testing
* Maven project management
* Git and GitHub

---

# 🗂️ Repository Structure

```text
Oasis-Infobyte-Java-Development/
│
├── Task-1-Online-Reservation-System/
│   ├── pom.xml
│   ├── README.md
│   └── src/
│
├── Task-2-Number-Guessing-Game/
│   ├── README.md
│   └── src/
│
├── Task-3-ATM-Interface/
│   ├── README.md
│   └── src/
│
└── README.md
```

---

# ▶️ How to Run

## Prerequisites

Make sure the following are installed:

* Java JDK
* Maven
* IntelliJ IDEA / Eclipse / VS Code
* Git

Check Java:

```bash
java -version
```

Check Maven:

```bash
mvn -version
```

---

## Running Task 1

Navigate to:

```bash
cd Task-1-Online-Reservation-System
```

Build the project:

```bash
mvn clean install
```

Run:

```text
src/main/java/com/reservation/Main.java
```

The application will initialize the SQLite database and open the Login screen.

### Demo Login

```text
Username: admin
Password: admin123
```

---

## Running Task 2

Navigate to:

```bash
cd Task-2-Number-Guessing-Game
```

Compile and run the main Java class using your preferred IDE or Java compiler.

---

## Running Task 3

Navigate to:

```bash
cd Task-3-ATM-Interface
```

Run the `Main.java` class using your preferred Java IDE or Java compiler.

---

# 🧪 Testing

The projects are tested for their respective core functionality.

### Task 1 — Online Reservation System

* [x] User authentication
* [x] Invalid login handling
* [x] Train lookup
* [x] Train validation
* [x] Passenger validation
* [x] Journey date validation
* [x] Reservation creation
* [x] PNR generation
* [x] Booking confirmation
* [x] PNR-based booking retrieval
* [x] Reservation cancellation
* [x] Cancellation confirmation
* [x] Database deletion verification

### Task 2 — Number Guessing Game

* [x] Random number generation
* [x] Guess validation
* [x] High/low feedback
* [x] Attempt tracking
* [x] Win/loss detection
* [x] Replay functionality

### Task 3 — ATM Interface

* [x] User authentication
* [x] PIN validation
* [x] Balance checking
* [x] Deposit
* [x] Withdrawal
* [x] Balance validation
* [x] Fund transfer
* [x] Transaction history

---

# 📸 Screenshots

Screenshots of the completed applications can be added below.

## Task 1 — Online Reservation System

### Login Screen

*Add screenshot here*

### Main Dashboard

*Add screenshot here*

### Reservation Form

*Add screenshot here*

### Booking Confirmation

*Add screenshot here*

### Cancellation Screen

*Add screenshot here*

---

## Task 2 — Number Guessing Game

*Add screenshot here*

---

## Task 3 — ATM Interface

*Add screenshot here*

---

# 🚀 Future Improvements

Potential improvements for these projects include:

### Online Reservation System

* Seat availability management
* Multiple passengers per booking
* Fare calculation
* Seat/berth selection
* Admin dashboard
* Train schedule management
* Ticket PDF generation
* Email confirmation
* Password hashing
* Role-based authentication
* Booking history
* Real-time train availability
* Railway API integration
* Web version using Spring Boot

### Number Guessing Game

* Graphical user interface
* Difficulty levels
* Leaderboard
* Persistent score storage
* Timer-based challenges
* Multiplayer mode

### ATM Interface

* Database integration
* Multiple bank accounts
* Persistent transaction history
* Account creation
* Password/PIN hashing
* Admin functionality
* GUI-based ATM interface

---

# 🎓 Internship Takeaways

The Oasis Infobyte Java Development Internship provided an opportunity to apply Java concepts to practical application scenarios.

Through these projects, I worked with:

```text
Core Java
     ↓
Object-Oriented Programming
     ↓
Collections & Exception Handling
     ↓
GUI Development
     ↓
JDBC & SQL
     ↓
SQLite Database
     ↓
CRUD Operations
     ↓
Application Architecture
```

These projects strengthened my understanding of Java application development and helped me gain practical experience in designing, implementing, testing, and organizing software projects.

---

# 👨‍💻 Author

## ANUMALA SETTY POORNA KUMAR

**Java Developer Intern — Oasis Infobyte**

B.Tech — Computer Science / Artificial Intelligence & Machine Learning

### Areas of Interest

* Java Development
* Backend Development
* Software Engineering
* Database Systems
* Artificial Intelligence & Machine Learning

---

# 📜 Internship

**Oasis Infobyte — Java Development Internship**

This repository contains projects developed as part of the Java Development internship track.

---

## ⭐ Repository

If you find this repository useful, feel free to ⭐ the repository.
