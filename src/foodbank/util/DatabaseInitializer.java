package foodbank.util;

import foodbank.config.DBConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 * Database initialization utility
 */
public class DatabaseInitializer {
    
    public static void initializeDatabase() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            
            // Check if managers exist
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM Food_Bank_Manager");
            rs.next();
            int managerCount = rs.getInt("count");
            
            if (managerCount == 0) {
                System.out.println("Adding sample managers...");
                stmt.executeUpdate("INSERT INTO Food_Bank_Manager (Name, Contact, Email, Role) VALUES ('John Manager', '9876543210', 'john@foodbank.com', 'Admin')");
                stmt.executeUpdate("INSERT INTO Food_Bank_Manager (Name, Contact, Email, Role) VALUES ('Jane Smith', '9876543211', 'jane@foodbank.com', 'Manager')");
            }
            
            stmt.close();
            conn.close();
            System.out.println("Database initialized!");
            
        } catch (Exception e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}
