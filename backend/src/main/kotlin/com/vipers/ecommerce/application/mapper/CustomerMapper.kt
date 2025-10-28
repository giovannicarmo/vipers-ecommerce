package com.vipers.ecommerce.application.mapper

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.domain.model.Customer

object CustomerMapper {
    fun toDto(customer: Customer): CustomerDto = CustomerDto(
        id = customer.id,
        name = customer.name,
        email = customer.email
    )

    fun toDomain(dto: CustomerDto): Customer = Customer(
        id = dto.id,
        name = dto.name,
        email = dto.email
    )
}
