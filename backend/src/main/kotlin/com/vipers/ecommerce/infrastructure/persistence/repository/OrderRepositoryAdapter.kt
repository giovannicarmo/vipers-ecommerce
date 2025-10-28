package com.vipers.ecommerce.infrastructure.persistence.repository

import com.vipers.ecommerce.domain.model.Order
import com.vipers.ecommerce.domain.repository.OrderRepository
import com.vipers.ecommerce.infrastructure.persistence.mapper.OrderPersistenceMapper
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.CustomerJpaRepository
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.OrderJpaRepository
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.ProductJpaRepository
import org.springframework.stereotype.Repository

@Repository
class OrderRepositoryAdapter(
    private val orderJpaRepository: OrderJpaRepository,
    private val customerJpaRepository: CustomerJpaRepository,
    private val productJpaRepository: ProductJpaRepository,
    private val orderPersistenceMapper: OrderPersistenceMapper
) : OrderRepository {
    override fun findAllByCustomerId(customerId: Int): List<Order> =
        orderJpaRepository.findAllByCustomer_Id(customerId)
            .map(orderPersistenceMapper::toDomain)

    override fun save(order: Order): Order {
        val customerEntity = customerJpaRepository.findById(order.customerId)
            .orElseThrow { IllegalArgumentException("Customer with ID ${order.customerId} not found") }

        val productIds = order.products.mapNotNull { it.product.id }.distinct()
        val productEntities = productJpaRepository.findAllById(productIds).associateBy { it.id }

        if (productEntities.size != productIds.size) {
            throw IllegalArgumentException("One or more products referenced by the order were not found")
        }

        val entity = orderPersistenceMapper.toEntity(order, customerEntity, productEntities)
        val saved = orderJpaRepository.save(entity)
        return orderPersistenceMapper.toDomain(saved)
    }
}
