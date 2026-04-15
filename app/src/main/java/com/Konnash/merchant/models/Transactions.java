package com.konnash.merchant.models;
import java.io.Serializable;
public class Transaction implements Serializable {
    
    private String id;
    private String type; // "in" or "out"
    private double amount;
    private String category;
    private String description;
    private long timestamp;
    private String customerId;
    
    public Transaction() {
    }
    
    public Transaction(String type, double amount, String category) {
        this.id = System.currentTimeMillis() + "";
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.timestamp = System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = descrip
    
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId
    
    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", category='" + category + '\'' +
                '}';
    }
}