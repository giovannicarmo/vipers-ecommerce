package com.vipers.ecommerce.infrastructure.persistence.repository

import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.model.Order
import com.vipers.ecommerce.domain.model.Product
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.CustomerJpaRepository
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.ProductJpaRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers
import java.math.BigDecimal

@SpringBootTest
@Testcontainers
class OrderRepositoryAdapterTest @Autowired constructor(
    private val orderRepositoryAdapter: OrderRepositoryAdapter,
    private val customerRepositoryAdapter: CustomerRepositoryAdapter,
    private val productRepositoryAdapter: ProductRepositoryAdapter,
    private val customerJpaRepository: CustomerJpaRepository,
    private val productJpaRepository: ProductJpaRepository
) {

    companion object {
        @Container
        private val postgres = PostgreSQLContainer<Nothing>("postgres:16.3-alpine")

        @JvmStatic
        @DynamicPropertySource
        fun datasourceConfig(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.url", postgres::getJdbcUrl)
            registry.add("spring.datasource.username", postgres::getUsername)
            registry.add("spring.datasource.password", postgres::getPassword)
        }
    }

    @Test
    fun `should save and find orders by customer`() {
        val customer = customerRepositoryAdapter.save(Customer(name = "Alice", email = "alice@example.com"))
        val product = productRepositoryAdapter.save(Product(title = "Keyboard", price = BigDecimal("99.90")))

        val order = Order.create(
            customerId = customer.id!!,
            orderItems = listOf(Order.OrderItem(product = product, quantity = 2))
        )

        val savedOrder = orderRepositoryAdapter.save(order)
        assertNotNull(savedOrder.id)

        val orders = orderRepositoryAdapter.findAllByCustomerId(customer.id!!)
        assertEquals(1, orders.size)
        assertEquals(customer.id, orders.first().customerId)
    }
}
