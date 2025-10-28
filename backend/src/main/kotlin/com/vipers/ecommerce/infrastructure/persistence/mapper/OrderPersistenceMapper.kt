package com.vipers.ecommerce.infrastructure.persistence.mapper

import com.vipers.ecommerce.domain.model.Order
import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderEntity
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderProductEntity
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderProductId
import com.vipers.ecommerce.infrastructure.persistence.entity.ProductEntity
import org.springframework.stereotype.Component

@Component
class OrderPersistenceMapper(
    private val productMapper: ProductPersistenceMapper
) {
    fun toEntity(
        order: Order,
        customer: CustomerEntity,
        productEntities: Map<Int, ProductEntity>
    ): OrderEntity {
        val orderEntity = OrderEntity(
            id = order.id ?: 0,
            createdAt = order.createdAt,
            totalAmount = order.totalAmount,
            customer = customer
        )

        val orderProducts = order.products.map { item ->
            val productId = item.product.id
                ?: throw IllegalStateException("Product must have an ID before persisting an order")
            val productEntity = productEntities[productId]
                ?: throw IllegalStateException("Product entity with ID $productId not found")

            OrderProductEntity().apply {
                this.order = orderEntity
                this.product = productEntity
                this.quantity = item.quantity
            }
        }.toMutableSet()

        orderEntity.orderProducts = orderProducts
        return orderEntity
    }

    fun toDomain(entity: OrderEntity): Order {
        val items = entity.orderProducts.map { orderProduct ->
            val productEntity = orderProduct.product
                ?: throw IllegalStateException("Order product missing product reference")
            val product = productMapper.toDomain(productEntity)
            Order.OrderItem(product = product, quantity = orderProduct.quantity)
        }

        return Order.restore(
            id = entity.id,
            customerId = entity.customer.id,
            createdAt = entity.createdAt,
            orderItems = items,
            totalAmount = entity.totalAmount
        )
    }
}
