package com.vipers.ecommerce.application.dto

import java.math.BigDecimal

data class OrderDto(
    val id: Int? = null,
    val customerId: Int,
    val createdAt: String,
    val totalAmount: BigDecimal,
    val orderProducts: List<OrderProductDto>
)
