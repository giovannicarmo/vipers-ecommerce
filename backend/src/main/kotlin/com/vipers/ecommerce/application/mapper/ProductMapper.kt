package com.vipers.ecommerce.application.mapper

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.domain.model.Product

object ProductMapper {
    fun toDto(product: Product): ProductDto = ProductDto(
        id = product.id,
        title = product.title,
        price = product.price,
        description = product.description
    )

    fun toDomain(dto: ProductDto): Product = Product(
        id = dto.id,
        title = dto.title,
        price = dto.price,
        description = dto.description
    )
}
