package foodbank.model;

/**
 * Model class for Food Bank Manager
 */
public class FoodBankManager {
    private int managerId;
    private String name;
    private String contact;
    private String email;
    private String role;
    
    public FoodBankManager() {
    }
    
    public FoodBankManager(String name, String contact, String email, String role) {
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.role = role;
    }
    
    public FoodBankManager(int managerId, String name, String contact, String email, String role) {
        this.managerId = managerId;
        this.name = name;
        this.contact = contact;
        this.email = email;
        this.role = role;
    }
    
    // Getters and Setters
    public int getManagerId() {
        return managerId;
    }
    
    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    @Override
    public String toString() {
        return "FoodBankManager{" +
                "managerId=" + managerId +
                ", name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
