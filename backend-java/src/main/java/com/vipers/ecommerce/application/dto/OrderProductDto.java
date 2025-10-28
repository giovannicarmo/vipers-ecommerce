package com.vipers.ecommerce.application.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * OrderProduct Data Transfer Object using Java Record.
 */
public record OrderProductDto(
    Integer orderId,
    
    @NotNull(message = "Product is required")
    ProductDto product,
    
    @Min(value = 1, message = "Quantity must be at least 1")
    int quantity
) {}
