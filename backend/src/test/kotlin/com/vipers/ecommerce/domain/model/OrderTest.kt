package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class OrderTest {

    private val productA = Product(id = 1, title = "Keyboard", price = BigDecimal("99.90"))
    private val productB = Product(id = 2, title = "Mouse", price = BigDecimal("49.90"))

    @Test
    fun `should calculate total amount correctly`() {
        val order = Order.create(
            customerId = 10,
            orderItems = listOf(
                Order.OrderItem(product = productA, quantity = 2),
                Order.OrderItem(product = productB, quantity = 1)
            )
        )

        assertEquals(BigDecimal("249.70"), order.totalAmount)
        assertEquals(2, order.products.size)
    }

    @Test
    fun `should fail when customer id is invalid`() {
        assertThrows(ValidationException::class.java) {
            Order.create(
                customerId = 0,
                orderItems = listOf(Order.OrderItem(product = productA, quantity = 1))
            )
        }
    }

    @Test
    fun `should fail when no products`() {
        assertThrows(ValidationException::class.java) {
            Order.create(customerId = 1, orderItems = emptyList())
        }
    }

    @Test
    fun `should fail when quantity is zero`() {
        assertThrows(ValidationException::class.java) {
            Order.OrderItem(product = productA, quantity = 0)
        }
    }
}
