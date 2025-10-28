package com.vipers.ecommerce.application.usecase.customer;

import com.vipers.ecommerce.domain.exception.BusinessException;
import com.vipers.ecommerce.domain.model.Customer;
import com.vipers.ecommerce.domain.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Use case for customer login or registration.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class LoginOrRegisterCustomerUseCase {
    
    private final CustomerRepository customerRepository;
    
    @Transactional
    public Customer execute(String name, String email) {
        log.info("Attempting to login or register user with email: {}", email);
        
        var existingCustomer = customerRepository.findByEmail(email);
        
        if (existingCustomer.isPresent()) {
            var customer = existingCustomer.get();
            if (!customer.getName().equals(name)) {
                throw new BusinessException("User name is incorrect.");
            }
            log.info("User {} successfully logged in", email);
            return customer;
        } else {
            log.info("User not found. Attempting to register.");
            var newCustomer = Customer.createNew(name, email);
            var saved = customerRepository.save(newCustomer);
            log.info("User {} successfully registered", email);
            return saved;
        }
    }
}
