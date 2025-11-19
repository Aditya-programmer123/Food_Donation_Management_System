@echo off
REM MySQL Direct Query Script
REM Shows live data from FoodBankDB

set MYSQL_PATH=C:\Program Files\MySQL\MySQL Server 9.5\bin\mysql.exe

echo.
echo ========== CONNECTING TO MYSQL DATABASE ==========
echo.

"%MYSQL_PATH%" -u root -pAditya@2006 FoodBankDB -e "SELECT '--- DONORS ---'; SELECT Donor_ID, Name, Contact, Manager_ID FROM Donor ORDER BY Donor_ID DESC LIMIT 10;"

"%MYSQL_PATH%" -u root -pAditya@2006 FoodBankDB -e "SELECT ''; SELECT '--- FOOD ITEMS ---'; SELECT Item_ID, Item_Name, Quantity, Stock_Level, Expiry_Date, Donor_ID FROM Food_Item ORDER BY Item_ID DESC LIMIT 10;"

"%MYSQL_PATH%" -u root -pAditya@2006 FoodBankDB -e "SELECT ''; SELECT '--- BENEFICIARIES ---'; SELECT Beneficiary_ID, Name, Contact, Gov_ID, Item_ID FROM Beneficiary ORDER BY Beneficiary_ID DESC LIMIT 10;"

"%MYSQL_PATH%" -u root -pAditya@2006 FoodBankDB -e "SELECT ''; SELECT '--- SUMMARY ---'; SELECT CONCAT('Total Donors: ', COUNT(*)) FROM Donor; SELECT CONCAT('Total Food Items: ', COUNT(*)) FROM Food_Item; SELECT CONCAT('Total Beneficiaries: ', COUNT(*)) FROM Beneficiary;"

echo.
echo ================================================
echo.
pause
