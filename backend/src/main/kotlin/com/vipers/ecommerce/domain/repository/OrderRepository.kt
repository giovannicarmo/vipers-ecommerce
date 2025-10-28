package com.vipers.ecommerce.domain.repository

import com.vipers.ecommerce.domain.model.Order

interface OrderRepository {
    fun findAllByCustomerId(customerId: Int): List<Order>
    fun save(order: Order): Order
}
