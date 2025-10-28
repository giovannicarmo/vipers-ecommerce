package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.repository.CustomerRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class GetAllCustomersUseCaseTest {

    private val customerRepository: CustomerRepository = mockk()
    private val useCase = GetAllCustomersUseCase(customerRepository)

    @Test
    fun `should return list of customers`() {
        val customers = listOf(
            Customer(id = 1, name = "Alice", email = "alice@example.com"),
            Customer(id = 2, name = "Bob", email = "bob@example.com")
        )
        every { customerRepository.findAll() } returns customers

        val result = useCase()

        val expected = customers.map(CustomerMapper::toDto)
        assertEquals(expected, result)
    }
}
