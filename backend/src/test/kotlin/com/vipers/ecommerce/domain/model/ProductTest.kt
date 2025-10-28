package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class ProductTest {

    @Test
    fun `should create product when valid`() {
        val product = Product(id = 1, title = "Keyboard", price = BigDecimal("99.90"), description = "Mechanical")

        assertEquals(1, product.id)
        assertEquals("Keyboard", product.title)
        assertEquals(BigDecimal("99.90"), product.price)
    }

    @Test
    fun `should throw when title is blank`() {
        assertThrows(ValidationException::class.java) {
            Product(id = 1, title = " ", price = BigDecimal.ONE)
        }
    }

    @Test
    fun `should throw when price is negative`() {
        assertThrows(ValidationException::class.java) {
            Product(id = 1, title = "Keyboard", price = BigDecimal("-1.00"))
        }
    }
}
