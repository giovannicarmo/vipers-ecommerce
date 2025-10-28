package com.vipers.ecommerce.domain.repository;

import com.vipers.ecommerce.domain.model.Product;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Product domain model (port).
 * Defines persistence operations without implementation details.
 */
public interface ProductRepository {
    
    Product save(Product product);
    
    Optional<Product> findById(Integer id);
    
    Optional<Product> findByTitle(String title);
    
    List<Product> findAll();
}
