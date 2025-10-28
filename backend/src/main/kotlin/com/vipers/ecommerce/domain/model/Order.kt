package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import java.math.BigDecimal
import java.time.Instant

class Order private constructor(
    val id: Int? = null,
    val customerId: Int,
    val createdAt: Instant = Instant.now(),
    val products: List<OrderItem>,
    val totalAmount: BigDecimal
) {
    init {
        validate()
    }

    private fun validate() {
        if (customerId <= 0) {
            throw ValidationException("Order must have a valid customer")
        }

        if (products.isEmpty()) {
            throw ValidationException("Order must have at least one product")
        }

        if (totalAmount < BigDecimal.ZERO) {
            throw ValidationException("Total amount cannot be negative")
        }
    }

    data class OrderItem(
        val product: Product,
        val quantity: Int
    ) {
        init {
            if (quantity <= 0) {
                throw ValidationException("Quantity must be greater than zero")
            }
        }
    }

    companion object {
        fun create(customerId: Int, orderItems: List<OrderItem>): Order {
            val total = calculateTotal(orderItems)
            return Order(
                customerId = customerId,
                products = orderItems,
                totalAmount = total
            )
        }

        fun restore(
            id: Int?,
            customerId: Int,
            createdAt: Instant,
            orderItems: List<OrderItem>,
            totalAmount: BigDecimal
        ): Order {
            val computed = calculateTotal(orderItems)
            if (computed != totalAmount) {
                throw ValidationException("Stored total amount does not match calculated total")
            }
            return Order(
                id = id,
                customerId = customerId,
                createdAt = createdAt,
                products = orderItems,
                totalAmount = totalAmount
            )
        }

        private fun calculateTotal(orderItems: List<OrderItem>): BigDecimal =
            orderItems.fold(BigDecimal.ZERO) { acc, item ->
                acc + (item.product.price * item.quantity.toBigDecimal())
            }
    }
}
