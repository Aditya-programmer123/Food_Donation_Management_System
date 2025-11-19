import java.sql.*;
import foodbank.config.DBConnection;

public class CheckManagers {
    public static void main(String[] args) throws Exception {
        var conn = DBConnection.getConnection();
        var stmt = conn.createStatement();
        var rs = stmt.executeQuery("SELECT Manager_ID, Name, Contact FROM Food_Bank_Manager ORDER BY Manager_ID");
        
        System.out.println("\n=== EXISTING MANAGERS ===");
        while(rs.next()) {
            int id = rs.getInt("Manager_ID");
            String name = rs.getString("Name");
            String contact = rs.getString("Contact");
            System.out.println("Manager ID: " + id + " | Name: " + name + " | Contact: " + contact);
        }
        System.out.println("=======================\n");
        
        stmt.close();
        conn.close();
    }
}
