package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.repository.CustomerRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class GetCustomerByIdUseCaseTest {

    private val customerRepository: CustomerRepository = mockk()
    private val useCase = GetCustomerByIdUseCase(customerRepository)

    @Test
    fun `should return customer dto when found`() {
        val customer = Customer(id = 5, name = "Alice", email = "alice@example.com")
        every { customerRepository.findById(5) } returns customer

        val result = useCase(5)

        assertEquals(CustomerMapper.toDto(customer), result)
    }

    @Test
    fun `should return null when customer not found`() {
        every { customerRepository.findById(10) } returns null

        val result = useCase(10)

        assertNull(result)
    }
}
