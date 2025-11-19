package foodbank.model;

import java.time.LocalDate;

/**
 * Model class for Food Item
 */
public class FoodItem {
    private int itemId;
    private String itemName;
    private int quantity;
    private LocalDate expiryDate;
    private int stockLevel;
    private LocalDate donationDate;
    private int donorId;
    
    public FoodItem() {
    }
    
    public FoodItem(String itemName, int quantity, LocalDate expiryDate, int stockLevel, LocalDate donationDate, int donorId) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.stockLevel = stockLevel;
        this.donationDate = donationDate;
        this.donorId = donorId;
    }
    
    public FoodItem(int itemId, String itemName, int quantity, LocalDate expiryDate, int stockLevel, LocalDate donationDate, int donorId) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.stockLevel = stockLevel;
        this.donationDate = donationDate;
        this.donorId = donorId;
    }
    
    // Getters and Setters
    public int getItemId() {
        return itemId;
    }
    
    public void setItemId(int itemId) {
        this.itemId = itemId;
    }
    
    public String getItemName() {
        return itemName;
    }
    
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public int getStockLevel() {
        return stockLevel;
    }
    
    public void setStockLevel(int stockLevel) {
        this.stockLevel = stockLevel;
    }
    
    public LocalDate getDonationDate() {
        return donationDate;
    }
    
    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }
    
    public int getDonorId() {
        return donorId;
    }
    
    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }
    
    @Override
    public String toString() {
        return "FoodItem{" +
                "itemId=" + itemId +
                ", itemName='" + itemName + '\'' +
                ", quantity=" + quantity +
                ", expiryDate=" + expiryDate +
                ", stockLevel=" + stockLevel +
                ", donationDate=" + donationDate +
                ", donorId=" + donorId +
                '}';
    }
}
