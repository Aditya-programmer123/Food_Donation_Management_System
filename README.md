# Food Bank Management System - Project README

## Project Overview
This is a comprehensive Food Bank Management System built with Java, JavaFX, and MySQL. The system helps food bank managers to:
- Add and update food items
- Track stock levels
- Monitor expiry dates
- Alert for low stock
- Record distribution to beneficiary families

## Project Structure
```
Java_Final/
├── src/
│   └── foodbank/
│       ├── config/
│       │   └── DBConnection.java          # Database connection management
│       ├── model/
│       │   ├── FoodBankManager.java       # Manager model
│       │   ├── Donor.java                 # Donor model
│       │   ├── FoodItem.java              # Food Item model
│       │   └── Beneficiary.java           # Beneficiary model
│       ├── dao/
│       │   ├── FoodBankManagerDAO.java    # Manager data access
│       │   ├── DonorDAO.java              # Donor data access
│       │   ├── FoodItemDAO.java           # Food Item data access
│       │   └── BeneficiaryDAO.java        # Beneficiary data access
│       └── ui/
│           ├── FoodBankApp.java           # Main application
│           ├── FoodItemScreen.java        # Food Items UI
│           ├── DonorScreen.java           # Donors UI
│           ├── BeneficiaryScreen.java     # Beneficiaries UI
│           └── DashboardScreen.java       # Dashboard UI
├── database/
│   └── FoodBankDB.sql                     # Database initialization script
├── lib/                                    # External libraries
│   └── mysql-connector-java-8.0.33.jar   # MySQL JDBC Driver
├── bin/                                    # Compiled class files (auto-created)
├── run.bat                                 # Windows batch script to run
├── run.sh                                  # Linux/Mac shell script to run
└── README.md                               # This file

## Prerequisites
1. **Java Development Kit (JDK)**: Version 11 or higher
2. **MySQL Server**: Version 5.7 or higher
3. **MySQL JDBC Driver**: mysql-connector-java-8.0.33.jar (already included)

## Installation & Setup

### Step 1: Install MySQL
- Download and install MySQL Server from https://dev.mysql.com/downloads/mysql/
- Start the MySQL service

### Step 2: Set MySQL Connection Details
- Edit `src/foodbank/config/DBConnection.java`
- Update the following if needed:
  - URL: "jdbc:mysql://localhost:3306/FoodBankDB"
  - USER: "root"
  - PASSWORD: "" (change if you have a MySQL password)

Example:
```java
private static final String URL = "jdbc:mysql://localhost:3306/FoodBankDB";
private static final String USER = "root";
private static final String PASSWORD = "your_password"; // Update this
```

### Step 3: Initialize Database
Open MySQL Command Line or MySQL Workbench and run:
```sql
-- Option 1: Run the entire SQL script
source database/FoodBankDB.sql;

-- Option 2: Or manually create database and execute:
CREATE DATABASE IF NOT EXISTS FoodBankDB;
USE FoodBankDB;
-- Then run the SQL commands from database/FoodBankDB.sql
```

Alternatively, use MySQL Workbench:
1. Open MySQL Workbench
2. File → Open SQL Script
3. Select `database/FoodBankDB.sql`
4. Execute the script

### Step 4: Verify JDBC Driver
- The file `lib/mysql-connector-java-8.0.33.jar` should be present
- If not, download it from https://dev.mysql.com/downloads/connector/j/

## How to Run

### Windows
```bash
run.bat
```

### Linux/Mac
```bash
chmod +x run.sh
./run.sh
```

### Manual Compilation and Execution
```bash
# Compile
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/config/DBConnection.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/model/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/dao/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/ui/*.java

# Run
java -cp bin:lib/mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
```

## Features

### Dashboard
- View total food items count
- View low stock items count (< 10 units)
- View items expiring soon (within 7 days)
- View total beneficiaries count
- Real-time alerts for stock and expiry issues

### Food Items Management
- Add new food items with donation details
- Update existing food items
- Delete food items
- View all food items
- Track expiry dates
- Monitor stock levels
- Low stock alerts

### Donors Management
- Add new donors
- Update donor information
- Delete donors
- View all donors
- Track donation history

### Beneficiaries Management
- Add new beneficiaries
- Update beneficiary information
- Delete beneficiaries
- View all beneficiaries
- Assign distributed items

### Alerts & Notifications
- **Low Stock Alert**: Items with stock < 10 units
- **Expiry Alert**: Items expiring within 7 days
- Real-time dashboard updates

## Database Schema

### Food_Bank_Manager
- Manager_ID (Primary Key)
- Name
- Contact
- Email
- Role

### Donor
- Donor_ID (Primary Key)
- Name
- Contact
- Gov_ID
- Address
- Manager_ID (Foreign Key)

### Food_Item
- Item_ID (Primary Key)
- Item_Name
- Quantity
- Expiry_Date
- Stock_Level
- Donation_Date
- Donor_ID (Foreign Key)

### Beneficiary
- Beneficiary_ID (Primary Key)
- Name
- Contact
- Gov_ID
- Address
- Item_ID (Foreign Key)

## Troubleshooting

### Issue: "Can't connect to MySQL server"
- Ensure MySQL service is running
- Check if URL, username, and password are correct in DBConnection.java
- Verify the database FoodBankDB exists

### Issue: "MySQL JDBC Driver not found"
- Ensure `lib/mysql-connector-java-8.0.33.jar` exists
- Check the CLASSPATH includes the JAR file

### Issue: "Class not found" during compilation
- Ensure all source files are in the correct directory structure
- Verify you're compiling from the project root directory

### Issue: JavaFX not found
- Ensure you're using JDK with JavaFX
- If using separate JavaFX SDK, add it to compile and run commands:
  ```bash
  --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml
  ```

## Sample Data
The database comes pre-populated with:
- 2 managers
- 2 donors
- 4 food items
- 3 beneficiaries

You can add more data using the application UI.

## Technologies Used
- **Language**: Java
- **GUI Framework**: JavaFX
- **Database**: MySQL
- **Connectivity**: JDBC (MySQL Connector)
- **Design Pattern**: DAO (Data Access Object) Pattern

## Future Enhancements
- Authentication and login system
- User role-based access control
- Distribution history and reports
- Email notifications for alerts
- CSV export functionality
- Advanced filtering and search
- Mobile app integration

## Support
For issues or questions, contact the development team.

## License
This project is part of the Food Bank Management initiative.
