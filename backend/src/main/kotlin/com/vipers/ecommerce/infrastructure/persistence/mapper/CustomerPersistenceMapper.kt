package com.vipers.ecommerce.infrastructure.persistence.mapper

import com.vipers.ecommerce.domain.model.Customer
import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity
import org.springframework.stereotype.Component

@Component
class CustomerPersistenceMapper {
    fun toEntity(customer: Customer): CustomerEntity = CustomerEntity(
        id = customer.id ?: 0,
        name = customer.name,
        email = customer.email
    )

    fun toDomain(entity: CustomerEntity): Customer = Customer(
        id = entity.id,
        name = entity.name,
        email = entity.email
    )
}
