package com.vipers.ecommerce.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.io.Serializable

@Embeddable
class OrderProductId(
    @Column(name = "order_id")
    var orderId: Int = 0,

    @Column(name = "product_id")
    var productId: Int = 0
) : Serializable
