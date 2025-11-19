package foodbank.dao;

import foodbank.config.DBConnection;
import foodbank.model.Beneficiary;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Beneficiary
 */
public class BeneficiaryDAO {
    
    /**
     * Add a new beneficiary
     */
    public static boolean addBeneficiary(Beneficiary beneficiary) {
        String sql = "INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID, Donated_Quantity) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, beneficiary.getName());
            pstmt.setString(2, beneficiary.getContact());
            pstmt.setString(3, beneficiary.getGovId());
            pstmt.setString(4, beneficiary.getAddress());
            if (beneficiary.getItemId() > 0) {
                pstmt.setInt(5, beneficiary.getItemId());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            // donated quantity may be 0 (or not set)
            pstmt.setInt(6, beneficiary.getDonatedQuantity());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error adding beneficiary: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get a beneficiary by ID
     */
    public static Beneficiary getBeneficiaryById(int beneficiaryId) {
        String sql = "SELECT * FROM Beneficiary WHERE Beneficiary_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, beneficiaryId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Beneficiary(
                    rs.getInt("Beneficiary_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Gov_ID"),
                    rs.getString("Address"),
                    rs.getInt("Item_ID"),
                    rs.getInt("Donated_Quantity")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving beneficiary: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Get all beneficiaries
     */
    public static List<Beneficiary> getAllBeneficiaries() {
        List<Beneficiary> beneficiaries = new ArrayList<>();
        String sql = "SELECT * FROM Beneficiary";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                beneficiaries.add(new Beneficiary(
                    rs.getInt("Beneficiary_ID"),
                    rs.getString("Name"),
                    rs.getString("Contact"),
                    rs.getString("Gov_ID"),
                    rs.getString("Address"),
                    rs.getInt("Item_ID"),
                    rs.getInt("Donated_Quantity")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving beneficiaries: " + e.getMessage());
        }
        return beneficiaries;
    }
    
    /**
     * Update beneficiary information
     */
    public static boolean updateBeneficiary(Beneficiary beneficiary) {
        String sql = "UPDATE Beneficiary SET Name = ?, Contact = ?, Gov_ID = ?, Address = ?, Item_ID = ?, Donated_Quantity = ? WHERE Beneficiary_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, beneficiary.getName());
            pstmt.setString(2, beneficiary.getContact());
            pstmt.setString(3, beneficiary.getGovId());
            pstmt.setString(4, beneficiary.getAddress());
            if (beneficiary.getItemId() > 0) {
                pstmt.setInt(5, beneficiary.getItemId());
            } else {
                pstmt.setNull(5, Types.INTEGER);
            }
            pstmt.setInt(6, beneficiary.getDonatedQuantity());
            pstmt.setInt(7, beneficiary.getBeneficiaryId());
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating beneficiary: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Delete a beneficiary
     */
    public static boolean deleteBeneficiary(int beneficiaryId) {
        String sql = "DELETE FROM Beneficiary WHERE Beneficiary_ID = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, beneficiaryId);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting beneficiary: " + e.getMessage());
            return false;
        }
    }

    /**
     * Atomically add a beneficiary and decrement food item quantity in a single transaction.
     * Returns true on success; false on failure (including insufficient stock).
     */
    public static boolean addBeneficiaryWithDonation(Beneficiary beneficiary, int donatedQty) {
        String updateFoodSql = "UPDATE Food_Item SET Quantity = Quantity - ? WHERE Item_ID = ? AND Quantity >= ?";
        String insertBenefSql = "INSERT INTO Beneficiary (Name, Contact, Gov_ID, Address, Item_ID, Donated_Quantity) VALUES (?, ?, ?, ?, ?, ?)";

        Connection conn = null;
        PreparedStatement updateFoodStmt = null;
        PreparedStatement insertBenefStmt = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            // Decrease available quantity if sufficient stock exists
            updateFoodStmt = conn.prepareStatement(updateFoodSql);
            updateFoodStmt.setInt(1, donatedQty);
            updateFoodStmt.setInt(2, beneficiary.getItemId());
            updateFoodStmt.setInt(3, donatedQty);

            int updated = updateFoodStmt.executeUpdate();
            if (updated == 0) {
                conn.rollback();
                return false; // insufficient stock or item missing
            }

            // Insert beneficiary record with donated quantity
            insertBenefStmt = conn.prepareStatement(insertBenefSql);
            insertBenefStmt.setString(1, beneficiary.getName());
            insertBenefStmt.setString(2, beneficiary.getContact());
            insertBenefStmt.setString(3, beneficiary.getGovId());
            insertBenefStmt.setString(4, beneficiary.getAddress());
            if (beneficiary.getItemId() > 0) {
                insertBenefStmt.setInt(5, beneficiary.getItemId());
            } else {
                insertBenefStmt.setNull(5, Types.INTEGER);
            }
            insertBenefStmt.setInt(6, donatedQty);

            int inserted = insertBenefStmt.executeUpdate();
            if (inserted == 0) {
                conn.rollback();
                return false;
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Error rolling back transaction: " + ex.getMessage());
            }
            System.err.println("Error adding beneficiary with donation: " + e.getMessage());
            return false;
        } finally {
            try { if (updateFoodStmt != null) updateFoodStmt.close(); } catch (SQLException ignored) {}
            try { if (insertBenefStmt != null) insertBenefStmt.close(); } catch (SQLException ignored) {}
            try { if (conn != null) conn.setAutoCommit(true); } catch (SQLException ignored) {}
            try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
        }
    }
}
