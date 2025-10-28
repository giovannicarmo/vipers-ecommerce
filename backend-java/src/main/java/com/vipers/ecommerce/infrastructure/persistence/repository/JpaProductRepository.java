package com.vipers.ecommerce.infrastructure.persistence.repository;

import com.vipers.ecommerce.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for ProductEntity.
 */
@Repository
public interface JpaProductRepository extends JpaRepository<ProductEntity, Integer> {
    
    Optional<ProductEntity> findByTitle(String title);
}
