package com.vipers.ecommerce.presentation.controller

import com.vipers.ecommerce.application.dto.ConcludeOrderRequest
import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.usecase.order.ConcludeOrderUseCase
import com.vipers.ecommerce.application.usecase.order.GetOrdersByCustomerIdUseCase
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/order")
@Tag(name = "Order", description = "Order management endpoints")
class OrderController(
    private val concludeOrderUseCase: ConcludeOrderUseCase,
    private val getOrdersByCustomerIdUseCase: GetOrdersByCustomerIdUseCase
) {
    @PostMapping("/conclude")
    @Operation(summary = "Conclude an order")
    fun conclude(@Valid @RequestBody request: ConcludeOrderRequest): ResponseEntity<OrderDto> {
        val result = concludeOrderUseCase(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(result)
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get orders by customer ID")
    fun getByCustomer(@PathVariable customerId: Int): ResponseEntity<List<OrderDto>> =
        ResponseEntity.ok(getOrdersByCustomerIdUseCase(customerId))
}
