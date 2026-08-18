# Running the Online Train Reservation System

This document lists the commands and steps needed to build and run the project locally.

Prerequisites

- Java 17 (or compatible JDK) installed and `java`/`javac` on PATH.
- Maven installed and `mvn` on PATH.

Project layout (important files)

- `pom.xml` — Maven build file and dependencies
- `reservation.db` — SQLite database created in the project root after first run
- Main class: `com.reservation.Main`

1. Build the project

From the project root (where `pom.xml` lives):

```powershell
mvn -DskipTests package
```

This compiles the sources and produces `target/OnlineReservationSystem-1.0-SNAPSHOT.jar`.

2. Copy runtime dependencies (optional but recommended on Windows)

If you prefer running the app with the classpath including dependency jars, copy runtime dependencies to `target/dependency`:

```powershell
mvn dependency:copy-dependencies -DoutputDirectory=target/dependency -DincludeScope=runtime
```

3. Run the application (recommended)

Run with dependencies on the classpath (Windows PowerShell):

```powershell
java -cp "target/classes;target/dependency/*" com.reservation.Main
```

On Unix / macOS (bash):

```bash
java -cp 'target/classes:target/dependency/*' com.reservation.Main
```

Notes:

- The application initializes the SQLite DB (`reservation.db`) automatically on first run.
- The UI is a Swing desktop application; a login window will appear. Use the demo credentials:

```
Username: admin
Password: admin123
```

4. Run directly from the built jar (not including external dependencies)

The produced jar (`target/OnlineReservationSystem-1.0-SNAPSHOT.jar`) does not include external dependency jars by default. You can run it directly only if your classpath includes the sqlite JDBC jar. Example (PowerShell):

```powershell
java -cp "target/OnlineReservationSystem-1.0-SNAPSHOT.jar;path\to\sqlite-jdbc-3.42.0.0.jar" com.reservation.Main
```

Or use the `target/dependency/*` approach shown above.

5. Resetting or deleting the database

To reset application data, stop the app and delete the `reservation.db` file in the project root. On next run the database will be re-initialized with default sample data.

```powershell
del reservation.db
```

6. Clean build

```powershell
mvn clean
```

7. Troubleshooting

- If `java` fails with a `NoClassDefFoundError`, ensure you included `target/dependency/*` on the classpath (see step 2).
- If the SQLite JDBC connection fails, verify the dependency was copied and that `reservation.db` is writable.
- Check the console (stderr) for logged SQL errors — the UI will show user-friendly messages.

8. Running from an IDE (IntelliJ / Eclipse)

- Import the project as a Maven project.
- Ensure Java 17 is selected as the project SDK.
- Run the `com.reservation.Main` class from the IDE Run configuration.

9. Where to go next

- After confirming the app starts, log in and try the Main Menu → Make Reservation and Cancel Reservation flows.

If you want, I can add a Maven assembly/shade configuration to produce an executable "fat" jar that bundles dependencies for a single-file run. Ask me to add it and I will include the plugin configuration and run commands.
