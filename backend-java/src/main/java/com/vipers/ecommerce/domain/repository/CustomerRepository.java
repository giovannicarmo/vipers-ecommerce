package com.vipers.ecommerce.domain.repository;

import com.vipers.ecommerce.domain.model.Customer;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Customer domain model (port).
 * Defines persistence operations without implementation details.
 */
public interface CustomerRepository {
    
    Customer save(Customer customer);
    
    Optional<Customer> findById(Integer id);
    
    Optional<Customer> findByEmail(String email);
    
    List<Customer> findAll();
    
    boolean existsByEmail(String email);
}
