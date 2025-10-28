package com.vipers.ecommerce.application.dto;

import java.math.BigDecimal;

/**
 * Product Data Transfer Object using Java Record.
 */
public record ProductDto(
    Integer id,
    String title,
    BigDecimal price,
    String description
) {}
