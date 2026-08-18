@echo off
echo ========================================
echo       ATM INTERFACE RUNNER SCRIPT
echo ========================================
echo.

:: Check if javac is installed
where javac >nul 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] JDK (javac) was not found in your system PATH.
    echo Please make sure Java Development Kit (JDK) is installed and configured.
    echo.
    pause
    exit /b
)

echo Compiling Java source files...
if not exist bin mkdir bin
javac -d bin src/main/java/com/atminterface/*.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed. Please resolve the errors above.
    echo.
    pause
    exit /b
)

echo Compilation successful! Starting ATM Interface...
echo.
java -cp bin com.atminterface.Main
echo.
echo Process terminated.
pause
