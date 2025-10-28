package com.vipers.ecommerce.application.usecase.customer;

import com.vipers.ecommerce.domain.exception.ResourceNotFoundException;
import com.vipers.ecommerce.domain.model.Customer;
import com.vipers.ecommerce.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for retrieving a customer by ID.
 */
@Service
@RequiredArgsConstructor
public class GetCustomerUseCase {
    
    private final CustomerRepository customerRepository;
    
    @Transactional(readOnly = true)
    public Customer execute(Integer id) {
        return customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
    }
}
