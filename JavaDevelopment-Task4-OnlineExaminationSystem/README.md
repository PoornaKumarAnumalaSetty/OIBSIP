# Online Examination System

A **GUI-based Online Examination System built using Java Swing and Object-Oriented Programming (OOP)** as part of the **Oasis Infobyte Java Development Internship — Task 4**.

The application provides a complete examination workflow where students can log in, update their profile, take a timed MCQ-based examination, navigate between questions, submit their exam, view detailed results, and log out.

---

## 📌 Project Description

The **Online Examination System** is a desktop-based Java Swing application designed to simulate an online examination environment.

The system uses an in-memory approach for storing users, questions, and examination-session data, so no external database is required.

The application follows a clean separation of responsibilities using:

- **Model** — Represents application data.
- **Service** — Handles authentication, questions, exam logic, and result calculation.
- **UI** — Provides the graphical user interface using Java Swing.

---

## ✨ Features

### 🔐 Login

- Username and password authentication.
- Input validation.
- Invalid credential handling.
- Demo student account.
- Secure password input using `JPasswordField`.

### 👤 Student Profile

- View logged-in username.
- Update display name.
- Change password before starting the examination.
- Password confirmation validation.
- Logout before starting the examination.

### 📝 Online Examination

- MCQ-based examination.
- Four options for every question.
- One question displayed at a time.
- Randomized question order.
- Next and Previous navigation.
- Previously selected answers are restored when navigating.
- Question counter showing `Question X of Y`.

### ⏱️ Countdown Timer

- 30-minute default examination duration.
- Timer displayed in `MM:SS` format.
- Implemented using `javax.swing.Timer`.
- Timer continues while navigating questions.
- Automatic submission when the timer reaches `00:00`.
- Timer stops immediately after submission.

### 📤 Examination Submission

- Manual submission with confirmation.
- Warning when unanswered questions remain.
- Automatic submission when time expires.
- Window-close protection during an active examination.
- Current answers are preserved before submission.

### 📊 Result

Displays:

- Total questions.
- Correct answers.
- Incorrect answers.
- Unanswered questions.
- Score.
- Time taken.
- Time allowed.
- Question-by-question answer breakdown.
- Student's selected answer.
- Correct answer.

### 🚪 Logout

- Logout from the profile screen.
- Logout from the result screen.
- Clears the current examination session.
- Stops any active timer.
- Returns to the login screen.
- Allows another student to log in.

---

## 🛠️ Technologies Used

| Technology                         | Purpose                                    |
| ---------------------------------- | ------------------------------------------ |
| Java                               | Core programming language                  |
| Java Swing                         | GUI development                            |
| OOP                                | Application architecture                   |
| CardLayout / Swing Layout Managers | Screen and component organization          |
| JRadioButton                       | MCQ options                                |
| ButtonGroup                        | Single-option selection                    |
| JOptionPane                        | Dialogs and confirmations                  |
| javax.swing.Timer                  | Countdown timer                            |
| Collections                        | Question randomization and data management |
| Java Collections Framework         | In-memory session and question handling    |

**Database:** Not required. User accounts, questions, and exam-session information are maintained in memory using Java objects and collections.

---

## 🏗️ Architecture

The application follows a simple **Model–Service–UI** architecture.

```text
                    ┌─────────────────────┐
                    │       Main          │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    LoginFrame       │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │ Authentication      │
                    │ Service             │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   ProfileFrame      │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │     ExamFrame       │
                    │                     │
                    │ Questions           │
                    │ Navigation          │
                    │ Answer Storage      │
                    │ Countdown Timer     │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    ExamService      │
                    │ Result Calculation  │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    ResultFrame      │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │      Logout         │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    LoginFrame       │
                    └─────────────────────┘
```

---

## 📁 Project Structure

```text
OnlineExaminationSystem/
│
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── onlineexam/
                    │
                    ├── Main.java
                    │
                    ├── model/
                    │   ├── User.java
                    │   ├── Question.java
                    │   └── ExamResult.java
                    │
                    ├── service/
                    │   ├── AuthenticationService.java
                    │   ├── QuestionService.java
                    │   └── ExamService.java
                    │
                    └── ui/
                        ├── LoginFrame.java
                        ├── ProfileFrame.java
                        ├── ExamFrame.java
                        └── ResultFrame.java
```

---

## 📦 Package Structure

### `com.onlineexam`

Contains the application's entry point.

```text
Main.java
```

Responsible for starting the application on the Swing Event Dispatch Thread.

---

### `com.onlineexam.model`

Contains the application's data models.

#### `User.java`

Represents a student account.

```text
username
password
displayName
```

#### `Question.java`

Represents an MCQ.

```text
questionNumber
questionText
optionA
optionB
optionC
optionD
correctOption
```

#### `ExamResult.java`

Stores the result of an examination.

```text
totalQuestions
correctAnswers
incorrectAnswers
unansweredQuestions
score
timeTaken
```

---

### `com.onlineexam.service`

Contains the application's business logic.

#### `AuthenticationService.java`

Handles:

- User authentication.
- User lookup.
- Display name updates.
- Password updates.

#### `QuestionService.java`

Handles:

- Question bank.
- MCQ creation.
- Question retrieval.
- Random question ordering.

#### `ExamService.java`

Handles:

- Exam session logic.
- Answer evaluation.
- Score calculation.
- Correct/incorrect/unanswered counts.
- Time calculations.
- Exam result creation.

---

### `com.onlineexam.ui`

Contains the Swing graphical user interface.

#### `LoginFrame.java`

Provides the login interface.

#### `ProfileFrame.java`

Allows the student to update profile information and start the examination.

#### `ExamFrame.java`

Provides:

- MCQ display.
- Answer selection.
- Navigation.
- Countdown timer.
- Submission.
- Window-close protection.

#### `ResultFrame.java`

Displays the final examination result and answer breakdown.

---

## 👨‍🎓 Demo Credentials

Use the following credentials to test the application:

```text
Username: student
Password: student123
Display Name: Poorna Kumar
```

> These are demo credentials intended only for testing the application.

---

## 📝 Sample Exam Questions

The application contains at least 10 MCQs covering Java, OOP, Collections, JDBC, SQL, Exception Handling, Inheritance, Interfaces, and related programming concepts.

Example:

### Question 1

**Which keyword is used to inherit a class in Java?**

```text
A. implements
B. extends
C. inherits
D. super
```

**Correct Answer:** B. extends

### Question 2

**Which collection does not allow duplicate elements?**

```text
A. List
B. ArrayList
C. Set
D. Vector
```

**Correct Answer:** C. Set

### Question 3

**Which method is the entry point of a Java application?**

```text
A. start()
B. run()
C. main()
D. execute()
```

**Correct Answer:** C. main()

Additional questions cover:

- OOP principles
- Polymorphism
- Interfaces
- Exception handling
- Java Strings
- Collections
- JVM
- JDBC
- SQL basics
- Inheritance

Questions are randomized at the beginning of each examination session.

---

## 🔄 Application Flow

```text
Application Starts
        ↓
Login Screen
        ↓
Enter Credentials
        ↓
Authentication
        ↓
Profile Screen
        ↓
Update Profile (Optional)
        ↓
Start Examination
        ↓
Question 1
        ↓
Next / Previous
        ↓
Question 2
        ↓
...
        ↓
Final Question
        ↓
Manual Submit
       OR
Timer Reaches 00:00
        ↓
Exam Submission
        ↓
Result Screen
        ↓
Logout
        ↓
Login Screen
```

---

## ⏱️ Examination Timer

The examination has a default duration of:

```text
30 minutes
```

Internally:

```text
30 × 60 = 1800 seconds
```

The timer is implemented using:

```java
javax.swing.Timer
```

Example:

```text
Time Remaining: 29:59
Time Remaining: 29:58
Time Remaining: 29:57
...
Time Remaining: 00:01
Time Remaining: 00:00
```

When the timer reaches zero, the examination is automatically submitted.

---

## 📊 Scoring System

The examination uses a simple scoring system:

```text
Correct Answer   = 1 mark
Incorrect Answer = 0 marks
Unanswered       = 0 marks
```

There is no negative marking.

For example:

```text
Total Questions : 10
Correct         : 7
Incorrect       : 2
Unanswered      : 1

Score           : 7 / 10
```

Unanswered questions are tracked separately even though they contribute zero marks.

---

## ⏳ Time Calculation

The application records:

```text
Exam Start Time
Submission Time
```

and calculates the actual time taken.

Example:

```text
Time Allowed : 30:00
Time Taken   : 12:34
```

If the timer expires:

```text
Time Allowed : 30:00
Time Taken   : 30:00
```

---

## 🛡️ Exam Safety

The application protects the active examination from accidental termination.

If the student attempts to close the examination window, a confirmation dialog is displayed.

```text
Are you sure you want to quit?

Your current examination will be submitted/ended if you quit.
```

If the student chooses **NO**, the examination continues.

If the student chooses **YES**, the current examination is submitted and the result is displayed.

The active Swing timer is stopped when the examination ends.

---

## 🔐 Session Management

The current examination session maintains information such as:

```text
Current User
Current Questions
Current Question Index
Selected Answers
Exam Start Time
Remaining Time
Exam Result
```

When the student logs out:

- Current exam data is cleared.
- Selected answers are cleared.
- Question index is reset.
- Timer state is reset.
- Previous result is not automatically reopened.
- A new student can log in.

---

## 🖥️ Requirements

To run this project, install:

- Java JDK 8 or higher.
- Any Java IDE such as:
  - IntelliJ IDEA
  - Eclipse
  - NetBeans
  - VS Code with Java extensions

No database server is required.

No external GUI framework is required.

---

## ▶️ How to Run

### Option 1 — Using an IDE

1. Clone or download the project.
2. Open the project in your preferred Java IDE.
3. Make sure the JDK is configured.
4. Locate:

```text
src/main/java/com/onlineexam/Main.java
```

5. Run `Main.java`.
6. The Login screen will appear.
7. Use the demo credentials:

```text
Username: student
Password: student123
```

---

### Option 2 — Command Line

Navigate to the project directory.

Compile the Java files:

```bash
javac -d out src/main/java/com/onlineexam/*.java src/main/java/com/onlineexam/model/*.java src/main/java/com/onlineexam/service/*.java src/main/java/com/onlineexam/ui/*.java
```

Run the application:

```bash
java -cp out com.onlineexam.Main
```

---

## 🧪 Testing Checklist

### Login

- [ ] Valid username/password.
- [ ] Invalid username.
- [ ] Invalid password.
- [ ] Empty username.
- [ ] Empty password.
- [ ] Successful login opens ProfileFrame.

### Profile

- [ ] Display name can be changed.
- [ ] Password can be changed.
- [ ] Password confirmation works.
- [ ] Password mismatch is rejected.
- [ ] Empty display name is rejected.
- [ ] Empty password is rejected.
- [ ] Start Exam works.
- [ ] Logout works.

### Examination

- [ ] Questions display one at a time.
- [ ] Four radio buttons appear.
- [ ] Only one option can be selected.
- [ ] Next works.
- [ ] Previous works.
- [ ] Previous is disabled on the first question.
- [ ] Next is disabled on the last question.
- [ ] Question counter updates.
- [ ] Previously selected answers are restored.
- [ ] Questions are randomized between exam sessions.

### Timer

- [ ] Timer starts at 30:00.
- [ ] Timer decreases every second.
- [ ] Timer remains visible.
- [ ] Timer uses MM:SS format.
- [ ] Timer stops after submission.
- [ ] Timer reaches 00:00 correctly.
- [ ] Automatic submission occurs at zero.
- [ ] No timer continues after leaving the examination.

### Manual Submission

- [ ] Confirmation dialog appears.
- [ ] NO continues the examination.
- [ ] YES submits the examination.
- [ ] Unanswered question warning appears when applicable.
- [ ] Current answer is saved before submission.

### Window Close

- [ ] Clicking X during the exam shows confirmation.
- [ ] NO keeps the exam open.
- [ ] YES submits/ends the exam.
- [ ] Timer stops after submission.
- [ ] Result is displayed after submitting.

### Results

- [ ] Score is calculated correctly.
- [ ] Correct answers are counted.
- [ ] Incorrect answers are counted.
- [ ] Unanswered questions are counted.
- [ ] Time taken is displayed.
- [ ] Answer breakdown is displayed.
- [ ] Correct answers are identified.
- [ ] Incorrect answers are identified.
- [ ] Unanswered questions are identified.

### Logout

- [ ] Logout returns to LoginFrame.
- [ ] Previous exam session is cleared.
- [ ] Timer does not continue.
- [ ] Previous result is not reopened automatically.
- [ ] A new login can start a fresh examination.

---

## 💡 OOP Concepts Used

The project demonstrates several Object-Oriented Programming concepts.

### Encapsulation

Model fields are kept private and accessed through methods.

```java
private String username;
private String password;
private String displayName;
```

### Abstraction

Business logic is separated into service classes such as:

```text
AuthenticationService
QuestionService
ExamService
```

### Composition

UI classes work with model and service objects rather than keeping all application data in one class.

### Separation of Concerns

The application separates:

```text
Data       → Model
Logic      → Service
Interface  → UI
```

This makes the application easier to understand, maintain, and extend.

---

## 🧹 Code Quality

The project follows these development practices:

- Meaningful class and variable names.
- Private model fields.
- Constructors and getters/setters where appropriate.
- Separation of UI and business logic.
- No absolute positioning.
- Swing layout managers are used.
- `SwingUtilities.invokeLater()` is used for application startup.
- `javax.swing.Timer` is used for the countdown.
- Active timers are stopped after submission.
- Passwords are handled using `JPasswordField`.
- No passwords are printed to the console.
- No unnecessary database dependency.
- No unnecessary static global state.

---

## 🚀 Future Enhancements

The current application uses in-memory data for simplicity. It can be extended with:

- Database integration using MySQL/PostgreSQL.
- Student registration.
- Admin login.
- Admin question management.
- Multiple examinations.
- Subject-wise examinations.
- Difficulty-based questions.
- Larger randomized question pools.
- Negative marking.
- Exam scheduling.
- Student performance analytics.
- Persistent student profiles.
- Examination history.
- PDF result generation.
- Exportable result reports.
- Online deployment.
- Role-based access control.
- Secure password hashing.
- Leaderboards and rankings.

---

## 🎓 Internship Information

**Program:** Oasis Infobyte Java Development Internship

**Task:** Task 4 — Online Examination System

**Application Type:** Desktop GUI Application

**Language:** Java

**GUI Framework:** Java Swing

**Architecture:** Model–Service–UI

---

## 📄 License

This project was developed for educational and internship purposes as part of the Oasis Infobyte Java Development Internship.

---

## 👨‍💻 Author

**Poorna Kumar**

Computer Science Engineering — AI & ML

Developed as part of the **Oasis Infobyte Java Development Internship**.
