@echo off
REM Food Bank Management System - JavaFX GUI Launcher
REM Runs the GUI application directly

cd /d "%~dp0"

REM Set JavaFX path
set JAVAFX_PATH=C:\javafx-sdk-21.0.9

if not exist "%JAVAFX_PATH%\lib" (
    echo Error: JavaFX SDK not found at %JAVAFX_PATH%
    pause
    exit /b 1
)

echo Starting Food Bank Management System...
echo.

REM Run the JavaFX GUI application
java --module-path "%JAVAFX_PATH%\lib" --add-modules javafx.controls,javafx.fxml -cp "bin;lib/mysql-connector-j-9.5.0.jar" foodbank.ui.FoodBankMainApp

pause
