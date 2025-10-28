package com.vipers.ecommerce.domain.repository

import com.vipers.ecommerce.domain.model.Customer

interface CustomerRepository {
    fun findById(id: Int): Customer?
    fun findByEmail(email: String): Customer?
    fun save(customer: Customer): Customer
    fun findAll(): List<Customer>
}
