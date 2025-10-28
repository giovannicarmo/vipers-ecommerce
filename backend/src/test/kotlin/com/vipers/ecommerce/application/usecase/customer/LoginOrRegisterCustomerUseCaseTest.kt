package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.exception.BusinessException
import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.repository.CustomerRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class LoginOrRegisterCustomerUseCaseTest {

    private val customerRepository: CustomerRepository = mockk(relaxed = true)
    private val useCase = LoginOrRegisterCustomerUseCase(customerRepository)

    @Test
    fun `should return existing customer when email matches`() {
        val existingCustomer = Customer(id = 1, name = "Alice", email = "alice@example.com")
        val request = CustomerDto(name = "Alice", email = "alice@example.com")

        every { customerRepository.findByEmail(request.email) } returns existingCustomer

        val result = useCase(request)

        assertEquals(CustomerMapper.toDto(existingCustomer), result)
        verify(exactly = 0) { customerRepository.save(any()) }
    }

    @Test
    fun `should throw when existing customer name differs`() {
        val existingCustomer = Customer(id = 1, name = "Alice", email = "alice@example.com")
        val request = CustomerDto(name = "Alicia", email = "alice@example.com")

        every { customerRepository.findByEmail(request.email) } returns existingCustomer

        assertThrows(BusinessException::class.java) {
            useCase(request)
        }
    }

    @Test
    fun `should register new customer when not found`() {
        val request = CustomerDto(name = "Bob", email = "bob@example.com")
        val savedCustomer = Customer(id = 10, name = request.name, email = request.email)

        every { customerRepository.findByEmail(request.email) } returns null
        every { customerRepository.save(any()) } returns savedCustomer

        val result = useCase(request)

        assertEquals(CustomerMapper.toDto(savedCustomer), result)
        verify { customerRepository.save(match { it.name == request.name && it.email == request.email }) }
    }
}
