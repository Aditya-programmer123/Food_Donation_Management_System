-- Food Bank Management System Database Script
-- Create Database
CREATE DATABASE IF NOT EXISTS FoodBankDB;
USE FoodBankDB;

-- Create Manager Table
CREATE TABLE IF NOT EXISTS Food_Bank_Manager (
    Manager_ID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Contact VARCHAR(15),
    Email VARCHAR(100),
    Role VARCHAR(50)
);

-- Create Donor Table
CREATE TABLE IF NOT EXISTS Donor (
    Donor_ID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Contact VARCHAR(15),
    Gov_ID VARCHAR(20),
    Address VARCHAR(255),
    Manager_ID INT,
    FOREIGN KEY (Manager_ID) REFERENCES Food_Bank_Manager(Manager_ID)
        ON DELETE SET NULL
);

-- Create Food Item Table
CREATE TABLE IF NOT EXISTS Food_Item (
    Item_ID INT AUTO_INCREMENT PRIMARY KEY,
    Item_Name VARCHAR(100) NOT NULL,
    Quantity INT,
    Expiry_Date DATE,
    Stock_Level INT,
    Donation_Date DATE,
    Donor_ID INT,
    FOREIGN KEY (Donor_ID) REFERENCES Donor(Donor_ID)
        ON DELETE CASCADE
);

-- Create Beneficiary Table
CREATE TABLE IF NOT EXISTS Beneficiary (
    Beneficiary_ID INT AUTO_INCREMENT PRIMARY KEY,
    Name VARCHAR(100) NOT NULL,
    Contact VARCHAR(15),
    Gov_ID VARCHAR(20),
    Address VARCHAR(255),
    Item_ID INT,
    Donated_Quantity INT,
    FOREIGN KEY (Item_ID) REFERENCES Food_Item(Item_ID)
        ON DELETE SET NULL
);

-- Insert Sample Data
-- Insert Manager
INSERT INTO Food_Bank_Manager (Name, Contact, Email, Role) 
VALUES ('John Manager', '9876543210', 'john@foodbank.com', 'Admin');

INSERT INTO Food_Bank_Manager (Name, Contact, Email, Role) 
VALUES ('Jane Smith', '9876543211', 'jane@foodbank.com', 'Manager');

-- Insert Donors
INSERT INTO Donor (Name, Contact, Gov_ID, Address, Manager_ID) 
VALUES ('ABC Foods Ltd', '9123456789', 'GOV123456', '123 Main Street', 1);

INSERT INTO Donor (Name, Contact, Gov_ID, Address, Manager_ID) 
VALUES ('XYZ Charity Organization', '9123456790', 'GOV123457', '456 Oak Avenue', 1);

-- Insert Food Items
INSERT INTO Food_Item (Item_Name, Quantity, Expiry_Date, Stock_Level, Donation_Date, Donor_ID)
VALUES ('Rice Bags', 100, '2025-12-31', 50, '2025-11-01', 1);

INSERT INTO Food_Item (Item_Name, Quantity, Expiry_Date, Stock_Level, Donation_Date, Donor_ID)
VALUES ('Dal Packages', 50, '2025-12-15', 20, '2025-11-05', 2);

INSERT INTO Food_Item (Item_Name, Quantity, Expiry_Date, Stock_Level, Donation_Date, Donor_ID)
VALUES ('Oil Bottles', 30, '2026-01-15', 5, '2025-11-10', 1);

INSERT INTO Food_Item (Item_Name, Quantity, Expiry_Date, Stock_Level, Donation_Date, Donor_ID)
VALUES ('Sugar Bags', 40, '2025-11-30', 8, '2025-11-12', 2);

-- Insert Beneficiaries
INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID)
VALUES ('Ramesh Kumar', '9988776655', 'ID123456', 'Slum Area 1', 1);

INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID)
VALUES ('Priya Sharma', '9988776656', 'ID123457', 'District Area 2', 2);

INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID)
VALUES ('Ajay Singh', '9988776657', 'ID123458', 'Village Area 3', 3);

-- Example beneficiary with donated quantity
INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID, Donated_Quantity)
VALUES ('Sample Donored', '9998887776', 'ID999999', 'Test Area', 1, 2);

-- Verify data insertion
SELECT * FROM Food_Bank_Manager;
SELECT * FROM Donor;
SELECT * FROM Food_Item;
SELECT * FROM Beneficiary;

-- Show table structure
DESCRIBE Food_Bank_Manager;
DESCRIBE Donor;
DESCRIBE Food_Item;
DESCRIBE Beneficiary;
