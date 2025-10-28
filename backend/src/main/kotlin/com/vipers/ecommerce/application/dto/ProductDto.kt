package com.vipers.ecommerce.application.dto

import java.math.BigDecimal

data class ProductDto(
    val id: Int? = null,
    val title: String,
    val price: BigDecimal,
    val description: String = ""
)
