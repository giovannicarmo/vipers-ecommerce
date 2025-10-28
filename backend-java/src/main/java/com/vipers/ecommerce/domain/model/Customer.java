package com.vipers.ecommerce.domain.model;

import com.vipers.ecommerce.domain.validation.ValidationUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Customer domain model with business logic.
 * Represents a customer with name and email validation.
 */
public class Customer {
    
    private final Integer id;
    private final String name;
    private final String email;
    private final List<Order> orders;
    
    /**
     * Constructor for creating a customer.
     */
    public Customer(Integer id, String name, String email, List<Order> orders) {
        ValidationUtils.validateName(name);
        ValidationUtils.validateEmail(email);
        
        this.id = id;
        this.name = name;
        this.email = email;
        this.orders = orders != null ? List.copyOf(orders) : List.of();
    }
    
    /**
     * Creates a new customer without an ID and orders.
     */
    public static Customer createNew(String name, String email) {
        return new Customer(null, name, email, List.of());
    }
    
    // Getters
    public Integer getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public List<Order> getOrders() {
        return orders;
    }
    
    /**
     * Creates a new Customer with updated orders (defensive copy).
     */
    public Customer withOrders(List<Order> newOrders) {
        return new Customer(this.id, this.name, this.email, newOrders);
    }
}
