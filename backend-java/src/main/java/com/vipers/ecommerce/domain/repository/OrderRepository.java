package com.vipers.ecommerce.domain.repository;

import com.vipers.ecommerce.domain.model.Order;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Order domain model (port).
 * Defines persistence operations without implementation details.
 */
public interface OrderRepository {
    
    Order save(Order order);
    
    Optional<Order> findById(Integer id);
    
    List<Order> findByCustomerId(Integer customerId);
}
