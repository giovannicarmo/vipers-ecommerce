package com.vipers.ecommerce.presentation.mapper

import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.mapper.OrderMapper
import com.vipers.ecommerce.domain.model.Order
import org.springframework.stereotype.Component

@Component
class OrderDtoMapper {
    fun toDto(order: Order): OrderDto = OrderMapper.toDto(order)
}
