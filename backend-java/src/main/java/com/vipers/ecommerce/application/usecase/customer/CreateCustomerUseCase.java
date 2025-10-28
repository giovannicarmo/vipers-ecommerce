package com.vipers.ecommerce.application.usecase.customer;

import com.vipers.ecommerce.domain.exception.BusinessException;
import com.vipers.ecommerce.domain.model.Customer;
import com.vipers.ecommerce.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for creating a new customer.
 */
@Service
@RequiredArgsConstructor
public class CreateCustomerUseCase {
    
    private final CustomerRepository customerRepository;
    
    @Transactional
    public Customer execute(String name, String email) {
        if (customerRepository.existsByEmail(email)) {
            throw new BusinessException("Email already exists");
        }
        
        var customer = Customer.createNew(name, email);
        return customerRepository.save(customer);
    }
}
