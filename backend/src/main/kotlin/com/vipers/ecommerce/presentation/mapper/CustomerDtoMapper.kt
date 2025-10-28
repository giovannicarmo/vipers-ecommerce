package com.vipers.ecommerce.presentation.mapper

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.domain.model.Customer
import org.springframework.stereotype.Component

@Component
class CustomerDtoMapper {
    fun toDto(customer: Customer): CustomerDto = CustomerDto(
        id = customer.id,
        name = customer.name,
        email = customer.email
    )
}
