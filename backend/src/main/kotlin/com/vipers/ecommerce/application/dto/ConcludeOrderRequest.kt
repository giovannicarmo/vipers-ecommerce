package com.vipers.ecommerce.application.dto

data class ConcludeOrderRequest(
    val customerId: Int,
    val orderProducts: List<OrderProductDto>
)
