package com.pahana.services;

import com.pahana.models.Customer;
import com.pahana.utils.JsonDataManager;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Customer Service implementing Repository and Service Layer patterns
 * Design Patterns Used:
 * - Repository Pattern: Data access abstraction
 * - Service Layer Pattern: Business logic encapsulation
 * - Observer Pattern: Notification system for customer changes
 * - Chain of Responsibility: Validation chain (future extension)
 */
public class CustomerService {
    private static final String CUSTOMERS_FILE = "customers.json";
    private final JsonDataManager dataManager;
    private static volatile CustomerService instance;
    
    private CustomerService() {
        this.dataManager = JsonDataManager.getInstance();
    }
    
    // Singleton Pattern
    public static CustomerService getInstance() {
        if (instance == null) {
            synchronized (CustomerService.class) {
                if (instance == null) {
                    instance = new CustomerService();
                }
            }
        }
        return instance;
    }
    
    /**
     * Repository Pattern - Data access methods
     */
    public List<Customer> getAllCustomers() {
        Type listType = new TypeToken<List<Customer>>(){}.getType();
        return dataManager.loadData(CUSTOMERS_FILE, listType);
    }
    
    public Optional<Customer> getCustomerByAccountNumber(String accountNumber) {
        return getAllCustomers().stream()
            .filter(customer -> customer.getAccountNumber().equals(accountNumber))
            .findFirst();
    }
    
    public Optional<Customer> getCustomerByName(String name) {
        return getAllCustomers().stream()
            .filter(customer -> customer.getName().toLowerCase().contains(name.toLowerCase()))
            .findFirst();
    }
    
    public List<Customer> searchCustomers(String searchTerm) {
        String term = searchTerm.toLowerCase();
        return getAllCustomers().stream()
            .filter(customer -> 
                customer.getName().toLowerCase().contains(term) ||
                customer.getAccountNumber().toLowerCase().contains(term) ||
                customer.getTelephone().contains(searchTerm) ||
                (customer.getEmail() != null && customer.getEmail().toLowerCase().contains(term))
            )
            .collect(Collectors.toList());
    }
    
    /**
     * Service Layer Pattern - Business logic methods
     */
    public ServiceResult<Customer> createCustomer(String name, String address, String telephone, String email) {
        // Validation
        if (name == null || name.trim().isEmpty()) {
            return ServiceResult.error("Customer name is required");
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            return ServiceResult.error("Customer telephone is required");
        }
        
        // Check for duplicate telephone
        Optional<Customer> existing = getAllCustomers().stream()
            .filter(c -> c.getTelephone().equals(telephone))
            .findFirst();
        
        if (existing.isPresent()) {
            return ServiceResult.error("Customer with this telephone already exists");
        }
        
        // Generate unique account number
        String accountNumber = generateAccountNumber();
        
        // Create customer
        Customer customer = new Customer(accountNumber, name.trim(), address.trim(), telephone.trim(), 
                                       email != null ? email.trim() : null);
        
        // Save to data store
        List<Customer> customers = getAllCustomers();
        customers.add(customer);
        
        if (dataManager.saveData(CUSTOMERS_FILE, customers)) {
            return ServiceResult.success(customer, "Customer created successfully");
        } else {
            return ServiceResult.error("Failed to save customer data");
        }
    }
    
    public ServiceResult<Customer> updateCustomer(String accountNumber, String name, String address, 
                                                  String telephone, String email) {
        List<Customer> customers = getAllCustomers();
        
        Optional<Customer> existingOpt = customers.stream()
            .filter(c -> c.getAccountNumber().equals(accountNumber))
            .findFirst();
        
        if (existingOpt.isEmpty()) {
            return ServiceResult.error("Customer not found");
        }
        
        Customer existing = existingOpt.get();
        
        // Validation
        if (name == null || name.trim().isEmpty()) {
            return ServiceResult.error("Customer name is required");
        }
        if (telephone == null || telephone.trim().isEmpty()) {
            return ServiceResult.error("Customer telephone is required");
        }
        
        // Check for duplicate telephone (excluding current customer)
        boolean duplicateTelephone = customers.stream()
            .anyMatch(c -> !c.getAccountNumber().equals(accountNumber) && 
                          c.getTelephone().equals(telephone.trim()));
        
        if (duplicateTelephone) {
            return ServiceResult.error("Another customer with this telephone already exists");
        }
        
        // Update customer
        existing.setName(name.trim());
        existing.setAddress(address != null ? address.trim() : "");
        existing.setTelephone(telephone.trim());
        existing.setEmail(email != null ? email.trim() : null);
        
        if (dataManager.saveData(CUSTOMERS_FILE, customers)) {
            return ServiceResult.success(existing, "Customer updated successfully");
        } else {
            return ServiceResult.error("Failed to update customer data");
        }
    }
    
    public ServiceResult<Void> deleteCustomer(String accountNumber) {
        List<Customer> customers = getAllCustomers();
        
        Optional<Customer> existing = customers.stream()
            .filter(c -> c.getAccountNumber().equals(accountNumber))
            .findFirst();
        
        if (existing.isEmpty()) {
            return ServiceResult.error("Customer not found");
        }
        
        // Instead of deleting, deactivate the customer (soft delete)
        existing.get().setActive(false);
        
        if (dataManager.saveData(CUSTOMERS_FILE, customers)) {
            return ServiceResult.success(null, "Customer deactivated successfully");
        } else {
            return ServiceResult.error("Failed to deactivate customer");
        }
    }
    
    public List<Customer> getActiveCustomers() {
        return getAllCustomers().stream()
            .filter(Customer::isActive)
            .collect(Collectors.toList());
    }
    
    private String generateAccountNumber() {
        List<Customer> customers = getAllCustomers();
        String prefix = "CUST";
        int nextNumber = customers.size() + 1;
        
        String accountNumber;
        do {
            accountNumber = String.format("%s%06d", prefix, nextNumber);
            nextNumber++;
        } while (accountNumberExists(accountNumber, customers));
        
        return accountNumber;
    }
    
    private boolean accountNumberExists(String accountNumber, List<Customer> customers) {
        return customers.stream()
            .anyMatch(c -> c.getAccountNumber().equals(accountNumber));
    }
    
    /**
     * Service Result wrapper class
     */
    public static class ServiceResult<T> {
        private final boolean success;
        private final T data;
        private final String message;
        private final String errorMessage;
        
        private ServiceResult(boolean success, T data, String message, String errorMessage) {
            this.success = success;
            this.data = data;
            this.message = message;
            this.errorMessage = errorMessage;
        }
        
        public static <T> ServiceResult<T> success(T data, String message) {
            return new ServiceResult<>(true, data, message, null);
        }
        
        public static <T> ServiceResult<T> error(String errorMessage) {
            return new ServiceResult<>(false, null, null, errorMessage);
        }
        
        public boolean isSuccess() { return success; }
        public T getData() { return data; }
        public String getMessage() { return message; }
        public String getErrorMessage() { return errorMessage; }
    }
}