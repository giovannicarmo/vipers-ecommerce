package com.vipers.ecommerce.domain.model;

import com.vipers.ecommerce.domain.exception.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Order domain model with business logic.
 * Represents an order with total amount calculation.
 */
public class Order {
    
    private final Integer id;
    private final Integer customerId;
    private final LocalDateTime createdAt;
    private final List<OrderProduct> orderProducts;
    private final BigDecimal totalAmount;
    
    /**
     * Constructor for creating an order.
     */
    public Order(Integer id, Integer customerId, LocalDateTime createdAt, 
                 List<OrderProduct> orderProducts) {
        validateOrder(customerId, orderProducts);
        
        this.id = id;
        this.customerId = customerId;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.orderProducts = orderProducts != null ? List.copyOf(orderProducts) : List.of();
        this.totalAmount = calculateTotalAmount();
    }
    
    /**
     * Creates a new order without an ID.
     */
    public static Order createNew(Integer customerId, List<OrderProduct> orderProducts) {
        return new Order(null, customerId, LocalDateTime.now(), orderProducts);
    }
    
    /**
     * Validates order business rules.
     */
    private void validateOrder(Integer customerId, List<OrderProduct> orderProducts) {
        if (customerId == null) {
            throw new ValidationException("Order must have a customer.");
        }
        if (orderProducts == null || orderProducts.isEmpty()) {
            throw new ValidationException("Order must have at least one product.");
        }
    }
    
    /**
     * Calculates total amount from all order products.
     */
    private BigDecimal calculateTotalAmount() {
        return orderProducts.stream()
            .map(op -> op.product().price().multiply(BigDecimal.valueOf(op.quantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    // Getters
    public Integer getId() {
        return id;
    }
    
    public Integer getCustomerId() {
        return customerId;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public List<OrderProduct> getOrderProducts() {
        return orderProducts;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
}
