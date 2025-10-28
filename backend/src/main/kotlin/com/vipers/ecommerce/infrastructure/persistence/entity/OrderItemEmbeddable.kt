package com.vipers.ecommerce.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne

@Embeddable
class OrderItemEmbeddable(
    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    val product: ProductEntity,

    @Column(nullable = false)
    val quantity: Int
)
