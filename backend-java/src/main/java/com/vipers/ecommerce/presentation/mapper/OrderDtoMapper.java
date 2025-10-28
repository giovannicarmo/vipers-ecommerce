package com.vipers.ecommerce.presentation.mapper;

import com.vipers.ecommerce.application.dto.OrderDto;
import com.vipers.ecommerce.application.dto.OrderProductDto;
import com.vipers.ecommerce.application.dto.ProductDto;
import com.vipers.ecommerce.domain.model.Order;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Mapper between Order domain model and OrderDto.
 */
@Component
public class OrderDtoMapper {
    
    public OrderDto toDto(Order domain) {
        if (domain == null) {
            return null;
        }
        
        var orderProducts = domain.getOrderProducts().stream()
            .map(op -> new OrderProductDto(
                domain.getId(),
                new ProductDto(
                    op.product().id(),
                    op.product().title(),
                    op.product().price(),
                    op.product().description()
                ),
                op.quantity()
            ))
            .toList();
        
        return new OrderDto(
            domain.getId(),
            domain.getCustomerId(),
            domain.getCreatedAt(),
            orderProducts,
            domain.getTotalAmount()
        );
    }
}
