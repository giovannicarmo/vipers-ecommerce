package com.vipers.ecommerce.application.usecase.product

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.application.mapper.ProductMapper
import com.vipers.ecommerce.domain.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CreateProductUseCase(
    private val productRepository: ProductRepository
) {
    @Transactional
    operator fun invoke(dto: ProductDto): ProductDto {
        val product = ProductMapper.toDomain(dto)
        val saved = productRepository.save(product)
        return ProductMapper.toDto(saved)
    }
}
