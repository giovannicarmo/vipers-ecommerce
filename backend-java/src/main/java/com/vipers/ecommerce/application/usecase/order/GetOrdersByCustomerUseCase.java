package com.vipers.ecommerce.application.usecase.order;

import com.vipers.ecommerce.domain.model.Order;
import com.vipers.ecommerce.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Use case for retrieving orders by customer ID.
 */
@Service
@RequiredArgsConstructor
public class GetOrdersByCustomerUseCase {
    
    private final OrderRepository orderRepository;
    
    @Transactional(readOnly = true)
    public List<Order> execute(Integer customerId) {
        return orderRepository.findByCustomerId(customerId);
    }
}
