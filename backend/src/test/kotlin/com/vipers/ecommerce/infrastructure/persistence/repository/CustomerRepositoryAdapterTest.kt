package com.vipers.ecommerce.infrastructure.persistence.repository

import com.vipers.ecommerce.domain.model.Customer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Container
import org.testcontainers.junit.jupiter.Testcontainers

@SpringBootTest
@Testcontainers
class CustomerRepositoryAdapterTest @Autowired constructor(
    private val adapter: CustomerRepositoryAdapter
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
    fun `should save and retrieve customer`() {
        val saved = adapter.save(Customer(name = "Alice", email = "alice@example.com"))

        assertNotNull(saved.id)
        val found = adapter.findById(saved.id!!)
        assertNotNull(found)
        assertEquals("Alice", found!!.name)
    }

    @Test
    fun `should find customer by email`() {
        adapter.save(Customer(name = "Bob", email = "bob@example.com"))

        val found = adapter.findByEmail("bob@example.com")

        assertNotNull(found)
        assertEquals("Bob", found!!.name)
    }

    @Test
    fun `should return null when not found`() {
        assertNull(adapter.findById(999))
    }
}
