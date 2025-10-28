package com.vipers.ecommerce.infrastructure.persistence.repository

import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.domain.repository.CustomerRepository
import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity
import com.vipers.ecommerce.infrastructure.persistence.mapper.CustomerPersistenceMapper
import com.vipers.ecommerce.infrastructure.persistence.repository.jpa.CustomerJpaRepository
import org.springframework.stereotype.Repository

@Repository
class CustomerRepositoryAdapter(
    private val jpaRepository: CustomerJpaRepository,
    private val mapper: CustomerPersistenceMapper
) : CustomerRepository {
    override fun findById(id: Int): Customer? =
        jpaRepository.findById(id).orElse(null)?.let(mapper::toDomain)

    override fun findByEmail(email: String): Customer? =
        jpaRepository.findByEmail(email)?.let(mapper::toDomain)

    override fun save(customer: Customer): Customer {
        val entity = mapper.toEntity(customer)
        val saved = jpaRepository.save(entity)
        return mapper.toDomain(saved)
    }

    override fun findAll(): List<Customer> =
        jpaRepository.findAll().map(mapper::toDomain)
}
