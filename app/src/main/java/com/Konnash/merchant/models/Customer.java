package com.konnash.merchant.models;
import java.io.Serializable;
public class Customer implements Serializable {
    
    private String id;
    private String name;
    private String phone;
    private String address;
    private double balance;
    private String type; // "customer" or "supplier"
    private long createdAt;
    
    public Customer() {
    }
    
    public Customer(String name, String phone, String address, String type) {
        this.id = System.currentTimeMillis() + "";
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.type = type;
        this.balance = 0;
        this.createdAt = System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
    
    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", balance=" + balance +
                '}';
    }
}