package com.pahana.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

public class Customer {
    private String accountNumber;
    private String name;
    private String address;
    private String telephone;
    private String email;
    private LocalDateTime registrationDate;
    private boolean isActive;
    private List<String> purchaseHistory;
    private double totalPurchases;
    
    public Customer() {
        this.purchaseHistory = new ArrayList<>();
        this.registrationDate = LocalDateTime.now();
        this.isActive = true;
        this.totalPurchases = 0.0;
    }
    
    public Customer(String accountNumber, String name, String address, String telephone, String email) {
        this();
        this.accountNumber = accountNumber;
        this.name = name;
        this.address = address;
        this.telephone = telephone;
        this.email = email;
    }
    
    // Getters and Setters
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    public List<String> getPurchaseHistory() { return purchaseHistory; }
    public void setPurchaseHistory(List<String> purchaseHistory) { this.purchaseHistory = purchaseHistory; }
    
    public double getTotalPurchases() { return totalPurchases; }
    public void setTotalPurchases(double totalPurchases) { this.totalPurchases = totalPurchases; }
    
    public void addPurchase(String transactionId, double amount) {
        this.purchaseHistory.add(transactionId);
        this.totalPurchases += amount;
    }
}