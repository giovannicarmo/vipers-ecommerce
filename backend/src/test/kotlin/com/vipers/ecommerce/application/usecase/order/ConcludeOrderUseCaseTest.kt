package com.vipers.ecommerce.application.usecase.order

import com.vipers.ecommerce.application.dto.ConcludeOrderRequest
import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.dto.OrderProductDto
import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.domain.exception.BusinessException
import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.model.Order
import com.vipers.ecommerce.domain.model.Product
import com.vipers.ecommerce.domain.repository.CustomerRepository
import com.vipers.ecommerce.domain.repository.OrderRepository
import com.vipers.ecommerce.domain.repository.ProductRepository
import io.mockk.CapturingSlot
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.time.Instant

class ConcludeOrderUseCaseTest {

    private val customerRepository: CustomerRepository = mockk()
    private val productRepository: ProductRepository = mockk(relaxed = true)
    private val orderRepository: OrderRepository = mockk()

    private lateinit var useCase: ConcludeOrderUseCase

    @BeforeEach
    fun setup() {
        useCase = ConcludeOrderUseCase(customerRepository, productRepository, orderRepository)
    }

    @Test
    fun `should conclude order with existing products`() {
        val customer = Customer(id = 5, name = "Alice", email = "alice@example.com")
        val product = Product(id = 1, title = "Keyboard", price = BigDecimal("99.90"))
        val request = ConcludeOrderRequest(
            customerId = 5,
            orderProducts = listOf(
                OrderProductDto(
                    product = ProductDto(id = 1, title = product.title, price = product.price, description = product.description),
                    quantity = 2
                )
            )
        )

        every { customerRepository.findById(5) } returns customer
        every { productRepository.findAllByIds(match { it.contains(1) }) } returns listOf(product)
        every { productRepository.saveAll(any()) } returns emptyList()

        val savedOrder = Order.restore(
            id = 100,
            customerId = 5,
            createdAt = Instant.now(),
            orderItems = listOf(Order.OrderItem(product = product, quantity = 2)),
            totalAmount = BigDecimal("199.80")
        )
        every { orderRepository.save(any()) } returns savedOrder

        val result: OrderDto = useCase(request)

        assertEquals(100, result.id)
        assertEquals(5, result.customerId)
        assertEquals(1, result.orderProducts.size)
        assertEquals(2, result.orderProducts.first().quantity)

        verify { orderRepository.save(match { it.customerId == 5 && it.products.size == 1 }) }
        verify(exactly = 0) { productRepository.saveAll(emptyList()) }
    }

    @Test
    fun `should persist new products when not found`() {
        val customer = Customer(id = 7, name = "Bob", email = "bob@example.com")
        val newProductDto = ProductDto(id = null, title = "Mouse", price = BigDecimal("49.90"), description = "Wireless")
        val request = ConcludeOrderRequest(
            customerId = 7,
            orderProducts = listOf(OrderProductDto(product = newProductDto, quantity = 1))
        )

        every { customerRepository.findById(7) } returns customer
        every { productRepository.findAllByIds(any()) } returns emptyList()

        val savedProduct = Product(id = 10, title = newProductDto.title, price = newProductDto.price, description = newProductDto.description)
        every { productRepository.saveAll(match { it.size == 1 }) } returns listOf(savedProduct)

        val savedOrder = Order.restore(
            id = 200,
            customerId = 7,
            createdAt = Instant.now(),
            orderItems = listOf(Order.OrderItem(product = savedProduct, quantity = 1)),
            totalAmount = BigDecimal("49.90")
        )
        val capturedOrder: CapturingSlot<Order> = slot()
        every { orderRepository.save(capture(capturedOrder)) } returns savedOrder

        val result = useCase(request)

        assertEquals(200, result.id)
        verify { productRepository.saveAll(match { it.first().title == "Mouse" }) }
        verify { orderRepository.save(any()) }
        assertEquals(BigDecimal("49.90"), capturedOrder.captured.totalAmount)
    }

    @Test
    fun `should throw when customer not found`() {
        val request = ConcludeOrderRequest(
            customerId = 99,
            orderProducts = emptyList()
        )
        every { customerRepository.findById(99) } returns null

        assertThrows(BusinessException::class.java) {
            useCase(request)
        }
    }
}
