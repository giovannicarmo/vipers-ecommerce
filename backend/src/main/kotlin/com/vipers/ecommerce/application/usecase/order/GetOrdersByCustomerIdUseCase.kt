package com.vipers.ecommerce.application.usecase.order

import com.vipers.ecommerce.application.mapper.OrderMapper
import com.vipers.ecommerce.domain.repository.OrderRepository
import org.springframework.stereotype.Service

@Service
class GetOrdersByCustomerIdUseCase(
    private val orderRepository: OrderRepository
) {
    operator fun invoke(customerId: Int) =
        orderRepository.findAllByCustomerId(customerId).map(OrderMapper::toDto)
}
