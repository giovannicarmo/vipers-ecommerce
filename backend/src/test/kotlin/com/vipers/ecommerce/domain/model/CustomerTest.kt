package com.vipers.ecommerce.domain.model

import com.vipers.ecommerce.domain.exception.ValidationException
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class CustomerTest {

    @Test
    fun `should create customer when data is valid`() {
        val customer = Customer(id = 1, name = "John Doe", email = "john.doe@example.com")

        assertEquals(1, customer.id)
        assertEquals("John Doe", customer.name)
        assertEquals("john.doe@example.com", customer.email)
    }

    @Test
    fun `should throw when name is invalid`() {
        assertThrows(ValidationException::class.java) {
            Customer(id = 1, name = "J", email = "john.doe@example.com")
        }
    }

    @Test
    fun `should throw when email is invalid`() {
        assertThrows(ValidationException::class.java) {
            Customer(id = 1, name = "John Doe", email = "invalid-email")
        }
    }
}
