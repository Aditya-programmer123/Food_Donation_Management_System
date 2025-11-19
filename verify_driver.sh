#!/bin/bash
# Script to verify MySQL JDBC driver exists

echo ""
echo "========================================"
echo "MySQL JDBC Driver Verification"
echo "========================================"
echo ""

if [ -f "lib/mysql-connector-java-8.0.33.jar" ]; then
    echo "[✓] MySQL JDBC Driver found!"
    echo "Location: lib/mysql-connector-java-8.0.33.jar"
    echo ""
    echo "You're ready to compile and run the application."
    echo ""
else
    echo "[✗] MySQL JDBC Driver NOT found!"
    echo ""
    echo "Please download and place the driver:"
    echo ""
    echo "1. Visit: https://dev.mysql.com/downloads/connector/j/"
    echo "2. Download: mysql-connector-java-8.0.33.jar"
    echo "3. Place file in: lib/ folder"
    echo "4. Verify folder: lib/mysql-connector-java-8.0.33.jar"
    echo ""
    echo "Or if you don't want to download manually, try:"
    echo "  - Extract the JAR from any downloaded ZIP file"
    echo "  - Copy to the lib/ folder"
    echo ""
fi
