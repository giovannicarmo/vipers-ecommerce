package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.repository.CustomerRepository
import org.springframework.stereotype.Service

@Service
class GetCustomerByIdUseCase(
    private val customerRepository: CustomerRepository
) {
    suspend operator fun invoke(id: Int): CustomerDto? {
        return customerRepository.findById(id)?.let(CustomerMapper::toDto)
    }
}
