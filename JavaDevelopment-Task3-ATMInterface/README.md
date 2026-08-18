# 🏧 ATM Interface

A **console-based ATM Interface** developed using **Core Java and Object-Oriented Programming (OOP)** as part of the **Oasis Infobyte Java Development Internship**.

The application simulates basic ATM operations including **User ID and PIN authentication, deposits, withdrawals, fund transfers, balance management, and transaction history**.

The project uses multiple Java classes to demonstrate **encapsulation, abstraction, collections, exception handling, and separation of responsibilities**.

---

## 📌 Project Overview

The ATM Interface provides a simple console-based banking experience.

After successful authentication, users can:

* View transaction history
* Withdraw money
* Deposit money
* Transfer money to another account
* Check their current balance
* Exit the application

The application supports multiple demo accounts and maintains transaction history using Java's `ArrayList` during the current session.

---

## ✨ Features

### 🔐 User Authentication

* User ID and PIN-based authentication.
* Maximum of **3 incorrect login attempts**.
* Access is denied after three failed attempts.
* Generic authentication error prevents revealing whether the User ID or PIN was incorrect.

### 💰 Deposit

Users can deposit money into their account.

The system:

* Validates the amount.
* Rejects zero or negative amounts.
* Updates the account balance.
* Records the transaction.

Example:

```text
Deposit successful.

Amount Deposited: ₹5000.00
New Balance: ₹15000.00
```

### 💸 Withdrawal

Users can withdraw money from their account.

The system:

* Validates the withdrawal amount.
* Checks available balance.
* Prevents negative balances.
* Updates the balance after successful withdrawal.
* Records the transaction.

If the balance is insufficient:

```text
Insufficient Funds.
```

### 🔄 Fund Transfer

Users can transfer money to another account.

The system validates:

* Recipient account existence.
* Positive transfer amount.
* Sufficient sender balance.
* Prevention of transfers to the same account.

After a successful transfer:

* Sender balance is reduced.
* Recipient balance is increased.
* Sender receives a `TRANSFER_SENT` transaction.
* Recipient receives a `TRANSFER_RECEIVED` transaction.

### 📜 Transaction History

All successful transactions during the current session are stored using:

```java
ArrayList<Transaction>
```

Transaction history includes:

* Deposits
* Withdrawals
* Transfers sent
* Transfers received
* Transaction amount
* Timestamp
* Transaction description

### 💳 Balance Management

The application maintains the current account balance and updates it after every successful deposit, withdrawal, or transfer.

Negative balances are not permitted.

### 🛡️ Input Validation

The application handles:

* Invalid User IDs
* Invalid PINs
* Invalid menu choices
* Non-numeric amounts
* Zero amounts
* Negative amounts
* Invalid recipient accounts
* Self-transfers
* Insufficient funds

The application should not crash because of invalid user input.

---

# 🛠️ Technologies Used

* **Java**
* **Core Java**
* **Object-Oriented Programming**
* **ArrayList**
* **Scanner**
* **Switch-Case**
* **Exception Handling**
* **LocalDateTime**
* **Console-based Interface**

No external libraries or database are required.

---

# 🏗️ OOP Architecture

The application is divided into multiple classes, with each class having a specific responsibility.

```text id="r3x4zy"
                         Main
                          │
                          ▼
                         ATM
                          │
                    ┌─────┴─────┐
                    ▼           ▼
                  Bank       Account
                    │           │
                    │           ▼
                    │       Transaction
                    │
                    ▼
                 Accounts
```

---

# 📂 Class Structure

```text id="g8n2fv"
ATMInterface/
│
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── atminterface/
                    │
                    ├── Main.java
                    ├── ATM.java
                    ├── Account.java
                    ├── Transaction.java
                    └── Bank.java
```

---

## `Main.java`

Responsible for:

* Starting the application.
* Creating the Bank instance.
* Loading demo accounts.
* Starting the ATM session.

---

## `ATM.java`

Responsible for the ATM session and console interaction.

Handles:

* Login flow
* Main menu
* Transaction history
* Withdrawals
* Deposits
* Transfers
* User input
* Exit functionality

---

## `Account.java`

Represents an individual bank account.

Responsible for:

* Account information
* Balance management
* Deposits
* Withdrawals
* Transaction history

Uses private fields to demonstrate **encapsulation**.

---

## `Transaction.java`

Represents an individual banking transaction.

Stores information such as:

* Transaction type
* Amount
* Description
* Timestamp

Supported transaction types include:

```text
DEPOSIT
WITHDRAW
TRANSFER_SENT
TRANSFER_RECEIVED
```

---

## `Bank.java`

Manages multiple accounts.

Responsible for:

* Adding accounts
* Finding accounts
* User authentication
* Managing the collection of accounts

The Bank class keeps banking data separate from console interaction.

---

# 👥 Demo Accounts

The application includes sample accounts for testing.

| User ID   |    PIN | Account ID | Account Holder | Initial Balance |
| --------- | -----: | ---------- | -------------- | --------------: |
| `user001` | `1234` | `ACC1001`  | Poorna Kumar   |      ₹10,000.00 |
| `user002` | `2345` | `ACC1002`  | Rahul Kumar    |      ₹15,000.00 |
| `user003` | `3456` | `ACC1003`  | Ananya Rao     |      ₹20,000.00 |

> **Note:** These are demo credentials for an educational project and should not be used for real banking applications.

---

# 🔄 Application Flow

```text id="k9f4zp"
Start Application
       ↓
Initialize Bank
       ↓
Load Demo Accounts
       ↓
Enter User ID
       ↓
Enter PIN
       ↓
Authentication
   ↙          ↘
Failed       Successful
  ↓              ↓
Retry        ATM Main Menu
  ↓              │
3 Attempts       ├── 1. Transaction History
  ↓              │
Access Denied    ├── 2. Withdraw
                 │
                 ├── 3. Deposit
                 │
                 ├── 4. Transfer
                 │
                 └── 5. Quit
```

---

# 🏧 ATM Menu

After successful authentication:

```text id="7j3r9x"
========================================
          WELCOME TO THE ATM
========================================

Welcome, Poorna Kumar

Current Balance: ₹10000.00

1. Transaction History
2. Withdraw
3. Deposit
4. Transfer
5. Quit

Enter your choice:
```

---

# 💰 Deposit Flow

```text id="z4m7pv"
Select Deposit
      ↓
Enter Amount
      ↓
Validate Amount
      ↓
Update Balance
      ↓
Create Transaction
      ↓
Display Confirmation
```

Example:

```text
Deposit successful.

Amount Deposited: ₹5000.00
New Balance: ₹15000.00
```

---

# 💸 Withdrawal Flow

```text id="p6n2rx"
Select Withdraw
      ↓
Enter Amount
      ↓
Validate Amount
      ↓
Check Balance
   ↙          ↘
Enough       Insufficient
  ↓              ↓
Withdraw      Reject
  ↓
Update Balance
  ↓
Record Transaction
```

---

# 🔄 Transfer Flow

```text id="m8q5zw"
Select Transfer
       ↓
Enter Recipient Account ID
       ↓
Find Recipient
       ↓
Enter Amount
       ↓
Validate Amount
       ↓
Check Balance
       ↓
Transfer Money
       ↓
Update Both Accounts
       ↓
Record Both Transactions
```

---

# 📜 Transaction History Example

```text id="d4y8qn"
========================================
        TRANSACTION HISTORY
========================================

1. [2026-08-18 19:20:10]
   DEPOSIT
   Amount: ₹5000.00
   Deposit successful.

2. [2026-08-18 19:25:30]
   WITHDRAW
   Amount: ₹2000.00
   Withdrawal successful.

3. [2026-08-18 19:30:45]
   TRANSFER_SENT
   Amount: ₹1000.00
   To: ACC1002

========================================

Current Balance: ₹12000.00
```

---

# ▶️ How to Run

## Prerequisites

Install:

* **Java JDK 8 or later**
* IntelliJ IDEA / Eclipse / VS Code (optional)
* Git (optional)

Check Java:

```bash
java -version
```

---

## Run Using an IDE

1. Clone or download the repository.
2. Open the project in your preferred Java IDE.
3. Navigate to:

```text
src/main/java/com/atminterface/Main.java
```

4. Run `Main.java`.
5. Enter one of the demo User IDs and PINs.
6. Use the ATM menu to perform transactions.

---

## Run Using Command Line

From the project directory, compile the source files:

```bash
javac -d out src/main/java/com/atminterface/*.java
```

Run the application:

```bash
java -cp out com.atminterface.Main
```

---

# 🧪 Testing Checklist

## Authentication

* [x] Valid User ID and PIN.
* [x] Invalid User ID.
* [x] Invalid PIN.
* [x] Failed login attempt tracking.
* [x] Access denied after 3 failed attempts.

## Deposit

* [x] Valid deposit.
* [x] Zero amount rejected.
* [x] Negative amount rejected.
* [x] Balance updated correctly.
* [x] Deposit recorded in transaction history.

## Withdrawal

* [x] Valid withdrawal.
* [x] Zero amount rejected.
* [x] Negative amount rejected.
* [x] Insufficient funds rejected.
* [x] Balance updated correctly.
* [x] Withdrawal recorded in transaction history.

## Transfer

* [x] Valid transfer.
* [x] Recipient account validation.
* [x] Non-existent recipient rejected.
* [x] Self-transfer rejected.
* [x] Insufficient funds rejected.
* [x] Sender balance updated.
* [x] Recipient balance updated.
* [x] Sender transaction recorded.
* [x] Recipient transaction recorded.

## Transaction History

* [x] Deposit displayed.
* [x] Withdrawal displayed.
* [x] Transfer sent displayed.
* [x] Transfer received displayed.
* [x] Empty transaction history handled.

## Menu

* [x] Transaction History option works.
* [x] Withdraw option works.
* [x] Deposit option works.
* [x] Transfer option works.
* [x] Quit option works.
* [x] Invalid menu input handled.

---

# 📚 Java Concepts Demonstrated

### Object-Oriented Programming

* Classes and Objects
* Encapsulation
* Constructors
* Methods
* Separation of responsibilities

### Collections

* `ArrayList<Account>`
* `ArrayList<Transaction>`

### Control Flow

* `if-else`
* `switch-case`
* `while` loops
* Validation loops

### Exception Handling

* Handling invalid numeric input
* Preventing application crashes
* Managing `Scanner` input safely

### Date and Time

* `LocalDateTime`
* Transaction timestamps

---

# 🎯 Learning Outcomes

Through this project, I practiced:

* Designing a multi-class Java application.
* Applying Object-Oriented Programming principles.
* Implementing encapsulation using private fields.
* Managing multiple accounts using collections.
* Implementing banking transaction logic.
* Handling deposits and withdrawals.
* Validating account balances.
* Implementing account-to-account transfers.
* Maintaining transaction history using `ArrayList`.
* Handling invalid console input.
* Using `switch-case` for menu-driven applications.
* Structuring a Java application using separation of responsibilities.

---

# 🚀 Future Enhancements

Possible improvements for future versions include:

* MySQL or SQLite database integration
* Persistent account balances
* Persistent transaction history
* Secure PIN/password hashing
* Account creation
* Account deletion
* Admin dashboard
* Daily withdrawal limits
* ATM cash availability management
* OTP-based authentication
* Email/SMS transaction notifications
* Receipt generation
* GUI-based ATM interface
* REST API integration
* Spring Boot backend

---

# 📌 Project Status

**Status:** Completed ✅

**Project Type:** Console Application

**Language:** Java

**Architecture:** Object-Oriented Design

**Internship:** Oasis Infobyte — Java Development

**Task:** Task 3 — ATM Interface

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

This project was developed as part of the **Oasis Infobyte Java Development Internship Program**.

The project demonstrates practical application of **Core Java, Object-Oriented Programming, collections, exception handling, input validation, and problem-solving** through a console-based ATM simulation.

---

## ⭐ Support

If you find this project useful for learning Java, consider giving the repository a ⭐.
