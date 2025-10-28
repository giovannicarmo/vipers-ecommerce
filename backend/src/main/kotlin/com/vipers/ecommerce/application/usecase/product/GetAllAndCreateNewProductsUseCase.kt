package com.vipers.ecommerce.application.usecase.product

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.application.mapper.ProductMapper
import com.vipers.ecommerce.domain.repository.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class GetAllAndCreateNewProductsUseCase(
    private val productRepository: ProductRepository
) {
    @Transactional
    operator fun invoke(products: List<ProductDto>): List<ProductDto> {
        val productsById = products.filter { it.id != null }
        val existingProducts = if (productsById.isNotEmpty()) {
            productRepository.findAllByIds(productsById.mapNotNull { it.id }).associateBy { it.id }
        } else emptyMap()

        val newProducts = products
            .filter { it.id == null || !existingProducts.containsKey(it.id) }
            .map(ProductMapper::toDomain)

        val savedNewProducts = if (newProducts.isNotEmpty()) {
            productRepository.saveAll(newProducts)
        } else emptyList()

        val allProducts = existingProducts.values + savedNewProducts
        return allProducts.map(ProductMapper::toDto)
    }
}
