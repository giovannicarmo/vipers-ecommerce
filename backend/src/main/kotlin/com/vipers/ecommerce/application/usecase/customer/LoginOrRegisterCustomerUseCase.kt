package com.vipers.ecommerce.application.usecase.customer

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.application.mapper.CustomerMapper
import com.vipers.ecommerce.domain.exception.BusinessException
import com.vipers.ecommerce.domain.repository.CustomerRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class LoginOrRegisterCustomerUseCase(
    private val customerRepository: CustomerRepository
) {
    private val logger = LoggerFactory.getLogger(LoginOrRegisterCustomerUseCase::class.java)

    @Transactional
    operator fun invoke(request: CustomerDto): CustomerDto {
        logger.info("Attempting to login or register user with email: {}", request.email)

        val existingCustomer = customerRepository.findByEmail(request.email)
        return if (existingCustomer != null) {
            if (!existingCustomer.name.equals(request.name, ignoreCase = false)) {
                throw BusinessException("User name is incorrect.")
            }
            CustomerMapper.toDto(existingCustomer)
        } else {
            logger.info("User not found. Attempting to register new user with email: {}", request.email)
            val newCustomer = customerRepository.save(CustomerMapper.toDomain(request))
            CustomerMapper.toDto(newCustomer)
        }
    }
}
