package foodbank.dao;

import foodbank.config.DBConnection;
import foodbank.model.FoodItem;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for FoodItem
 */
public class FoodItemDAO {
    
    /**
     * Add a new food item
     */
    public static boolean addFoodItem(FoodItem foodItem) {
        String sql = "INSERT INTO Food_Item (Item_Name, Quantity, Expiry_Date, Stock_Level, Donation_Date, Donor_ID) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, foodItem.getItemName());
            pstmt.setInt(2, foodItem.getQuantity());
            pstmt.setDate(3, java.sql.Date.valueOf(foodItem.getExpiryDate()));
            pstmt.setInt(4, foodItem.getStockLevel());
            pstmt.setDate(5, java.sql.Date.valueOf(foodItem.getDonationDate()));
            pstmt.setInt(6, foodItem.getDonorId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding food item: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get a food item by ID
     */
    public static FoodItem getFoodItemById(int itemId) {
        String sql = "SELECT * FROM Food_Item WHERE Item_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new FoodItem(
                    rs.getInt("Item_ID"),
                    rs.getString("Item_Name"),
                    rs.getInt("Quantity"),
                    rs.getDate("Expiry_Date").toLocalDate(),
                    rs.getInt("Stock_Level"),
                    rs.getDate("Donation_Date").toLocalDate(),
                    rs.getInt("Donor_ID")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving food item: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all food items
     */
    public static List<FoodItem> getAllFoodItems() {
        List<FoodItem> foodItems = new ArrayList<>();
        String sql = "SELECT * FROM Food_Item";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                foodItems.add(new FoodItem(
                    rs.getInt("Item_ID"),
                    rs.getString("Item_Name"),
                    rs.getInt("Quantity"),
                    rs.getDate("Expiry_Date").toLocalDate(),
                    rs.getInt("Stock_Level"),
                    rs.getDate("Donation_Date").toLocalDate(),
                    rs.getInt("Donor_ID")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving food items: " + e.getMessage());
        }
        return foodItems;
    }
    
    /**
     * Get items with low stock
     */
    public static List<FoodItem> getLowStockItems(int threshold) {
        List<FoodItem> foodItems = new ArrayList<>();
        String sql = "SELECT * FROM Food_Item WHERE Stock_Level < ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, threshold);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                foodItems.add(new FoodItem(
                    rs.getInt("Item_ID"),
                    rs.getString("Item_Name"),
                    rs.getInt("Quantity"),
                    rs.getDate("Expiry_Date").toLocalDate(),
                    rs.getInt("Stock_Level"),
                    rs.getDate("Donation_Date").toLocalDate(),
                    rs.getInt("Donor_ID")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving low stock items: " + e.getMessage());
        }
        return foodItems;
    }
    
    /**
     * Get items close to expiry date
     */
    public static List<FoodItem> getExpiringItems(int daysUntilExpiry) {
        List<FoodItem> foodItems = new ArrayList<>();
        String sql = "SELECT * FROM Food_Item WHERE DATEDIFF(Expiry_Date, CURDATE()) <= ? AND DATEDIFF(Expiry_Date, CURDATE()) >= 0";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, daysUntilExpiry);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                foodItems.add(new FoodItem(
                    rs.getInt("Item_ID"),
                    rs.getString("Item_Name"),
                    rs.getInt("Quantity"),
                    rs.getDate("Expiry_Date").toLocalDate(),
                    rs.getInt("Stock_Level"),
                    rs.getDate("Donation_Date").toLocalDate(),
                    rs.getInt("Donor_ID")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving expiring items: " + e.getMessage());
        }
        return foodItems;
    }
    
    /**
     * Update food item
     */
    public static boolean updateFoodItem(FoodItem foodItem) {
        String sql = "UPDATE Food_Item SET Item_Name = ?, Quantity = ?, Expiry_Date = ?, Stock_Level = ?, Donation_Date = ?, Donor_ID = ? WHERE Item_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, foodItem.getItemName());
            pstmt.setInt(2, foodItem.getQuantity());
            pstmt.setDate(3, java.sql.Date.valueOf(foodItem.getExpiryDate()));
            pstmt.setInt(4, foodItem.getStockLevel());
            pstmt.setDate(5, java.sql.Date.valueOf(foodItem.getDonationDate()));
            pstmt.setInt(6, foodItem.getDonorId());
            pstmt.setInt(7, foodItem.getItemId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating food item: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a food item
     */
    public static boolean deleteFoodItem(int itemId) {
        String sql = "DELETE FROM Food_Item WHERE Item_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, itemId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting food item: " + e.getMessage());
            return false;
        }
    }

    /**
     * Decrement quantity of a food item when donated. Ensures quantity does not go negative.
     */
    public static boolean decrementQuantity(int itemId, int donatedQty) {
        String sql = "UPDATE Food_Item SET Quantity = Quantity - ? WHERE Item_ID = ? AND Quantity >= ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, donatedQty);
            pstmt.setInt(2, itemId);
            pstmt.setInt(3, donatedQty);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error decrementing food item quantity: " + e.getMessage());
            return false;
        }
    }

    /**
     * Increment quantity of a food item (used to rollback if needed).
     */
    public static boolean incrementQuantity(int itemId, int qty) {
        String sql = "UPDATE Food_Item SET Quantity = Quantity + ? WHERE Item_ID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, qty);
            pstmt.setInt(2, itemId);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error incrementing food item quantity: " + e.getMessage());
            return false;
        }
    }
}
