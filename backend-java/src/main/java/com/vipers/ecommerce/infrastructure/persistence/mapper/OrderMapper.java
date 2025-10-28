package com.vipers.ecommerce.infrastructure.persistence.mapper;

import com.vipers.ecommerce.domain.model.Order;
import com.vipers.ecommerce.domain.model.OrderProduct;
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderEntity;
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderProductEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper between Order domain model and OrderEntity.
 */
@Component
@RequiredArgsConstructor
public class OrderMapper {
    
    private final ProductMapper productMapper;
    
    public Order toDomain(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        
        var orderProducts = entity.getOrderProducts().stream()
            .map(op -> new OrderProduct(
                productMapper.toDomain(op.getProduct()),
                op.getQuantity()
            ))
            .toList();
        
        return new Order(
            entity.getId(),
            entity.getCustomer().getId(),
            entity.getCreatedAt(),
            orderProducts
        );
    }
    
    public OrderEntity toEntity(Order domain, OrderEntity existingEntity) {
        if (domain == null) {
            return null;
        }
        
        var entity = existingEntity != null ? existingEntity : new OrderEntity();
        entity.setId(domain.getId());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setTotalAmount(domain.getTotalAmount());
        
        return entity;
    }
}
