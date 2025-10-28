package com.vipers.ecommerce.infrastructure.persistence.repository;

import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for CustomerEntity.
 */
@Repository
public interface JpaCustomerRepository extends JpaRepository<CustomerEntity, Integer> {
    
    boolean existsByEmail(String email);
    
    Optional<CustomerEntity> findByEmail(String email);
    
    @Query("SELECT c FROM CustomerEntity c LEFT JOIN FETCH c.orders WHERE c.id = :id")
    Optional<CustomerEntity> findByIdWithOrders(@Param("id") Integer id);
}
