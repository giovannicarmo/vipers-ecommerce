package com.vipers.ecommerce.application.usecase.product

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.application.mapper.ProductMapper
import com.vipers.ecommerce.domain.repository.ProductRepository
import org.springframework.stereotype.Service

@Service
class GetProductUseCase(
    private val productRepository: ProductRepository
) {
    operator fun invoke(id: Int): ProductDto? =
        productRepository.findById(id)?.let(ProductMapper::toDto)
}
