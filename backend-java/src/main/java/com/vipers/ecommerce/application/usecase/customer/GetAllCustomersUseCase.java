package com.vipers.ecommerce.application.usecase.customer;

import com.vipers.ecommerce.domain.model.Customer;
import com.vipers.ecommerce.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Use case for retrieving all customers.
 */
@Service
@RequiredArgsConstructor
public class GetAllCustomersUseCase {
    
    private final CustomerRepository customerRepository;
    
    @Transactional(readOnly = true)
    public List<Customer> execute() {
        return customerRepository.findAll();
    }
}
