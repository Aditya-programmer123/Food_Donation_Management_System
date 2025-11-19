# SETUP GUIDE - Food Bank Management System

## ✅ QUICK START (5 Minutes)

### Prerequisites
- Java 11+ installed
- MySQL Server installed and running
- 100 MB free disk space

### Step 1: Verify MySQL is Running
```
Windows: Services → MySQL80 (or your version)
Linux: sudo systemctl status mysql
Mac: brew services list | grep mysql
```

### Step 2: Create Database
Open MySQL Command Line and run:
```sql
source database/FoodBankDB.sql;
-- or paste entire content of database/FoodBankDB.sql file
```

### Step 3: Run Application
**Windows:**
```bash
run.bat
```

**Linux/Mac:**
```bash
bash run.sh
```

---

## 📋 DETAILED SETUP GUIDE

### Phase 1: System Preparation

#### Install Java 11+
```bash
# Check Java version
java -version

# If not installed, download from:
# https://www.oracle.com/java/technologies/downloads/
```

#### Install MySQL Server
- Download: https://dev.mysql.com/downloads/mysql/
- For Windows: Run MSI installer
- For Linux: `sudo apt-get install mysql-server`
- For Mac: `brew install mysql`

#### Start MySQL Service
**Windows:**
```bash
# Open Services and start MySQL80
# OR via Command Prompt (as Administrator):
net start MySQL80
```

**Linux:**
```bash
sudo systemctl start mysql
sudo systemctl enable mysql
```

**Mac:**
```bash
brew services start mysql
```

### Phase 2: Database Setup

#### Open MySQL Client
```bash
# Via Command Line
mysql -u root -p

# Via MySQL Workbench (GUI)
# File → New SQL Tab
```

#### Create Database and Tables
```sql
-- Method 1: Using source command (recommended)
source database/FoodBankDB.sql;

-- Method 2: Paste all SQL commands from database/FoodBankDB.sql
-- Then press Enter/Execute
```

#### Verify Database Creation
```sql
SHOW DATABASES;
USE FoodBankDB;
SHOW TABLES;
SELECT COUNT(*) FROM Food_Bank_Manager;
```

### Phase 3: Configure Application

#### Check/Update Database Connection
File: `src/foodbank/config/DBConnection.java`

Default settings (no changes needed if MySQL uses defaults):
```java
private static final String URL = "jdbc:mysql://localhost:3306/FoodBankDB";
private static final String USER = "root";
private static final String PASSWORD = ""; // Add password if set
```

#### If MySQL uses different settings:
```java
// Example: If MySQL password is "MyPassword123"
private static final String PASSWORD = "MyPassword123";

// Example: If MySQL is on port 3307
private static final String URL = "jdbc:mysql://localhost:3307/FoodBankDB";

// Example: If MySQL username is "foodbank_user"
private static final String USER = "foodbank_user";
```

### Phase 4: Compile and Run

#### Option A: Using Batch File (Windows)
```bash
cd C:\Users\Aditya\OneDrive\Desktop\Java_Final
run.bat
```

#### Option B: Using Shell Script (Linux/Mac)
```bash
cd ~/Desktop/Java_Final
bash run.sh
```

#### Option C: Using ANT Build Tool
```bash
# Install ANT if not present
# Windows: Download from https://ant.apache.org/
# Linux: sudo apt-get install ant
# Mac: brew install ant

# Then run:
ant run

# Or just compile:
ant compile

# Or create JAR:
ant jar
```

#### Option D: Manual Compilation
```bash
cd Java_Final

# Windows (single line or use semicolon separator):
javac -d bin -cp lib\mysql-connector-java-8.0.33.jar;src src\foodbank\config\DBConnection.java
javac -d bin -cp lib\mysql-connector-java-8.0.33.jar;src src\foodbank\model\*.java
javac -d bin -cp lib\mysql-connector-java-8.0.33.jar;src src\foodbank\dao\*.java
javac -d bin -cp lib\mysql-connector-java-8.0.33.jar;src src\foodbank\ui\*.java

java -cp bin;lib\mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp

# Linux/Mac:
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/config/DBConnection.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/model/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/dao/*.java
javac -d bin -cp lib/mysql-connector-java-8.0.33.jar:src src/foodbank/ui/*.java

java -cp bin:lib/mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
```

---

## 🔧 TROUBLESHOOTING

### Issue 1: "Can't load MySQL JDBC Driver"
**Cause:** JAR file missing or not in classpath
**Solution:**
1. Download: https://dev.mysql.com/downloads/connector/j/
2. Place `mysql-connector-java-8.0.33.jar` in `lib/` folder
3. Verify folder structure: `Java_Final/lib/mysql-connector-java-8.0.33.jar`

### Issue 2: "Connection refused" or "Can't connect to MySQL"
**Cause:** MySQL not running
**Solution:**
```bash
# Windows:
net start MySQL80

# Linux:
sudo systemctl start mysql

# Mac:
brew services start mysql
```

### Issue 3: "Access denied for user 'root'@'localhost'"
**Cause:** Wrong MySQL password
**Solution:**
1. Check if you set a MySQL password during installation
2. Update `src/foodbank/config/DBConnection.java`:
   ```java
   private static final String PASSWORD = "your_mysql_password";
   ```
3. Save and recompile

### Issue 4: "Unknown database 'FoodBankDB'"
**Cause:** Database not created
**Solution:**
```sql
-- Open MySQL and run:
source database/FoodBankDB.sql;
-- Then verify:
SHOW DATABASES;
```

### Issue 5: "No suitable driver found"
**Cause:** MySQL driver not recognized
**Solution:**
1. Verify JAR is in `lib/` folder
2. Check filename: `mysql-connector-java-8.0.33.jar`
3. Make sure full path is in classpath
4. Recompile: `run.bat` or `run.sh`

### Issue 6: Compilation errors with javac
**Cause:** Source files not found or wrong path
**Solution:**
```bash
# Make sure you're in the Java_Final directory:
cd Java_Final

# Check directory structure:
dir src                           # Windows
ls src                            # Linux/Mac

# Ensure you see: foodbank folder inside src
```

### Issue 7: Application won't start after compilation
**Solution:**
1. Check console for error messages
2. Verify database connection by adding this test code:
   ```java
   // Add to main method temporarily:
   foodbank.config.DBConnection.testConnection();
   ```
3. Check MySQL is running and FoodBankDB database exists

### Issue 8: Memory issues or slow startup
**Solution:** Increase memory
```bash
# In run.bat or run.sh, add:
java -Xmx1024m -cp bin;lib\mysql-connector-java-8.0.33.jar foodbank.ui.FoodBankApp
```

---

## 📁 PROJECT STRUCTURE VERIFICATION

Verify all files are present:
```
Java_Final/
├── src/
│   └── foodbank/
│       ├── config/
│       │   └── DBConnection.java ✓
│       ├── model/
│       │   ├── Beneficiary.java ✓
│       │   ├── Donor.java ✓
│       │   ├── FoodBankManager.java ✓
│       │   └── FoodItem.java ✓
│       ├── dao/
│       │   ├── BeneficiaryDAO.java ✓
│       │   ├── DonorDAO.java ✓
│       │   ├── FoodBankManagerDAO.java ✓
│       │   └── FoodItemDAO.java ✓
│       └── ui/
│           ├── BeneficiaryScreen.java ✓
│           ├── DashboardScreen.java ✓
│           ├── DonorScreen.java ✓
│           ├── FoodBankApp.java ✓
│           └── FoodItemScreen.java ✓
├── lib/
│   └── mysql-connector-java-8.0.33.jar ✓
├── database/
│   └── FoodBankDB.sql ✓
├── build.xml ✓
├── run.bat ✓
├── run.sh ✓
├── README.md ✓
├── INSTALLATION.md ✓
└── SETUP_GUIDE.md (this file) ✓
```

---

## 🎯 FIRST TIME RUNNING

1. **Start MySQL**
   ```bash
   # Verify it's running (should not show errors)
   mysql -u root -p -e "SELECT 1;"
   ```

2. **Run setup script**
   ```bash
   # Windows:
   run.bat
   
   # Linux/Mac:
   bash run.sh
   ```

3. **Look for success message**
   ```
   Database connection successful!
   ```

4. **JavaFX window opens** - Application is ready!

5. **Login with default data**
   - Manager: John Manager (already in database)
   - Use Dashboard, Food Items, Donors, Beneficiaries tabs

---

## 📚 FEATURES OVERVIEW

### Dashboard
- View statistics (total items, low stock, expiring)
- Real-time alerts

### Food Items
- Add/Update/Delete food items
- Track expiry dates and stock levels
- Monitor donation dates

### Donors
- Manage donor information
- Track donations from each donor

### Beneficiaries
- Record beneficiary details
- Assign food items to beneficiaries
- Track distribution

---

## ⚠️ IMPORTANT NOTES

1. **Never delete `lib/mysql-connector-java-8.0.33.jar`** - Application needs it
2. **Always keep `database/FoodBankDB.sql`** - Reference for database schema
3. **Backup MySQL database regularly**
   ```bash
   mysqldump -u root -p FoodBankDB > backup.sql
   ```
4. **Close application properly** to ensure connections are released
5. **Keep MySQL running** while using the application

---

## 📞 NEED HELP?

Check these files for more info:
- `README.md` - Project overview
- `INSTALLATION.md` - Installation steps
- `build.xml` - Build configuration
- Logs in console when running `run.bat` or `run.sh`

---

## ✨ SUCCESSFUL STARTUP CHECKLIST

- [ ] Java 11+ installed and `java -version` works
- [ ] MySQL Server installed and running
- [ ] Database FoodBankDB created with all tables
- [ ] `lib/mysql-connector-java-8.0.33.jar` present
- [ ] `src/foodbank/` folder structure intact
- [ ] Connection string updated if using non-default MySQL
- [ ] Ran `run.bat` (Windows) or `bash run.sh` (Linux/Mac)
- [ ] "Database connection successful!" message in console
- [ ] JavaFX window appears with dashboard

**You're ready to use the Food Bank Management System!** 🎉
