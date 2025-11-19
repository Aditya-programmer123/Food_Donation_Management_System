# Food Bank Management System - Installation Guide

## Step 1: Download MySQL JDBC Driver

### Option 1: Download Directly
1. Visit: https://dev.mysql.com/downloads/connector/j/
2. Download: `mysql-connector-java-8.0.33.jar` (Platform Independent)
3. Place the JAR file in the `lib/` folder of your project

### Option 2: If JAR is already in lib/ folder
The project should work as-is with the included JDBC driver.

## Step 2: MySQL Database Setup

### Create Database and Tables
1. Open MySQL Command Line Client or MySQL Workbench
2. Copy and paste the entire content from `database/FoodBankDB.sql`
3. Execute the script

### Or using MySQL Command Line:
```bash
mysql -u root -p
```
Then execute:
```sql
source database/FoodBankDB.sql;
```

## Step 3: Update Database Connection (if needed)

If your MySQL setup is different from defaults:

1. Open: `src/foodbank/config/DBConnection.java`
2. Update these lines:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/FoodBankDB";
   private static final String USER = "root";
   private static final String PASSWORD = ""; // Add password if you have one
   ```

## Step 4: Verify Setup

### Test Database Connection:
1. Ensure MySQL service is running
2. Run the application
3. Check console for message: "Database connection successful!"

## Step 5: Run the Application

### Windows:
```bash
run.bat
```

### Linux/Mac:
```bash
bash run.sh
```

### Manual:
```bash
# Navigate to project directory
cd Java_Final

# Compile
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar;src src/foodbank/config/DBConnection.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar;src src/foodbank/model/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar;src src/foodbank/dao/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar;src src/foodbank/ui/*.java

# Run
java -cp bin;lib/mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
```

## Troubleshooting

| Problem | Solution |
|---------|----------|
| "Can't load MySQL driver" | Ensure JAR is in lib/ folder and classpath is correct |
| "Access denied for user 'root'" | Check MySQL password in DBConnection.java |
| "Unknown database 'FoodBankDB'" | Run the SQL script to create database |
| "Port 3306 already in use" | Check MySQL port or stop conflicting service |
| Blank application window | Database might not be initialized |

## Default Sample Data

After running the setup script, the database includes:
- **Managers**: John Manager, Jane Smith
- **Donors**: ABC Foods Ltd, XYZ Charity Organization
- **Food Items**: Rice, Dal, Oil, Sugar with sample stock levels
- **Beneficiaries**: 3 sample families

## Minimum Java Version Required
Java 11 or higher

## System Requirements
- RAM: 512 MB minimum
- Disk Space: 100 MB
- MySQL Server: 5.7+

## Next Steps
1. Run the application using run.bat (Windows) or run.sh (Linux/Mac)
2. Use the Dashboard to view system overview
3. Manage food items, donors, and beneficiaries
4. Monitor alerts for low stock and expiring items
