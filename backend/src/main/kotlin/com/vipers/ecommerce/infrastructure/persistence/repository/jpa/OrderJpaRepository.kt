package com.vipers.ecommerce.infrastructure.persistence.repository.jpa

import com.vipers.ecommerce.infrastructure.persistence.entity.OrderEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface OrderJpaRepository : JpaRepository<OrderEntity, Int> {
    fun findAllByCustomer_Id(customerId: Int): List<OrderEntity>
}
