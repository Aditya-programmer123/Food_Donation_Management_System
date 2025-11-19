package foodbank.dao;

import foodbank.config.DBConnection;
import foodbank.model.Donor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Donor
 */
public class DonorDAO {
    
    /**
     * Add a new donor
     */
    public static boolean addDonor(Donor donor) {
        String sql = "INSERT INTO Donor (Name, Contact, Gov_ID, Address, Manager_ID) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, donor.getName());
            pstmt.setString(2, donor.getContact());
            pstmt.setString(3, donor.getGovId());
            pstmt.setString(4, donor.getAddress());
            pstmt.setInt(5, donor.getManagerId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding donor: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get a donor by ID
     */
    public static Donor getDonorById(int donorId) {
        String sql = "SELECT * FROM Donor WHERE Donor_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, donorId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Donor(
                    rs.getInt("Donor_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Gov_ID"),
                    rs.getString("Address"),
                    rs.getInt("Manager_ID")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving donor: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all donors
     */
    public static List<Donor> getAllDonors() {
        List<Donor> donors = new ArrayList<>();
        String sql = "SELECT * FROM Donor";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                donors.add(new Donor(
                    rs.getInt("Donor_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Gov_ID"),
                    rs.getString("Address"),
                    rs.getInt("Manager_ID")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving donors: " + e.getMessage());
        }
        return donors;
    }
    
    /**
     * Update donor information
     */
    public static boolean updateDonor(Donor donor) {
        String sql = "UPDATE Donor SET Name = ?, Contact = ?, Gov_ID = ?, Address = ?, Manager_ID = ? WHERE Donor_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, donor.getName());
            pstmt.setString(2, donor.getContact());
            pstmt.setString(3, donor.getGovId());
            pstmt.setString(4, donor.getAddress());
            pstmt.setInt(5, donor.getManagerId());
            pstmt.setInt(6, donor.getDonorId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating donor: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a donor
     */
    public static boolean deleteDonor(int donorId) {
        String sql = "DELETE FROM Donor WHERE Donor_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, donorId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting donor: " + e.getMessage());
            return false;
        }
    }
}
