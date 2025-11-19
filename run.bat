@echo off
REM Food Bank Management System - Compile and Run Script
REM With JavaFX and MySQL JDBC support

echo Compiling Java Source Files...
cd /d "%~dp0"

REM Set classpath with MySQL JDBC driver
set CLASSPATH=lib\mysql-connector-j-9.5.0.jar;src

REM Create bin directory if it doesn't exist
if not exist bin mkdir bin

REM Check for JavaFX SDK
if exist "C:\javafx-sdk-21.0.9" (
    set JAVAFX_PATH=C:\javafx-sdk-21.0.9
    echo JavaFX SDK found at: %JAVAFX_PATH%
) else if exist "C:\javafx-sdk-21" (
    set JAVAFX_PATH=C:\javafx-sdk-21
    echo JavaFX SDK found at: %JAVAFX_PATH%
) else if exist "C:\Program Files\javafx-sdk-21" (
    set JAVAFX_PATH=C:\Program Files\javafx-sdk-21
    echo JavaFX SDK found at: %JAVAFX_PATH%
) else (
    echo Note: JavaFX SDK not found. Attempting standard compilation...
    set JAVAFX_PATH=
)

REM Compile all Java files with JavaFX support
echo Compiling source files...
if defined JAVAFX_PATH (
    javac --module-path %JAVAFX_PATH%\lib --add-modules javafx.controls,javafx.fxml -d bin -cp %CLASSPATH% src\foodbank\config\DBConnection.java
) else (
    javac -d bin -cp %CLASSPATH% src\foodbank\config\DBConnection.java
)
if errorlevel 1 goto compfailed

if defined JAVAFX_PATH (
    javac --module-path %JAVAFX_PATH%\lib --add-modules javafx.controls,javafx.fxml -d bin -cp %CLASSPATH% src\foodbank\model\*.java
) else (
    javac -d bin -cp %CLASSPATH% src\foodbank\model\*.java
)
if errorlevel 1 goto compfailed

if defined JAVAFX_PATH (
    javac --module-path %JAVAFX_PATH%\lib --add-modules javafx.controls,javafx.fxml -d bin -cp %CLASSPATH% src\foodbank\dao\*.java
) else (
    javac -d bin -cp %CLASSPATH% src\foodbank\dao\*.java
)
if errorlevel 1 goto compfailed

if defined JAVAFX_PATH (
    javac --module-path %JAVAFX_PATH%\lib --add-modules javafx.controls,javafx.fxml -d bin -cp %CLASSPATH% src\foodbank\ui\*.java
) else (
    javac -d bin -cp %CLASSPATH% src\foodbank\ui\*.java
)
if errorlevel 1 goto compfailed

echo.
echo Compilation successful!
echo.
echo Running Food Bank Management System...
echo.

REM Run the application with JavaFX
if defined JAVAFX_PATH (
    java --module-path %JAVAFX_PATH%\lib --add-modules javafx.controls,javafx.fxml -cp bin;lib\mysql-connector-j-9.5.0.jar foodbank.ui.FoodBankApp
) else (
    java -cp bin;lib\mysql-connector-j-9.5.0.jar foodbank.ui.FoodBankApp
)

goto end

:compfailed
echo.
echo Compilation failed! Checking requirements...
echo.
echo Please ensure:
echo 1. Java is installed: run "java -version"
echo 2. MySQL JDBC driver is in lib\ folder
echo 3. All source files exist in src\foodbank\
echo.
pause
exit /b 1

:end
pause
