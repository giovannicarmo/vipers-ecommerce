package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.repository.CustomerRepository
import org.springframework.stereotype.Service

@Service
class GetAllCustomersUseCase(
    private val customerRepository: CustomerRepository
) {
    operator fun invoke() = customerRepository.findAll().map(CustomerMapper::toDto)
}
