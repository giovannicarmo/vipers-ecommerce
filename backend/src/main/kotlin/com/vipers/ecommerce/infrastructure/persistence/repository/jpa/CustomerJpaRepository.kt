package com.vipers.ecommerce.infrastructure.persistence.repository.jpa

import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CustomerJpaRepository : JpaRepository<CustomerEntity, Int> {
    fun findByEmail(email: String): CustomerEntity?
}
