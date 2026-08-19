# Running the Online Examination System

## Requirements

- Java 8 or newer
- Maven 3.8 or newer
- A desktop environment that supports Java Swing

## Command Line

Open PowerShell or a terminal in the project directory:

```powershell
cd "D:\Projects\Oasis Infobyte\OnlineExaminationSystem"
```

Compile the project:

```powershell
mvn clean compile
```

Start the application:

```powershell
java -cp target\classes com.onlineexam.Main
```

The Java Swing login window will open.

## Maven Execution

You can also start the application through Maven if the Maven Exec plugin is available:

```powershell
mvn compile exec:java -Dexec.mainClass=com.onlineexam.Main
```

## Running from an IDE

1. Import the `OnlineExaminationSystem` folder as a Maven project.
2. Wait for Maven dependencies and project indexing to finish.
3. Open `src/main/java/com/onlineexam/Main.java`.
4. Run the `main` method.
5. Do not run the individual frame classes directly; `Main` creates the shared services and starts the application flow.

## Demo Login

```text
Username: student
Password: student123
```

After logging in, update the profile if needed and select **START EXAM**.

## Application Flow

```text
Login
  -> Student Profile
  -> Start Exam
  -> Answer Questions
  -> Submit or Wait for Timer
  -> View Result
  -> Logout
```

## Clean Rebuild

To remove generated build files and compile again:

```powershell
mvn clean compile
```

Compiled classes are created in `target/classes`.

## Troubleshooting

### `mvn` is not recognized

Install Maven and add its `bin` directory to the system `PATH`. Confirm the installation with:

```powershell
mvn -version
java -version
```

### The application does not open a window

Run it on a machine with a graphical desktop session. This is a Java Swing desktop application and cannot display its UI in a headless terminal or server environment.

### Login fails

Use the demo credentials exactly as shown above. Accounts are stored in memory and are recreated each time the application starts.
