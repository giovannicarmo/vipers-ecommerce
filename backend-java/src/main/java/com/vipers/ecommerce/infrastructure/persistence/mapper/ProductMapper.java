package com.vipers.ecommerce.infrastructure.persistence.mapper;

import com.vipers.ecommerce.domain.model.Product;
import com.vipers.ecommerce.infrastructure.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper between Product domain model and ProductEntity.
 */
@Component
public class ProductMapper {
    
    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return new Product(
            entity.getId(),
            entity.getTitle(),
            entity.getPrice(),
            entity.getDescription()
        );
    }
    
    public ProductEntity toEntity(Product domain) {
        if (domain == null) {
            return null;
        }
        
        var entity = new ProductEntity();
        entity.setId(domain.id());
        entity.setTitle(domain.title());
        entity.setPrice(domain.price());
        entity.setDescription(domain.description() != null ? domain.description() : "");
        return entity;
    }
}
