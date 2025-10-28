package com.vipers.ecommerce.application.mapper

import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.dto.OrderProductDto
import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.domain.model.Order
import java.time.format.DateTimeFormatter
import java.util.Locale

object OrderMapper {
    private val formatter = DateTimeFormatter.ISO_INSTANT

    fun toDto(order: Order): OrderDto = OrderDto(
        id = order.id,
        customerId = order.customerId,
        createdAt = formatter.format(order.createdAt),
        totalAmount = order.totalAmount,
        orderProducts = order.products.map { item ->
            OrderProductDto(
                product = ProductDto(
                    id = item.product.id,
                    title = item.product.title,
                    price = item.product.price,
                    description = item.product.description
                ),
                quantity = item.quantity
            )
        }
    )
}
