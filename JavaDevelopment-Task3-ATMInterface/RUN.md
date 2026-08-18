# Running the ATM Interface Project

This file contains quick instructions to compile and run the console-based ATM Interface in Java.

---

## Prerequisites
- **Java Development Kit (JDK)**: Ensure JDK 8 or higher is installed.
- **Java Command Verification**: Verify your Java setup by running these commands in your terminal:
  ```bash
  java -version
  javac -version
  ```

---

## Quick Start (Windows)
If you are on Windows, you can simply run the automated batch script:
1. Double-click the [`run.bat`](file:///d:/Projects/Oasis%20Infobyte/ATMInterface/run.bat) file in the root directory.
2. Alternatively, run it from PowerShell/CMD:
   ```cmd
   .\run.bat
   ```

---

## Manual Compilation and Execution

### Step 1: Compile the Project
Open a terminal in the root directory (`ATMInterface`) and compile all source files into a `bin` output folder:

```bash
# Compile source files to bin directory
javac -d bin src/main/java/com/atminterface/*.java
```

### Step 2: Run the Main Class
Execute the compiled byte-code with the classpath set to the `bin` directory:

```bash
# Run the application runner
java -cp bin com.atminterface.Main
```

---

## Demo Credentials

You can use the following preloaded credentials to log in:

| User ID | PIN | Account Holder |
| :--- | :--- | :--- |
| `user001` | `1234` | Poorna Kumar |
| `user002` | `2345` | Rahul Kumar |
| `user003` | `3456` | Ananya Rao |
