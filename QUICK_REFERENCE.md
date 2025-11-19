# 🚀 QUICK REFERENCE - Food Bank Management System

## 📁 FOLDER STRUCTURE AT A GLANCE

```
Java_Final/
├── src/foodbank/
│   ├── config/          → Database connection
│   ├── model/           → Data models (4 files)
│   ├── dao/             → Database operations (4 files)
│   └── ui/              → User interface (5 files)
├── lib/                 → MySQL JDBC driver
├── database/            → SQL script
└── bin/                 → Compiled classes (auto-created)
```

---

## ⚡ QUICK COMMANDS

### Verify Setup (Windows)
```bash
verify_driver.bat
```

### Verify Setup (Linux/Mac)
```bash
bash verify_driver.sh
```

### Run Application (Windows)
```bash
run.bat
```

### Run Application (Linux/Mac)
```bash
bash run.sh
```

### Compile Only (ANT)
```bash
ant compile
```

### Run With ANT
```bash
ant run
```

### Clean Compiled Files
```bash
ant clean
```

---

## 🔗 DATABASE QUICK REFERENCE

### Connect to MySQL
```bash
mysql -u root -p
```

### Initialize Database
```sql
source database/FoodBankDB.sql;
```

### Verify Database
```sql
USE FoodBankDB;
SHOW TABLES;
```

### Check Data
```sql
SELECT COUNT(*) FROM Food_Bank_Manager;
SELECT COUNT(*) FROM Donor;
SELECT COUNT(*) FROM Food_Item;
SELECT COUNT(*) FROM Beneficiary;
```

### Backup Database
```bash
mysqldump -u root -p FoodBankDB > backup.sql
```

### Restore Database
```bash
mysql -u root -p FoodBankDB < backup.sql
```

---

## 📝 KEY FILES LOCATIONS

| File | Purpose | Location |
|------|---------|----------|
| Database Schema | SQL tables | `database/FoodBankDB.sql` |
| Database Config | JDBC settings | `src/foodbank/config/DBConnection.java` |
| Main App | Entry point | `src/foodbank/ui/FoodBankApp.java` |
| Build Config | ANT build | `build.xml` |
| Setup Script | Windows runner | `run.bat` |
| Setup Script | Linux/Mac runner | `run.sh` |

---

## 🎯 FEATURES AT A GLANCE

| Feature | Location | Functionality |
|---------|----------|---------------|
| Dashboard | UI Tab | System overview & alerts |
| Food Items | UI Tab | Add/Update/Delete items |
| Donors | UI Tab | Manage donor information |
| Beneficiaries | UI Tab | Register & manage families |
| Stock Alerts | Dashboard | Items with stock < 10 |
| Expiry Alerts | Dashboard | Items expiring in 7 days |

---

## 🔧 COMMON CONFIGURATIONS

### MySQL Default Settings
- **Host**: localhost
- **Port**: 3306
- **Database**: FoodBankDB
- **User**: root
- **Password**: (empty)

### Custom Configuration
Edit `src/foodbank/config/DBConnection.java`:
```java
private static final String URL = "jdbc:mysql://HOST:PORT/DBNAME";
private static final String USER = "username";
private static final String PASSWORD = "password";
```

---

## 📊 DATABASE TABLES SUMMARY

```
Food_Bank_Manager (2 records)
├─ Manager_ID (PK)
├─ Name
├─ Contact
├─ Email
└─ Role

Donor (2 records)
├─ Donor_ID (PK)
├─ Name
├─ Contact
├─ Gov_ID
├─ Address
└─ Manager_ID (FK)

Food_Item (4 records)
├─ Item_ID (PK)
├─ Item_Name
├─ Quantity
├─ Expiry_Date
├─ Stock_Level
├─ Donation_Date
└─ Donor_ID (FK)

Beneficiary (3 records)
├─ Beneficiary_ID (PK)
├─ Name
├─ Contact
├─ Gov_ID
├─ Address
└─ Item_ID (FK)
```

---

## 🐛 TROUBLESHOOTING QUICK FIXES

| Problem | Quick Fix |
|---------|-----------|
| JDBC not found | Download JAR to `lib/` |
| Can't connect to MySQL | Check: `net start MySQL80` |
| Database not found | Run: `source database/FoodBankDB.sql;` |
| Compilation error | Check folder structure exists |
| Application won't start | Check console for DB connection message |

---

## 📞 HELP FILES

- **Setup Issues?** → Read `SETUP_GUIDE.md`
- **Installation Steps?** → Read `INSTALLATION.md`
- **Features Overview?** → Read `README.md`
- **Project Details?** → Read `PROJECT_SUMMARY.md`
- **Verification?** → Use `VERIFICATION_CHECKLIST.md`

---

## ✨ DEFAULT SAMPLE DATA

### Managers (2)
- John Manager - john@foodbank.com
- Jane Smith - jane@foodbank.com

### Donors (2)
- ABC Foods Ltd
- XYZ Charity Organization

### Food Items (4)
- Rice Bags (50 units, exp: 2025-12-31)
- Dal Packages (20 units, exp: 2025-12-15)
- Oil Bottles (5 units, exp: 2026-01-15)
- Sugar Bags (8 units, exp: 2025-11-30)

### Beneficiaries (3)
- Ramesh Kumar
- Priya Sharma
- Ajay Singh

---

## 🔐 SECURITY NOTES

1. **Change MySQL Password**
   - Default: empty
   - Update in: `DBConnection.java`

2. **Database Backups**
   - Regular backups recommended
   - Use: `mysqldump`

3. **User Permissions**
   - MySQL user needs: SELECT, INSERT, UPDATE, DELETE

4. **Connection String**
   - Use localhost in development
   - Use IP/domain in production

---

## 📈 COMPILATION FLOW

```
run.bat (Windows) or run.sh (Linux/Mac)
    ↓
Verify classpath and JDBC driver
    ↓
Compile config files (DBConnection.java)
    ↓
Compile model classes
    ↓
Compile DAO classes
    ↓
Compile UI classes
    ↓
Create bin/ folder with all .class files
    ↓
Execute: java -cp bin;lib/*.jar foodbank.ui.FoodBankApp
    ↓
JavaFX application launches
```

---

## 💾 FILE COUNT SUMMARY

| Directory | Files | Type |
|-----------|-------|------|
| src/foodbank/config/ | 1 | Java |
| src/foodbank/model/ | 4 | Java |
| src/foodbank/dao/ | 4 | Java |
| src/foodbank/ui/ | 5 | Java |
| database/ | 1 | SQL |
| lib/ | 1 | JAR |
| Root | 8 | Config/Docs |
| **TOTAL** | **24** | **Files** |

---

## 🎓 LEARNING RESOURCES INCLUDED

### Source Code Comments
- ✓ Detailed method documentation
- ✓ Class descriptions
- ✓ JDBC usage patterns
- ✓ JavaFX UI examples

### Documentation Files
- ✓ README.md - Project overview
- ✓ SETUP_GUIDE.md - Step-by-step guide
- ✓ INSTALLATION.md - Detailed setup
- ✓ PROJECT_SUMMARY.md - Complete reference

### Code Examples
- ✓ DAO pattern implementation
- ✓ JDBC connection management
- ✓ JavaFX table and form design
- ✓ Alert and error handling

---

## 🚀 NEXT STEPS SUMMARY

1. **Install** Java 11+ & MySQL Server
2. **Download** MySQL JDBC driver to `lib/`
3. **Initialize** database: `source database/FoodBankDB.sql;`
4. **Run** application: `run.bat` or `bash run.sh`
5. **Verify** with the VERIFICATION_CHECKLIST.md

---

## 📋 FEATURE CHECKLIST

- [x] Database design with relationships
- [x] JDBC connectivity
- [x] Model classes (4)
- [x] DAO classes (4)
- [x] Dashboard screen
- [x] Food Items management
- [x] Donors management
- [x] Beneficiaries management
- [x] Stock level alerts
- [x] Expiry date alerts
- [x] Add/Update/Delete operations
- [x] Table display with JavaFX
- [x] Form validation
- [x] Error messages
- [x] Success messages
- [x] SQL script with sample data
- [x] Build automation (ANT)
- [x] Comprehensive documentation

---

**Status: ✅ PROJECT COMPLETE & READY TO USE**

For detailed instructions, refer to the appropriate documentation file or start with `SETUP_GUIDE.md`!
