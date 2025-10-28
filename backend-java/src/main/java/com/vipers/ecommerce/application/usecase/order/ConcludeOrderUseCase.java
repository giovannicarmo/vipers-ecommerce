package com.vipers.ecommerce.application.usecase.order;

import com.vipers.ecommerce.application.usecase.product.GetOrCreateProductsUseCase;
import com.vipers.ecommerce.domain.exception.BusinessException;
import com.vipers.ecommerce.domain.exception.ResourceNotFoundException;
import com.vipers.ecommerce.domain.model.Order;
import com.vipers.ecommerce.domain.model.OrderProduct;
import com.vipers.ecommerce.domain.model.Product;
import com.vipers.ecommerce.domain.repository.CustomerRepository;
import com.vipers.ecommerce.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Use case for concluding an order.
 * Implements the business logic from C# OrderService.ConcludeAsync.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ConcludeOrderUseCase {
    
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final GetOrCreateProductsUseCase getOrCreateProductsUseCase;
    
    @Transactional
    public Order execute(Integer customerId, List<OrderProductRequest> orderProducts) {
        log.info("Concluding order for customer ID {}", customerId);
        
        try {
            // 1. Validate customer exists
            var customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new BusinessException("Customer with ID " + customerId + " not found."));
            
            // 2. Extract unique products and get or create them
            var productsToCreate = orderProducts.stream()
                .map(op -> Product.createNew(
                    op.productTitle(),
                    op.productPrice() != null ? op.productPrice() : BigDecimal.valueOf(10.00),
                    ""
                ))
                .distinct()
                .toList();
            
            var products = getOrCreateProductsUseCase.execute(productsToCreate);
            
            // 3. Build order products with quantities
            var productMap = products.stream()
                .collect(Collectors.toMap(Product::title, p -> p));
            
            var orderProductsList = orderProducts.stream()
                .map(opReq -> {
                    var product = productMap.get(opReq.productTitle());
                    if (product == null) {
                        throw new BusinessException("Product with title " + opReq.productTitle() + " not found.");
                    }
                    return new OrderProduct(product, opReq.quantity());
                })
                .toList();
            
            // 4. Create and save order
            var newOrder = Order.createNew(customerId, orderProductsList);
            var savedOrder = orderRepository.save(newOrder);
            
            log.info("Order created successfully: {}", savedOrder.getId());
            return savedOrder;
            
        } catch (Exception e) {
            log.error("Error creating order for customer ID {}", customerId, e);
            throw e;
        }
    }
    
    /**
     * Request record for order product information.
     */
    public record OrderProductRequest(
        String productTitle,
        BigDecimal productPrice,
        int quantity
    ) {}
}
