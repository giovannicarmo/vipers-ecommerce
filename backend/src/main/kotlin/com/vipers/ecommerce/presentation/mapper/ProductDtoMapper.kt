package com.vipers.ecommerce.presentation.mapper

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.domain.model.Product
import org.springframework.stereotype.Component

@Component
class ProductDtoMapper {
    fun toDto(product: Product): ProductDto = ProductDto(
        id = product.id,
        title = product.title,
        price = product.price,
        description = product.description
    )
}
