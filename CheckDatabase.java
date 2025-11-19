import java.sql.*;
import foodbank.config.DBConnection;

public class CheckDatabase {
    public static void main(String[] args) throws Exception {
        var conn = DBConnection.getConnection();
        var stmt = conn.createStatement();
        
        System.out.println("\n========== FOOD BANK DATABASE STATUS ==========\n");
        
        // Donors
        System.out.println("--- DONORS ---");
        var rsDonors = stmt.executeQuery("SELECT * FROM Donor ORDER BY Donor_ID DESC LIMIT 10");
        int donorCount = 0;
        while(rsDonors.next()) {
            donorCount++;
            int id = rsDonors.getInt("Donor_ID");
            String name = rsDonors.getString("Name");
            String contact = rsDonors.getString("Contact");
            int managerId = rsDonors.getInt("Manager_ID");
            System.out.println("  ID: " + id + " | Name: " + name + " | Contact: " + contact + " | Manager: " + managerId);
        }
        System.out.println("Total Donors: " + donorCount + "\n");
        
        // Food Items
        System.out.println("--- FOOD ITEMS ---");
        var rsFoodItems = stmt.executeQuery("SELECT * FROM Food_Item ORDER BY Item_ID DESC LIMIT 10");
        int itemCount = 0;
        while(rsFoodItems.next()) {
            itemCount++;
            int id = rsFoodItems.getInt("Item_ID");
            String name = rsFoodItems.getString("Item_Name");
            int qty = rsFoodItems.getInt("Quantity");
            int stock = rsFoodItems.getInt("Stock_Level");
            int donorId = rsFoodItems.getInt("Donor_ID");
            System.out.println("  ID: " + id + " | Item: " + name + " | Qty: " + qty + " | Stock: " + stock + " | Donor: " + donorId);
        }
        System.out.println("Total Food Items: " + itemCount + "\n");
        
        // Beneficiaries
        System.out.println("--- BENEFICIARIES ---");
        var rsBeneficiaries = stmt.executeQuery("SELECT * FROM Beneficiary ORDER BY Beneficiary_ID DESC LIMIT 10");
        int benefCount = 0;
        while(rsBeneficiaries.next()) {
            benefCount++;
            int id = rsBeneficiaries.getInt("Beneficiary_ID");
            String name = rsBeneficiaries.getString("Name");
            String contact = rsBeneficiaries.getString("Contact");
            int itemId = rsBeneficiaries.getInt("Item_ID");
            System.out.println("  ID: " + id + " | Name: " + name + " | Contact: " + contact + " | Item: " + itemId);
        }
        System.out.println("Total Beneficiaries: " + benefCount + "\n");
        
        System.out.println("==============================================\n");
        
        stmt.close();
        conn.close();
    }
}
