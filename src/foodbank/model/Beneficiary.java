package foodbank.model;

/**
 * Model class for Beneficiary
 */
public class Beneficiary {
    private int beneficiaryId;
    private String name;
    private String contact;
    private String govId;
    private String address;
    private int itemId;
    private int donatedQuantity;
    
    public Beneficiary() {
    }
    
    public Beneficiary(String name, String contact, String govId, String address, int itemId) {
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.itemId = itemId;
    }
    
    public Beneficiary(String name, String contact, String govId, String address, int itemId, int donatedQuantity) {
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.itemId = itemId;
        this.donatedQuantity = donatedQuantity;
    }
    
    public Beneficiary(int beneficiaryId, String name, String contact, String govId, String address, int itemId) {
        this.beneficiaryId = beneficiaryId;
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.itemId = itemId;
    }
    
    public Beneficiary(int beneficiaryId, String name, String contact, String govId, String address, int itemId, int donatedQuantity) {
        this.beneficiaryId = beneficiaryId;
        this.name = name;
        this.contact = contact;
        this.govId = govId;
        this.address = address;
        this.itemId = itemId;
        this.donatedQuantity = donatedQuantity;
    }
    
    // Getters and Setters
    public int getBeneficiaryId() {
        return beneficiaryId;
    }
    
    public void setBeneficiaryId(int beneficiaryId) {
        this.beneficiaryId = beneficiaryId;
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
    
    public int getItemId() {
        return itemId;
    }
    
    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public int getDonatedQuantity() {
        return donatedQuantity;
    }

    public void setDonatedQuantity(int donatedQuantity) {
        this.donatedQuantity = donatedQuantity;
    }
    
    @Override
    public String toString() {
        return "Beneficiary{" +
                "beneficiaryId=" + beneficiaryId +
                ", name='" + name + '\'' +
                ", contact='" + contact + '\'' +
                ", govId='" + govId + '\'' +
                ", address='" + address + '\'' +
                ", itemId=" + itemId +
                ", donatedQuantity=" + donatedQuantity +
                '}';
    }
}
