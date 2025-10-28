package com.vipers.ecommerce.infrastructure.persistence.mapper;

import com.vipers.ecommerce.domain.model.Customer;
import com.vipers.ecommerce.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Mapper between Customer domain model and CustomerEntity.
 */
@Component
public class CustomerMapper {
    
    public Customer toDomain(CustomerEntity entity) {
        if (entity == null) {
            return null;
        }
        
        // Map without orders to avoid circular dependencies
        return new Customer(
            entity.getId(),
            entity.getName(),
            entity.getEmail(),
            List.of()
        );
    }
    
    public CustomerEntity toEntity(Customer domain) {
        if (domain == null) {
            return null;
        }
        
        var entity = new CustomerEntity();
        entity.setId(domain.getId());
        entity.setName(domain.getName());
        entity.setEmail(domain.getEmail());
        return entity;
    }
}
