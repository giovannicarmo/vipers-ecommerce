package com.vipers.ecommerce.domain.model;

/**
 * OrderProduct domain model using Java Record.
 * Represents the relationship between an order and a product with quantity.
 */
public record OrderProduct(
    Product product,
    int quantity
) {
    /**
     * Compact constructor with validation.
     */
    public OrderProduct {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }
}
