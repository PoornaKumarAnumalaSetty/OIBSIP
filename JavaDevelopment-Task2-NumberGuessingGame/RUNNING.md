# How to Run NumberGuessingGame

## Prerequisites
- Java JDK 8 or higher installed
- `java` and `javac` available in PATH
- Optional: Maven installed for Maven build/run

## Run with javac/java (Recommended)
Open PowerShell and run:

```powershell
cd "d:\Projects\Oasis Infobyte\NumberGuessingGame"

# Compile
javac -d out src/main/java/com/numberguessinggame/*.java

# Run
java -cp out com.numberguessinggame.Main
```

## Run with Maven
Open PowerShell and run:

```powershell
cd "d:\Projects\Oasis Infobyte\NumberGuessingGame"

# Compile
mvn clean compile

# Run using the compiled classes
java -cp target/classes com.numberguessinggame.Main
```

## Quick Usage
1. Choose difficulty:
   - 1 Easy (1-50, 10 attempts)
   - 2 Medium (1-100, 7 attempts)
   - 3 Hard (1-200, 5 attempts)
2. Enter guesses until you win or attempts end.
3. Type `Y` to play again or `N` to quit and view final summary.

## Troubleshooting
- If `javac` or `java` is not recognized, install JDK and restart terminal.
- If VS Code shows Java package warnings, run:
  - Command Palette -> Java: Clean Java Language Server Workspace
  - Reload VS Code window
