package com.vipers.ecommerce.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "products")
class ProductEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int = 0,

    @Column(nullable = false, length = 255)
    var title: String = "",

    @Column(nullable = false, precision = 18, scale = 2)
    var price: BigDecimal = BigDecimal.ZERO,

    @Column(columnDefinition = "TEXT")
    var description: String = ""
)
