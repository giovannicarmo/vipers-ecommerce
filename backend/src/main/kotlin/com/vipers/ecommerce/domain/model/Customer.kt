package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import com.vipers.ecommerce.domain.util.isValidEmail
import com.vipers.ecommerce.domain.util.isValidName

data class Customer(
    val id: Int? = null,
    val name: String,
    val email: String,
    val orders: List<Order> = emptyList()
) {
    init {
        validate()
    }

    private fun validate() {
        if (name.isBlank() || name.length < 3 || !name.isValidName()) {
            throw ValidationException("Invalid name")
        }

        if (email.isBlank() || !email.isValidEmail()) {
            throw ValidationException("Invalid email")
        }
    }
}
