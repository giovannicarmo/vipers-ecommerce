package com.vipers.ecommerce.infrastructure.persistence.repository;

import com.vipers.ecommerce.infrastructure.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for OrderEntity.
 */
@Repository
public interface JpaOrderRepository extends JpaRepository<OrderEntity, Integer> {
    
    @Query("""
        SELECT DISTINCT o FROM OrderEntity o
        LEFT JOIN FETCH o.orderProducts op
        LEFT JOIN FETCH op.product
        WHERE o.customer.id = :customerId
        """)
    List<OrderEntity> findByCustomerIdWithProducts(@Param("customerId") Integer customerId);
    
    @Query("""
        SELECT DISTINCT o FROM OrderEntity o
        LEFT JOIN FETCH o.orderProducts op
        LEFT JOIN FETCH op.product
        WHERE o.id = :id
        """)
    Optional<OrderEntity> findByIdWithProducts(@Param("id") Integer id);
}
