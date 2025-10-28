package com.vipers.ecommerce.presentation.controller;

import com.vipers.ecommerce.application.dto.OrderDto;
import com.vipers.ecommerce.application.usecase.order.ConcludeOrderUseCase;
import com.vipers.ecommerce.application.usecase.order.GetOrdersByCustomerUseCase;
import com.vipers.ecommerce.domain.model.Product;
import com.vipers.ecommerce.presentation.mapper.OrderDtoMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST controller for Order operations.
 */
@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
@Tag(name = "Order", description = "Order management endpoints")
public class OrderController {
    
    private final ConcludeOrderUseCase concludeOrderUseCase;
    private final GetOrdersByCustomerUseCase getOrdersByCustomerUseCase;
    private final OrderDtoMapper mapper;
    
    @PostMapping
    @Operation(summary = "Create a new order")
    public ResponseEntity<OrderDto> conclude(@RequestBody @Valid OrderDto dto) {
        // Convert OrderProductDto to OrderProductRequest
        var orderProductRequests = dto.orderProducts().stream()
            .map(op -> new ConcludeOrderUseCase.OrderProductRequest(
                op.product().title(),
                op.product().price(),
                op.quantity()
            ))
            .toList();
        
        var order = concludeOrderUseCase.execute(dto.customerId(), orderProductRequests);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toDto(order));
    }
    
    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get orders by customer ID")
    public ResponseEntity<List<OrderDto>> getByCustomerId(@PathVariable Integer customerId) {
        var orders = getOrdersByCustomerUseCase.execute(customerId);
        var dtos = orders.stream().map(mapper::toDto).toList();
        return ResponseEntity.ok(dtos);
    }
}
