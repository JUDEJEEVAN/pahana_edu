package com.pahana.models;

import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

/**
 * Transaction model representing a POS transaction
 * Design Patterns Used:
 * - Builder Pattern: For flexible transaction creation
 * - Strategy Pattern: For different payment methods (future extension)
 * - Composite Pattern: TransactionItem as part of Transaction
 * - Value Object Pattern: TransactionItem is immutable with calculated values
 */
public class Transaction {
    private String transactionId;
    private String customerAccountNumber;
    private String customerName;
    private List<TransactionItem> items;
    private double subtotal;
    private double taxAmount;
    private double discountAmount;
    private double totalAmount;
    private String paymentMethod;
    private LocalDateTime transactionDate;
    private String cashierId;
    private String cashierName;
    private TransactionStatus status;
    private static final double TAX_RATE = 0.08; // 8% tax rate for Sri Lanka
    
    public enum TransactionStatus {
        PENDING, COMPLETED, CANCELLED, REFUNDED
    }
    
    private Transaction(Builder builder) {
        this.transactionId = builder.transactionId;
        this.customerAccountNumber = builder.customerAccountNumber;
        this.customerName = builder.customerName;
        this.cashierId = builder.cashierId;
        this.cashierName = builder.cashierName;
        this.paymentMethod = builder.paymentMethod;
        this.items = new ArrayList<>();
        this.transactionDate = LocalDateTime.now();
        this.status = TransactionStatus.PENDING;
        this.discountAmount = 0.0;
    }
    
    // Builder Pattern Implementation
    public static class Builder {
        private String transactionId;
        private String customerAccountNumber;
        private String customerName;
        private String cashierId;
        private String cashierName;
        private String paymentMethod = "CASH";
        
        public Builder setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        
        public Builder setCustomer(String accountNumber, String name) {
            this.customerAccountNumber = accountNumber;
            this.customerName = name;
            return this;
        }
        
        public Builder setCashier(String cashierId, String cashierName) {
            this.cashierId = cashierId;
            this.cashierName = cashierName;
            return this;
        }
        
        public Builder setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }
        
        public Transaction build() {
            Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
            Objects.requireNonNull(cashierId, "Cashier ID cannot be null");
            return new Transaction(this);
        }
    }
    
    // Getters
    public String getTransactionId() { return transactionId; }
    public String getCustomerAccountNumber() { return customerAccountNumber; }
    public String getCustomerName() { return customerName; }
    public List<TransactionItem> getItems() { return new ArrayList<>(items); }
    public double getSubtotal() { return subtotal; }
    public double getTaxAmount() { return taxAmount; }
    public double getDiscountAmount() { return discountAmount; }
    public double getTotalAmount() { return totalAmount; }
    public String getPaymentMethod() { return paymentMethod; }
    public LocalDateTime getTransactionDate() { return transactionDate; }
    public String getCashierId() { return cashierId; }
    public String getCashierName() { return cashierName; }
    public TransactionStatus getStatus() { return status; }
    
    // Business Logic Methods
    public void addItem(String itemId, String itemTitle, int quantity, double unitPrice) {
        TransactionItem item = new TransactionItem(itemId, itemTitle, quantity, unitPrice);
        this.items.add(item);
        calculateTotals();
    }
    
    public void removeItem(String itemId) {
        this.items.removeIf(item -> item.getItemId().equals(itemId));
        calculateTotals();
    }
    
    public void applyDiscount(double discountAmount) {
        this.discountAmount = Math.max(0, discountAmount);
        calculateTotals();
    }
    
    public void calculateTotals() {
        this.subtotal = items.stream()
            .mapToDouble(TransactionItem::getTotalPrice)
            .sum();
        
        this.taxAmount = subtotal * TAX_RATE;
        this.totalAmount = subtotal + taxAmount - discountAmount;
    }
    
    public void markCompleted() {
        this.status = TransactionStatus.COMPLETED;
    }
    
    public void cancel() {
        this.status = TransactionStatus.CANCELLED;
    }
    
    // Value Object - TransactionItem (Immutable)
    public static class TransactionItem {
        private final String itemId;
        private final String itemTitle;
        private final int quantity;
        private final double unitPrice;
        private final double totalPrice;
        
        public TransactionItem(String itemId, String itemTitle, int quantity, double unitPrice) {
            this.itemId = Objects.requireNonNull(itemId);
            this.itemTitle = Objects.requireNonNull(itemTitle);
            this.quantity = Math.max(1, quantity);
            this.unitPrice = Math.max(0, unitPrice);
            this.totalPrice = this.quantity * this.unitPrice;
        }
        
        // Getters only (immutable)
        public String getItemId() { return itemId; }
        public String getItemTitle() { return itemTitle; }
        public int getQuantity() { return quantity; }
        public double getUnitPrice() { return unitPrice; }
        public double getTotalPrice() { return totalPrice; }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            TransactionItem that = (TransactionItem) obj;
            return Objects.equals(itemId, that.itemId);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(itemId);
        }
    }
}