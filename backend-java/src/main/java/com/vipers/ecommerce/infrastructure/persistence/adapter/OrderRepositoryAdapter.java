package com.vipers.ecommerce.infrastructure.persistence.adapter;

import com.vipers.ecommerce.domain.model.Order;
import com.vipers.ecommerce.domain.repository.OrderRepository;
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderEntity;
import com.vipers.ecommerce.infrastructure.persistence.entity.OrderProductEntity;
import com.vipers.ecommerce.infrastructure.persistence.mapper.OrderMapper;
import com.vipers.ecommerce.infrastructure.persistence.mapper.ProductMapper;
import com.vipers.ecommerce.infrastructure.persistence.repository.JpaCustomerRepository;
import com.vipers.ecommerce.infrastructure.persistence.repository.JpaOrderRepository;
import com.vipers.ecommerce.infrastructure.persistence.repository.JpaProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter implementing OrderRepository using JPA.
 */
@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {
    
    private final JpaOrderRepository jpaOrderRepository;
    private final JpaCustomerRepository jpaCustomerRepository;
    private final JpaProductRepository jpaProductRepository;
    private final OrderMapper mapper;
    private final ProductMapper productMapper;
    
    @Override
    public Order save(Order order) {
        // Get customer entity
        var customerEntity = jpaCustomerRepository.findById(order.getCustomerId())
            .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        
        // Create order entity
        var orderEntity = new OrderEntity();
        orderEntity.setCustomer(customerEntity);
        orderEntity.setCreatedAt(order.getCreatedAt());
        orderEntity.setTotalAmount(order.getTotalAmount());
        
        // Save order first to get ID
        var savedOrder = jpaOrderRepository.save(orderEntity);
        
        // Create order products
        var orderProducts = order.getOrderProducts().stream()
            .map(op -> {
                var productEntity = jpaProductRepository.findByTitle(op.product().title())
                    .orElseGet(() -> jpaProductRepository.save(productMapper.toEntity(op.product())));
                
                var orderProductEntity = new OrderProductEntity();
                var id = new OrderProductEntity.OrderProductId(savedOrder.getId(), productEntity.getId());
                orderProductEntity.setId(id);
                orderProductEntity.setOrder(savedOrder);
                orderProductEntity.setProduct(productEntity);
                orderProductEntity.setQuantity(op.quantity());
                return orderProductEntity;
            })
            .toList();
        
        savedOrder.setOrderProducts(orderProducts);
        var finalOrder = jpaOrderRepository.save(savedOrder);
        
        return mapper.toDomain(finalOrder);
    }
    
    @Override
    public Optional<Order> findById(Integer id) {
        return jpaOrderRepository.findByIdWithProducts(id)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Order> findByCustomerId(Integer customerId) {
        return jpaOrderRepository.findByCustomerIdWithProducts(customerId).stream()
            .map(mapper::toDomain)
            .toList();
    }
}
