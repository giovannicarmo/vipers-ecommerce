package com.vipers.ecommerce.infrastructure.persistence.repository.jpa

import com.vipers.ecommerce.infrastructure.persistence.entity.ProductEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductJpaRepository : JpaRepository<ProductEntity, Int>
