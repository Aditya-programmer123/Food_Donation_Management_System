package foodbank.ui;

import foodbank.config.DBConnection;
import java.util.Scanner;
import java.time.LocalDate;
import foodbank.dao.*;
import foodbank.model.*;
import java.util.List;

/**
 * Main Application class for Food Bank Management System (Console Version)
 */
public class FoodBankApp {
    
    private Scanner scanner;
    
    public FoodBankApp() {
        this.scanner = new Scanner(System.in);
        try {
            DBConnection.testConnection();
            showMainMenu();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void showMainMenu() {
        boolean running = true;
        
        while (running) {
            System.out.println("\n=== FOOD BANK MANAGEMENT SYSTEM ===");
            System.out.println("1. Dashboard");
            System.out.println("2. Food Items Management");
            System.out.println("3. Donors Management");
            System.out.println("4. Beneficiaries Management");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    showDashboard();
                    break;
                case "2":
                    manageFoodItems();
                    break;
                case "3":
                    manageDonors();
                    break;
                case "4":
                    manageBeneficiaries();
                    break;
                case "5":
                    running = false;
                    System.out.println("Thank you for using Food Bank Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private void showDashboard() {
        System.out.println("\n=== DASHBOARD ===");
        
        List<FoodItem> allItems = FoodItemDAO.getAllFoodItems();
        List<FoodItem> lowStockItems = FoodItemDAO.getLowStockItems(10);
        List<FoodItem> expiringItems = FoodItemDAO.getExpiringItems(7);
        List<Beneficiary> allBeneficiaries = BeneficiaryDAO.getAllBeneficiaries();
        
        System.out.println("Total Food Items: " + allItems.size());
        System.out.println("Low Stock Items (< 10): " + lowStockItems.size());
        System.out.println("Items Expiring Soon (7 days): " + expiringItems.size());
        System.out.println("Total Beneficiaries: " + allBeneficiaries.size());
        
        System.out.println("\n--- Low Stock Alerts ---");
        for (FoodItem item : lowStockItems) {
            System.out.println("⚠ " + item.getItemName() + " - Stock: " + item.getStockLevel());
        }
        
        System.out.println("\n--- Expiry Alerts ---");
        for (FoodItem item : expiringItems) {
            System.out.println("⚠ " + item.getItemName() + " - Expires: " + item.getExpiryDate());
        }
    }
    
    private void manageFoodItems() {
        boolean done = false;
        while (!done) {
            System.out.println("\n=== FOOD ITEMS MANAGEMENT ===");
            System.out.println("1. Add Food Item");
            System.out.println("2. View All Items");
            System.out.println("3. Delete Item");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    addFoodItem();
                    break;
                case "2":
                    viewAllFoodItems();
                    break;
                case "3":
                    deleteFoodItem();
                    break;
                case "4":
                    done = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addFoodItem() {
        System.out.print("Item Name: ");
        String name = scanner.nextLine();
        System.out.print("Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());
        System.out.print("Stock Level: ");
        int stock = Integer.parseInt(scanner.nextLine());
        System.out.print("Expiry Date (yyyy-MM-dd): ");
        LocalDate expiryDate = LocalDate.parse(scanner.nextLine());
        System.out.print("Donation Date (yyyy-MM-dd): ");
        LocalDate donationDate = LocalDate.parse(scanner.nextLine());
        System.out.print("Donor ID: ");
        int donorId = Integer.parseInt(scanner.nextLine());
        
        FoodItem item = new FoodItem(name, quantity, expiryDate, stock, donationDate, donorId);
        if (FoodItemDAO.addFoodItem(item)) {
            System.out.println("✓ Food item added successfully!");
        } else {
            System.out.println("✗ Failed to add food item.");
        }
    }
    
    private void viewAllFoodItems() {
        List<FoodItem> items = FoodItemDAO.getAllFoodItems();
        System.out.println("\n=== ALL FOOD ITEMS ===");
        if (items.isEmpty()) {
            System.out.println("No items found.");
            return;
        }
        for (FoodItem item : items) {
            System.out.println(item.getItemId() + ". " + item.getItemName() + 
                             " - Stock: " + item.getStockLevel() + 
                             " - Expires: " + item.getExpiryDate());
        }
    }
    
    private void deleteFoodItem() {
        viewAllFoodItems();
        System.out.print("\nEnter Item ID to delete: ");
        int itemId = Integer.parseInt(scanner.nextLine());
        
        if (FoodItemDAO.deleteFoodItem(itemId)) {
            System.out.println("✓ Food item deleted successfully!");
        } else {
            System.out.println("✗ Failed to delete food item.");
        }
    }
    
    private void manageDonors() {
        boolean done = false;
        while (!done) {
            System.out.println("\n=== DONORS MANAGEMENT ===");
            System.out.println("1. Add Donor");
            System.out.println("2. View All Donors");
            System.out.println("3. Delete Donor");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    addDonor();
                    break;
                case "2":
                    viewAllDonors();
                    break;
                case "3":
                    deleteDonor();
                    break;
                case "4":
                    done = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addDonor() {
        System.out.print("Donor Name: ");
        String name = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Government ID: ");
        String govId = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Manager ID: ");
        int managerId = Integer.parseInt(scanner.nextLine());
        
        Donor donor = new Donor(name, contact, govId, address, managerId);
        if (DonorDAO.addDonor(donor)) {
            System.out.println("✓ Donor added successfully!");
        } else {
            System.out.println("✗ Failed to add donor.");
        }
    }
    
    private void viewAllDonors() {
        List<Donor> donors = DonorDAO.getAllDonors();
        System.out.println("\n=== ALL DONORS ===");
        if (donors.isEmpty()) {
            System.out.println("No donors found.");
            return;
        }
        for (Donor donor : donors) {
            System.out.println(donor.getDonorId() + ". " + donor.getName() + 
                             " - Contact: " + donor.getContact() + 
                             " - Gov ID: " + donor.getGovId());
        }
    }
    
    private void deleteDonor() {
        viewAllDonors();
        System.out.print("\nEnter Donor ID to delete: ");
        int donorId = Integer.parseInt(scanner.nextLine());
        
        if (DonorDAO.deleteDonor(donorId)) {
            System.out.println("✓ Donor deleted successfully!");
        } else {
            System.out.println("✗ Failed to delete donor.");
        }
    }
    
    private void manageBeneficiaries() {
        boolean done = false;
        while (!done) {
            System.out.println("\n=== BENEFICIARIES MANAGEMENT ===");
            System.out.println("1. Add Beneficiary");
            System.out.println("2. View All Beneficiaries");
            System.out.println("3. Delete Beneficiary");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    addBeneficiary();
                    break;
                case "2":
                    viewAllBeneficiaries();
                    break;
                case "3":
                    deleteBeneficiary();
                    break;
                case "4":
                    done = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    private void addBeneficiary() {
        System.out.print("Beneficiary Name: ");
        String name = scanner.nextLine();
        System.out.print("Contact: ");
        String contact = scanner.nextLine();
        System.out.print("Government ID: ");
        String govId = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();
        System.out.print("Item ID (or 0 for none): ");
        int itemId = Integer.parseInt(scanner.nextLine());
        
        Beneficiary beneficiary = new Beneficiary(name, contact, govId, address, itemId);
        if (BeneficiaryDAO.addBeneficiary(beneficiary)) {
            System.out.println("✓ Beneficiary added successfully!");
        } else {
            System.out.println("✗ Failed to add beneficiary.");
        }
    }
    
    private void viewAllBeneficiaries() {
        List<Beneficiary> beneficiaries = BeneficiaryDAO.getAllBeneficiaries();
        System.out.println("\n=== ALL BENEFICIARIES ===");
        if (beneficiaries.isEmpty()) {
            System.out.println("No beneficiaries found.");
            return;
        }
        for (Beneficiary b : beneficiaries) {
            System.out.println(b.getBeneficiaryId() + ". " + b.getName() + 
                             " - Contact: " + b.getContact() + 
                             " - Gov ID: " + b.getGovId());
        }
    }
    
    private void deleteBeneficiary() {
        viewAllBeneficiaries();
        System.out.print("\nEnter Beneficiary ID to delete: ");
        int beneficiaryId = Integer.parseInt(scanner.nextLine());
        
        if (BeneficiaryDAO.deleteBeneficiary(beneficiaryId)) {
            System.out.println("✓ Beneficiary deleted successfully!");
        } else {
            System.out.println("✗ Failed to delete beneficiary.");
        }
    }
    
    public static void main(String[] args) {
        new FoodBankApp();
    }
}
