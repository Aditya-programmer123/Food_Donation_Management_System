package foodbank.dao;

import foodbank.config.DBConnection;
import foodbank.model.FoodBankManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for FoodBankManager
 */
public class FoodBankManagerDAO {
    
    /**
     * Add a new manager to the database
     */
    public static boolean addManager(FoodBankManager manager) {
        String sql = "INSERT INTO Food_Bank_Manager (Name, Contact, Email, Role) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, manager.getName());
            pstmt.setString(2, manager.getContact());
            pstmt.setString(3, manager.getEmail());
            pstmt.setString(4, manager.getRole());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding manager: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get a manager by ID
     */
    public static FoodBankManager getManagerById(int managerId) {
        String sql = "SELECT * FROM Food_Bank_Manager WHERE Manager_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, managerId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new FoodBankManager(
                    rs.getInt("Manager_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Email"),
                    rs.getString("Role")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving manager: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all managers
     */
    public static List<FoodBankManager> getAllManagers() {
        List<FoodBankManager> managers = new ArrayList<>();
        String sql = "SELECT * FROM Food_Bank_Manager";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                managers.add(new FoodBankManager(
                    rs.getInt("Manager_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Email"),
                    rs.getString("Role")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving managers: " + e.getMessage());
        }
        return managers;
    }
    
    /**
     * Update manager information
     */
    public static boolean updateManager(FoodBankManager manager) {
        String sql = "UPDATE Food_Bank_Manager SET Name = ?, Contact = ?, Email = ?, Role = ? WHERE Manager_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, manager.getName());
            pstmt.setString(2, manager.getContact());
            pstmt.setString(3, manager.getEmail());
            pstmt.setString(4, manager.getRole());
            pstmt.setInt(5, manager.getManagerId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating manager: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a manager
     */
    public static boolean deleteManager(int managerId) {
        String sql = "DELETE FROM Food_Bank_Manager WHERE Manager_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, managerId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting manager: " + e.getMessage());
            return false;
        }
    }
}
