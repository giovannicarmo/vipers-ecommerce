package com.vipers.ecommerce.application.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Order Data Transfer Object using Java Record.
 */
public record OrderDto(
    Integer id,
    
    @NotNull(message = "Customer ID is required")
    Integer customerId,
    
    LocalDateTime createdAt,
    List<OrderProductDto> orderProducts,
    BigDecimal totalAmount
) {}
