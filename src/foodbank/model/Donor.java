package foodbank.model;

/**
 * Model class for Donor
 */
public class Donor {
    private int donorId;
    private String name;
    private String contact;
    private String govId;
    private String address;
    private int managerId;
    
    public Donor() {
    }
    
    public Donor(String name, String contact, String govId, String address, int managerId) {
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.managerId = managerId;
    }
    
    public Donor(int donorId, String name, String contact, String govId, String address, int managerId) {
        this.donorId = donorId;
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.managerId = managerId;
    }
    
    // Getters and Setters
    public int getDonorId() {
        return donorId;
    }
    
    public void setDonorId(int donorId) {
        this.donorId = donorId;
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
    
    public String getGovId() {
        return govId;
    }
    
    public void setGovId(String govId) {
        this.govId = govId;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public int getManagerId() {
        return managerId;
    }
    
    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }
    
    @Override
    public String toString() {
        return "Donor{" +
                "donorId=" + donorId +
                ", name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", govId='" + govId + '\'' +
                ", address='" + address + '\'' +
                ", managerId=" + managerId +
                '}';
    }
}
