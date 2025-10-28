package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import java.math.BigDecimal

data class Product(
    val id: Int? = null,
    val title: String,
    val price: BigDecimal,
    val description: String = ""
) {
    init {
        validate()
    }

    private fun validate() {
        if (title.isBlank()) {
            throw ValidationException("Product title cannot be blank")
        }

        if (price < BigDecimal.ZERO) {
            throw ValidationException("Product price cannot be negative")
        }
    }
}
