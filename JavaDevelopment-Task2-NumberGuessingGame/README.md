# 🎯 Number Guessing Game

A **console-based Number Guessing Game** developed using **Core Java** as part of the **Oasis Infobyte Java Development Internship**.

The game generates a random number within a selected range, and the player attempts to guess it within a limited number of attempts. After each valid guess, the game provides a **"Too High!"**, **"Too Low!"**, or **"Correct!"** hint.

The application also supports **multiple rounds, difficulty levels, attempt tracking, score tracking, and input validation**.

---

## 📌 Project Overview

The Number Guessing Game is designed to demonstrate fundamental Java programming concepts through an interactive console application.

At the beginning of each round, the system generates a random number based on the selected difficulty. The player enters guesses until the correct number is found or the maximum number of attempts is reached.

After each round, the player can choose to play again, and the application maintains a summary of previous rounds.

---

## ✨ Features

### 🎲 Random Number Generation

- Generates a new random number at the beginning of every round.
- Uses Java's `Random` class.
- The generated number is never revealed until the player wins or loses.

### 🎚️ Difficulty Levels

The game provides three difficulty levels:

| Difficulty | Number Range | Maximum Attempts |
| ---------- | -----------: | ---------------: |
| 🟢 Easy    |       1 – 50 |               10 |
| 🟡 Medium  |      1 – 100 |                7 |
| 🔴 Hard    |      1 – 200 |                5 |

### 🔢 Guess Feedback

After every valid guess, the application displays:

```text
Too High!
```

```text
Too Low!
```

or:

```text
Correct!
```

### 📊 Attempt Tracking

The current attempt and maximum attempts are displayed throughout the round.

Example:

```text
Attempt 3 of 7
Enter your guess:
```

### 🏆 Win Detection

When the player guesses the correct number:

```text
Correct!

You guessed the number in 4 attempts.
```

The game displays the winning result and ends the current round.

### ❌ Loss Detection

If the player reaches the maximum number of attempts without finding the number:

```text
YOU LOST!

The correct number was: 73
```

The correct number is revealed after the round ends.

### 🔄 Multiple Rounds

After each round, the player can choose:

```text
Would you like to play again? (Y/N):
```

A new random number is generated for every new round.

### 📈 Score Tracking

The application tracks results across multiple rounds.

Example:

```text
Round 1 — Medium — guessed in 4 attempts
Round 2 — Easy — guessed in 3 attempts
Round 3 — Hard — lost after 5 attempts
```

At the end of the game, a final summary is displayed.

### 🛡️ Input Validation

The application handles:

- Non-numeric input
- Empty input
- Invalid difficulty choices
- Out-of-range guesses
- Invalid Play Again responses

The application does not crash because of invalid user input.

---

# 🛠️ Technologies Used

- **Java**
- **Core Java**
- `java.util.Random`
- `java.util.Scanner`
- `ArrayList`
- Loops
- Conditional statements
- Methods
- Exception handling
- Object-Oriented Programming

No external libraries are required.

---

# 🏗️ Project Architecture

The project uses a simple Object-Oriented structure:

```text
Main.java
   │
   ▼
Game.java
   │
   ├── Difficulty.java
   │
   └── RoundResult.java
```

### Main.java

Responsible for starting the application and initiating the game.

### Game.java

Responsible for:

- Starting rounds
- Generating random numbers
- Processing guesses
- Managing attempts
- Determining win/loss
- Managing multiple rounds
- Tracking scores

### Difficulty.java

An enum containing the available difficulty levels and their configuration.

```text
EASY
MEDIUM
HARD
```

Each difficulty defines:

- Minimum number
- Maximum number
- Maximum attempts

### RoundResult.java

Stores the result of each completed round, including:

- Round number
- Difficulty
- Attempts used
- Win/loss status

---

# 📂 Project Structure

```text
NumberGuessingGame/
│
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── numberguessinggame/
                    │
                    ├── Main.java
                    ├── Game.java
                    ├── Difficulty.java
                    └── RoundResult.java
```

---

# 🎮 Game Rules

## Easy

```text
Range: 1 – 50
Attempts: 10
```

## Medium

```text
Range: 1 – 100
Attempts: 7
```

## Hard

```text
Range: 1 – 200
Attempts: 5
```

The player wins by guessing the randomly generated number before the maximum number of attempts is reached.

---

# 🔄 Game Flow

```text
Start Application
       ↓
Choose Difficulty
       ↓
Generate Random Number
       ↓
Enter Guess
       ↓
Validate Input
       ↓
Compare Guess
   ↙       ↓       ↘
Too Low  Correct  Too High
   ↓       ↓         ↓
Continue   Win     Continue
              \
               ↓
        Attempts Remaining?
             ↙      ↘
           Yes       No
            ↓         ↓
       Guess Again  You Lost
            \         /
             ↓       ↓
            Round Result
                 ↓
          Play Again?
            ↙      ↘
          Yes       No
           ↓         ↓
       New Round  Final Summary
```

---

# 🖥️ Sample Console Output

```text
========================================
       NUMBER GUESSING GAME
========================================

Choose Difficulty:

1. Easy   (1–50, 10 attempts)
2. Medium (1–100, 7 attempts)
3. Hard   (1–200, 5 attempts)

Enter your choice: 2

----------------------------------------
Starting New Round
Difficulty: Medium
Range: 1–100
Maximum Attempts: 7
----------------------------------------

Attempt 1 of 7
Enter your guess: 50
Too Low!

Attempt 2 of 7
Enter your guess: 75
Too High!

Attempt 3 of 7
Enter your guess: 63
Too Low!

Attempt 4 of 7
Enter your guess: 69
Correct!

========================================
             YOU WON!
========================================

Correct Number : 69
Attempts Used  : 4
Difficulty     : Medium

Round 1 — Medium — guessed in 4 attempts

Would you like to play again? (Y/N): n

========================================
          FINAL GAME SUMMARY
========================================

Round 1 — Medium — guessed in 4 attempts

----------------------------------------
Total Rounds : 1
Rounds Won   : 1
Rounds Lost  : 0
----------------------------------------

Thanks for playing!
========================================
```

---

# ▶️ How to Run

## Prerequisites

Install:

- Java JDK 8 or later
- IntelliJ IDEA / Eclipse / VS Code (optional)
- Git (optional, for repository management)

Verify Java installation:

```bash
java -version
```

---

## Run Using an IDE

1. Clone or download the repository.
2. Open the project in your Java IDE.
3. Navigate to:

```text
src/main/java/com/numberguessinggame/Main.java
```

4. Run `Main.java`.
5. Follow the instructions displayed in the console.

---

## Run Using Command Line

Navigate to the Java source directory and compile:

```bash
javac -d out src/main/java/com/numberguessinggame/*.java
```

Then run:

```bash
java -cp out com.numberguessinggame.Main
```

---

# 🧪 Testing Checklist

## Difficulty Selection

- [x] Easy difficulty works.
- [x] Medium difficulty works.
- [x] Hard difficulty works.
- [x] Invalid difficulty selection is rejected.

## Guessing

- [x] Random number is generated.
- [x] Correct guess is detected.
- [x] Too High response works.
- [x] Too Low response works.
- [x] Attempt counter works.
- [x] Maximum attempts are enforced.
- [x] Out-of-range guesses are rejected.
- [x] Invalid text input is handled.

## Winning

- [x] Correct number ends the round.
- [x] Attempts used are displayed.
- [x] Winning result is recorded.

## Losing

- [x] Maximum attempts end the round.
- [x] "You Lost!" message is displayed.
- [x] Correct number is revealed.
- [x] Losing result is recorded.

## Multiple Rounds

- [x] Play Again functionality works.
- [x] New random number is generated.
- [x] Round number increments.
- [x] Difficulty can be selected again.
- [x] Score is tracked across rounds.

## Final Summary

- [x] Total rounds displayed.
- [x] Total wins displayed.
- [x] Total losses displayed.
- [x] Round-by-round results displayed.

---

# 📚 Concepts Demonstrated

This project demonstrates practical use of:

### Core Java

- Variables and data types
- Conditional statements
- Loops
- Methods
- Input handling
- Random number generation

### Object-Oriented Programming

- Classes and objects
- Encapsulation
- Constructors
- Enums
- Separation of responsibilities

### Java Collections

- `ArrayList`
- Storing multiple round results

### Exception Handling

- Handling invalid user input
- Preventing application crashes
- Managing `Scanner` input safely

---

# 🎯 Learning Outcomes

Through this project, I practiced:

- Building a complete console-based Java application.
- Using `Random` for random number generation.
- Using `Scanner` for user input.
- Designing loops and conditional logic.
- Implementing input validation.
- Applying Object-Oriented Programming principles.
- Using enums to represent difficulty levels.
- Tracking application state across multiple rounds.
- Using `ArrayList` to store game results.
- Handling invalid user input gracefully.
- Structuring a Java project into multiple classes.

---

# 🚀 Future Enhancements

Possible improvements include:

- Graphical User Interface using Java Swing
- Persistent leaderboard
- Player profiles
- High-score tracking
- Timer-based challenges
- Multiplayer mode
- Difficulty customization
- Database-backed score storage
- Sound effects
- Game statistics and analytics

---

# 📌 Project Status

**Status:** Completed ✅

**Project Type:** Console Application

**Language:** Java

**Internship:** Oasis Infobyte — Java Development

**Task:** Task 2 — Number Guessing Game

---

# 👨‍💻 Author

## ANUMALA SETTY POORNA KUMAR

**Java Developer Intern — Oasis Infobyte**

B.Tech — Computer Science / Artificial Intelligence & Machine Learning

### Areas of Interest

- Java Development
- Backend Development
- Software Engineering
- Database Systems
- Artificial Intelligence & Machine Learning

---

# 📜 Internship

This project was developed as part of the **Oasis Infobyte Java Development Internship Program**.

The project demonstrates practical application of Core Java, Object-Oriented Programming, input validation, exception handling, and problem-solving concepts.

---

## ⭐ Support

If you find this project useful for learning Java, consider giving the repository a ⭐.
