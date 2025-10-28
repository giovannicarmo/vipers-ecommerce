package com.vipers.ecommerce.domain.model;

import com.vipers.ecommerce.domain.exception.ValidationException;
import java.math.BigDecimal;

/**
 * Product domain model using Java Record.
 * Immutable representation of a product with validation logic.
 */
public record Product(
    Integer id,
    String title,
    BigDecimal price,
    String description
) {
    /**
     * Compact constructor with validation.
     */
    public Product {
        if (title == null || title.isBlank()) {
            throw new ValidationException("Product title cannot be empty");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Product price must be non-negative");
        }
        if (description == null) {
            description = "";
        }
    }
    
    /**
     * Creates a new Product without an ID (for new products before persistence).
     */
    public static Product createNew(String title, BigDecimal price, String description) {
        return new Product(null, title, price, description);
    }
}
