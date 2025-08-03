package com.pahana.models;

import java.time.LocalDateTime;

public class Item {
    private String itemId;
    private String isbn;
    private String title;
    private String author;
    private String category;
    private String description;
    private double price;
    private int stockQuantity;
    private int minStockLevel;
    private String publisher;
    private LocalDateTime addedDate;
    private boolean isActive;
    
    public Item() {
        this.addedDate = LocalDateTime.now();
        this.isActive = true;
        this.minStockLevel = 5;
    }
    
    public Item(String itemId, String isbn, String title, String author, String category, 
                double price, int stockQuantity) {
        this();
        this.itemId = itemId;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }
    
    // Getters and Setters
    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }
    
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    
    public int getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }
    
    public int getMinStockLevel() { return minStockLevel; }
    public void setMinStockLevel(int minStockLevel) { this.minStockLevel = minStockLevel; }
    
    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    
    public LocalDateTime getAddedDate() { return addedDate; }
    public void setAddedDate(LocalDateTime addedDate) { this.addedDate = addedDate; }
    
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { this.isActive = active; }
    
    public boolean isLowStock() {
        return stockQuantity <= minStockLevel;
    }
    
    public void decreaseStock(int quantity) {
        this.stockQuantity = Math.max(0, this.stockQuantity - quantity);
    }
    
    public void increaseStock(int quantity) {
        this.stockQuantity += quantity;
    }
}