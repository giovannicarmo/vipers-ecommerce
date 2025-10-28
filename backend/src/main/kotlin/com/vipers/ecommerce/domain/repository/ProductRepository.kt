package com.vipers.ecommerce.domain.repository

import com.vipers.ecommerce.domain.model.Product

interface ProductRepository {
    fun findById(id: Int): Product?
    fun findAll(): List<Product>
    fun findAllByIds(ids: Collection<Int>): List<Product>
    fun saveAll(products: Collection<Product>): List<Product>
    fun save(product: Product): Product
}
