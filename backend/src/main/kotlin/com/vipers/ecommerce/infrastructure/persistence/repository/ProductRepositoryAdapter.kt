package com.vipers.ecommerce.infrastructure.persistence.repository

import com.vipers.ecommerce.domain.model.Product
import com.vipers.ecommerce.domain.repository.ProductRepository
import com.vipers.ecommerce.infrastructure.persistence.mapper.ProductPersistenceMapper
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.ProductJpaRepository
import org.springframework.stereotype.Repository

@Repository
class ProductRepositoryAdapter(
    private val productJpaRepository: ProductJpaRepository,
    private val mapper: ProductPersistenceMapper
) : ProductRepository {
    override fun findById(id: Int): Product? =
        productJpaRepository.findById(id).orElse(null)?.let(mapper::toDomain)

    override fun findAll(): List<Product> =
        productJpaRepository.findAll().map(mapper::toDomain)

    override fun findAllByIds(ids: Collection<Int>): List<Product> =
        productJpaRepository.findAllById(ids).map(mapper::toDomain)

    override fun saveAll(products: Collection<Product>): List<Product> {
        val entities = products.map(mapper::toEntity)
        val saved = productJpaRepository.saveAll(entities)
        return saved.map(mapper::toDomain)
    }

    override fun save(product: Product): Product {
        val entity = mapper.toEntity(product)
        val saved = productJpaRepository.save(entity)
        return mapper.toDomain(saved)
    }
}
