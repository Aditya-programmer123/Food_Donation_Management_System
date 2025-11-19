#!/bin/bash
# Food Bank Management System - Compile and Run Script
# With JavaFX and MySQL JDBC support

echo "Compiling Java Source Files..."
cd "$(dirname "$0")"

# Set classpath
CLASSPATH="lib/mysql-connector-java-8.0.33.jar:src"

# Create bin directory if it doesn't exist
mkdir -p bin

# Check for JavaFX SDK
if [ -d "/opt/javafx-sdk-21" ]; then
    JAVAFX_PATH="/opt/javafx-sdk-21"
    echo "JavaFX SDK found at: $JAVAFX_PATH"
elif [ -d "$HOME/javafx-sdk-21" ]; then
    JAVAFX_PATH="$HOME/javafx-sdk-21"
    echo "JavaFX SDK found at: $JAVAFX_PATH"
elif [ -d "/usr/local/javafx-sdk-21" ]; then
    JAVAFX_PATH="/usr/local/javafx-sdk-21"
    echo "JavaFX SDK found at: $JAVAFX_PATH"
else
    echo "Note: JavaFX SDK not found. Attempting standard compilation..."
    JAVAFX_PATH=""
fi

# Compile all Java files
echo "Compiling source files..."

if [ -n "$JAVAFX_PATH" ]; then
    JAVAFX_OPTS="--module-path $JAVAFX_PATH/lib --add-modules javafx.controls,javafx.fxml"
    javac $JAVAFX_OPTS -d bin -cp $CLASSPATH src/foodbank/config/DBConnection.java
    javac $JAVAFX_OPTS -d bin -cp $CLASSPATH src/foodbank/model/*.java
    javac $JAVAFX_OPTS -d bin -cp $CLASSPATH src/foodbank/dao/*.java
    javac $JAVAFX_OPTS -d bin -cp $CLASSPATH src/foodbank/ui/*.java
else
    javac -d bin -cp $CLASSPATH src/foodbank/config/DBConnection.java
    javac -d bin -cp $CLASSPATH src/foodbank/model/*.java
    javac -d bin -cp $CLASSPATH src/foodbank/dao/*.java
    javac -d bin -cp $CLASSPATH src/foodbank/ui/*.java
fi

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    echo ""
    echo "If JavaFX errors occur, download JavaFX SDK:"
    echo "From: https://gluonhq.com/products/javafx/"
    echo "Extract to: /opt/javafx-sdk-21 or $HOME/javafx-sdk-21"
    exit 1
fi

echo "Compilation successful!"
echo ""
echo "Running Food Bank Management System..."
echo ""

# Run the application
if [ -n "$JAVAFX_PATH" ]; then
    java --module-path $JAVAFX_PATH/lib --add-modules javafx.controls,javafx.fxml -cp bin:lib/mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
else
    java -cp bin:lib/mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
fi
