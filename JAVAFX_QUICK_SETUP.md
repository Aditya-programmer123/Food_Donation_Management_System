# 🎯 QUICK SETUP: JAVAFX + JDBC + MYSQL

## ⚡ 5-Minute Express Setup

You have **Java 21 LTS** installed ✅  
Now you need:
1. ✅ MySQL JDBC Driver (2 MB)
2. ⏳ JavaFX SDK 21 (150 MB) ← Start here
3. ⏳ MySQL Database

---

## 📥 STEP 1: Download & Install JavaFX SDK 21

### Windows Users

**Option A: Easy Installer (Recommended)**
1. Visit: **https://gluonhq.com/products/javafx/**
2. Select: "Download JavaFX SDK"
3. Choose: **JavaFX SDK 21 LTS** → **Windows x64**
4. Download ZIP file (~150 MB)
5. Extract to: `C:\javafx-sdk-21`
   - Must be exactly this path!
   - Final folder structure:
     ```
     C:\javafx-sdk-21\
     ├── lib\ (contains .jar files)
     ├── bin\
     └── src\
     ```

**Verify**: Check if `C:\javafx-sdk-21\lib\javafx.controls.jar` exists

### Linux Users

**Ubuntu/Debian**
```bash
cd ~
# Download JavaFX SDK 21 LTS (Linux x64)
wget https://gluonhq.com/download/javafx/21/javafx-sdk-21-linux-x64.zip
unzip javafx-sdk-21-linux-x64.zip -d ~/
# or to /opt:
sudo unzip javafx-sdk-21-linux-x64.zip -d /opt/
```

**RedHat/CentOS**
```bash
cd /opt
# Download and extract JavaFX SDK
sudo unzip javafx-sdk-21-linux-x64.zip
```

### macOS Users

**M1/M2 Mac (ARM64)**
```bash
cd ~
# Download JavaFX SDK 21 LTS (macOS ARM64)
curl -O https://gluonhq.com/download/javafx/21/javafx-sdk-21-mac-aarch64.zip
unzip javafx-sdk-21-mac-aarch64.zip
```

**Intel Mac**
```bash
cd ~
# Download JavaFX SDK 21 LTS (macOS x64)
curl -O https://gluonhq.com/download/javafx/21/javafx-sdk-21-mac-x64.zip
unzip javafx-sdk-21-mac-x64.zip
```

---

## 📥 STEP 2: Download MySQL JDBC Driver

1. Visit: **https://dev.mysql.com/downloads/connector/j/**
2. Select: "Platform Independent"
3. Download: `mysql-connector-java-8.0.33.jar` (~2.2 MB)
4. Place in: `Java_Final/lib/`
   ```
   C:\Users\Aditya\OneDrive\Desktop\Java_Final\lib\mysql-connector-java-8.0.33.jar
   ```

---

## 📥 STEP 3: Create MySQL Database

### Open MySQL Command Prompt

**Windows**:
```bash
mysql -u root -p
```

**Linux/Mac**:
```bash
mysql -u root -p
```

### Execute Database Script

Paste this entire command:
```sql
source C:\Users\Aditya\OneDrive\Desktop\Java_Final\database\FoodBankDB.sql;
```

Or manually:
```sql
CREATE DATABASE IF NOT EXISTS FoodBankDB;
USE FoodBankDB;

-- Copy-paste all content from: database\FoodBankDB.sql
```

### Verify Creation
```sql
SHOW DATABASES;
USE FoodBankDB;
SHOW TABLES;
SELECT COUNT(*) FROM Food_Bank_Manager;
```

---

## 🚀 STEP 4: Run the Application

### Windows
```bash
cd C:\Users\Aditya\OneDrive\Desktop\Java_Final
run.bat
```

### Linux/Mac
```bash
cd ~/Desktop/Java_Final
bash run.sh
```

---

## ✅ SUCCESS CHECKLIST

Before running, verify:

- [ ] JavaFX SDK 21 installed in standard location
  - Windows: `C:\javafx-sdk-21\lib\javafx.controls.jar` exists
  - Linux: `/opt/javafx-sdk-21/lib/javafx.controls.jar` or `~/javafx-sdk-21/lib/` exists
  - macOS: `~/javafx-sdk-21/lib/javafx.controls.jar` exists

- [ ] MySQL JDBC driver in lib folder
  - `Java_Final/lib/mysql-connector-java-8.0.33.jar` exists

- [ ] Database created
  - `mysql> SHOW DATABASES;` shows `FoodBankDB`
  - `mysql> USE FoodBankDB; SHOW TABLES;` shows 4 tables

- [ ] MySQL service running
  - Linux: `sudo systemctl status mysql`
  - Windows: Check Services
  - Mac: `brew services list | grep mysql`

---

## 📍 File Locations Summary

| File | Location |
|------|----------|
| JavaFX SDK | `C:\javafx-sdk-21` (Windows) or `/opt/javafx-sdk-21` (Linux) |
| JDBC Driver | `Java_Final\lib\mysql-connector-java-8.0.33.jar` |
| Database Script | `Java_Final\database\FoodBankDB.sql` |
| Run Script (Windows) | `Java_Final\run.bat` |
| Run Script (Linux/Mac) | `Java_Final\run.sh` |

---

## 🔧 If Something Goes Wrong

### Issue: "JavaFX SDK not found"
- Verify extraction path: `C:\javafx-sdk-21\lib` should contain `*.jar` files
- Check if path has spaces (Windows might move to `Program Files`)
- Edit run script to manual path:
  ```batch
  set JAVAFX_PATH=C:\your\actual\path
  ```

### Issue: "MySQL JDBC driver not found"
- Verify: `Java_Final\lib\mysql-connector-java-8.0.33.jar` exists
- Check filename is exactly correct (case-sensitive on Linux)
- Download again from: https://dev.mysql.com/downloads/connector/j/

### Issue: "Database connection failed"
- Verify MySQL service is running
- Check credentials in: `src/foodbank/config/DBConnection.java`
- Verify FoodBankDB exists: `SHOW DATABASES;`

### Issue: "Port 3306 already in use"
- MySQL not properly closed
- Stop other databases
- Or change MySQL port in `DBConnection.java`

---

## 🎓 What Gets Installed

### JavaFX SDK 21 (~150 MB)
- GUI framework for creating modern applications
- Includes: controls, layouts, CSS styling
- Modules: javafx.controls, javafx.fxml

### MySQL JDBC Driver (~2 MB)
- Connects Java to MySQL database
- Enables CRUD operations
- Handles connection pooling

### MySQL Database
- 4 tables with relationships
- Sample data for testing
- Constraints and indexes

---

## ✨ After Installation

Your project structure will be:
```
Java_Final/
├── src/            (Java source code)
├── database/       (SQL schema)
├── lib/
│   └── mysql-connector-java-8.0.33.jar ✅
├── run.bat         (Ready to run!)
├── run.sh          (Ready to run!)
└── JAVAFX_SETUP.md (This guide)

Plus: JavaFX SDK installed at:
  - Windows: C:\javafx-sdk-21
  - Linux: /opt/javafx-sdk-21 or ~/javafx-sdk-21
  - macOS: ~/javafx-sdk-21 or /usr/local/javafx-sdk-21
```

---

## 🚀 Ready to Run?

1. ✅ Java 21 → Already have it!
2. ⏳ JavaFX SDK 21 → Download & extract
3. ⏳ MySQL JDBC Driver → Download & place in lib/
4. ⏳ MySQL Database → Create with SQL script

**Then**: `run.bat` (Windows) or `bash run.sh` (Linux/Mac)

---

## 📞 Still Need Help?

- **JavaFX Issues**: See `JAVAFX_SETUP.md`
- **Database Issues**: See `SETUP_GUIDE.md`
- **JDBC Issues**: See `INSTALLATION.md`
- **General**: See `START_HERE.md`

---

**You're all set!** Download the files and run the application. 🎉
