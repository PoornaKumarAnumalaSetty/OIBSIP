# 🚀 Digital Library Management System — Run Guide

This guide provides clear, step-by-step instructions and the exact commands required to run the **Digital Library Management System** (Spring Boot Backend + HTML/CSS/JS Frontend).

---

## 📋 Prerequisites

Before starting, ensure you have the following installed on your system:

* **Java Development Kit (JDK) 17** or later
* **Apache Maven** (configured in your system's PATH)
* **MySQL Server** (running on port `3306`)
* **Node.js** (recommended for running the frontend local server) or **Python**

---

## 🛠️ Step 1: Database Setup

The backend is configured to automatically create the database if it does not exist, but MySQL must be running.

1. **Start your local MySQL service**.
2. **Check Configuration**:
   Open [`src/main/resources/application.properties`](file:///d:/Projects/Oasis%20Infobyte/DigitalLibraryManagementSystem/src/main/resources/application.properties) and update the database username and password if they differ from the defaults:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/digital_library?createDatabaseIfNotExist=true&serverTimezone=UTC
   spring.datasource.username=YOUR_MYSQL_USERNAME  # Default: root
   spring.datasource.password=YOUR_MYSQL_PASSWORD  # Default: 1234
   ```

---

## ☕ Step 2: Running the Spring Boot Backend

Open your terminal in the **root directory** of the project (`DigitalLibraryManagementSystem/`) and run the following commands:

### 1. Build and Package the Application
Clean previous builds and package the application into a runnable JAR file:
```bash
# Clean and build with tests enabled
mvn clean package

# Or, build and bypass tests for faster compilation
mvn clean package -DskipTests
```

### 2. Run the Backend Server
You can run the backend in development mode directly via Maven, or run the packaged JAR file:

* **Option A: Development Run (Recommended)**
  ```bash
  mvn spring-boot:run
  ```

* **Option B: Run from Packaged JAR**
  ```bash
  java -jar target/digital-library-management-system-1.0.0.jar
  ```

> [!NOTE]
> The backend server will start and listen on **`http://localhost:8080`**. Keep this terminal open while running the application.

---

## 🌐 Step 3: Running the Frontend

The frontend is a static web application built with HTML, CSS, and Vanilla JavaScript. Due to modern browser security (CORS) and API integration rules, **it must be served through a local HTTP server** running on port **`5500`**.

Open a **new terminal** and navigate to the `frontend/` directory:

```powershell
cd frontend
```

Choose one of the following commands based on your installed environment:

### Option A: Using Node.js (Recommended)
You can run a local server instantly using `npx` without installing any packages globally:
```bash
# Using 'serve' package
npx serve -l 5500

# OR using 'http-server' package
npx http-server -p 5500 -c-1
```

### Option B: Using Python
If you have Python installed, run:
```bash
# Python 3.x
python -m http.server 5500
```

### Option C: Using PHP
If you have PHP installed, run:
```bash
php -S localhost:5500
```

### Option D: VS Code Live Server
If you use VS Code, you can install the **Live Server** extension, right-click [`frontend/index.html`](file:///d:/Projects/Oasis%20Infobyte/DigitalLibraryManagementSystem/frontend/index.html), and click **"Open with Live Server"** (ensure it starts on port `5500`).

> [!IMPORTANT]
> Once the server starts, open your web browser and navigate to:
> **`http://localhost:5500/index.html`** (or `http://127.0.0.1:5500/index.html`).

---

## 🔑 Demo Credentials

Once the applications are running, you can log in using these default credentials pre-loaded by the system:

### 👨‍💼 Administrator Account
* **Email**: `admin@library.com`
* **Password**: `admin123`
* **Access**: Full administration panel (manage books, members, issues, reservations, fines, queries).

### 👤 Student/User Account
* **Email**: `student@library.com`
* **Password**: `student123`
* **Access**: Book search, catalogue, borrowing, personal reservations, fines, contact form.

---

## 🔍 Troubleshooting

| Issue | Cause | Solution |
| :--- | :--- | :--- |
| **Database connection failure** | MySQL is not running or password is incorrect. | Start MySQL and verify credentials in [`application.properties`](file:///d:/Projects/Oasis%20Infobyte/DigitalLibraryManagementSystem/src/main/resources/application.properties). |
| **CORS / Connection errors in UI** | Frontend is running on a port other than `5500` or backend is stopped. | Ensure frontend server is started with the port specified as `5500` and the backend is running on `8080`. |
| **Port `8080` is already in use** | Another app is occupying the port. | Identify the process using port `8080` and stop it, or change the port in [`application.properties`](file:///d:/Projects/Oasis%20Infobyte/DigitalLibraryManagementSystem/src/main/resources/application.properties) by adding `server.port=8081` (remember to also update `API_BASE` in [`frontend/js/api.js`](file:///d:/Projects/Oasis%20Infobyte/DigitalLibraryManagementSystem/frontend/js/api.js)). |
