@echo off
cd /d "%~dp0"
java -cp "lib/mysql-connector-j-9.5.0.jar;bin;." CheckDatabase
pause
