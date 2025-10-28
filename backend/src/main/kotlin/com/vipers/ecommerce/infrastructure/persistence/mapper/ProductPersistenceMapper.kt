package com.vipers.ecommerce.infrastructure.persistence.mapper

import com.vipers.ecommerce.domain.model.Product
import com.vipers.ecommerce.infrastructure.persistence.entity.ProductEntity
import org.springframework.stereotype.Component

@Component
class ProductPersistenceMapper {
    fun toEntity(product: Product): ProductEntity = ProductEntity(
        id = product.id ?: 0,
        title = product.title,
        price = product.price,
        description = product.description
    )

    fun toDomain(entity: ProductEntity): Product = Product(
        id = entity.id,
        title = entity.title,
        price = entity.price,
        description = entity.description
    )
}
