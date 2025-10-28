package com.vipers.ecommerce.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.vipers.ecommerce.application.dto.ConcludeOrderRequest
import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.dto.OrderProductDto
import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.application.usecase.order.ConcludeOrderUseCase
import com.vipers.ecommerce.application.usecase.order.GetOrdersByCustomerIdUseCase
import org.junit.jupiter.api.Test
import org.mockito.BDDMockito.given
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.math.BigDecimal
import java.time.Instant

@WebMvcTest(controllers = [OrderController::class])
class OrderControllerTest @Autowired constructor(
    private val mockMvc: MockMvc,
    private val objectMapper: ObjectMapper
) {

    @MockBean
    private lateinit var concludeOrderUseCase: ConcludeOrderUseCase

    @MockBean
    private lateinit var getOrdersByCustomerIdUseCase: GetOrdersByCustomerIdUseCase

    @Test
    fun `should conclude order`() {
        val request = ConcludeOrderRequest(
            customerId = 1,
            orderProducts = listOf(
                OrderProductDto(product = ProductDto(id = 1, title = "Keyboard", price = BigDecimal("99.90"), description = ""), quantity = 1)
            )
        )

        val response = OrderDto(
            id = 100,
            customerId = 1,
            createdAt = Instant.now(),
            orderProducts = request.orderProducts
        )

        given(concludeOrderUseCase.invoke(request)).willReturn(response)

        mockMvc.perform(
            post("/api/order/conclude")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isCreated)
            .andExpect(jsonPath("$.id").value(100))
            .andExpect(jsonPath("$.orderProducts[0].quantity").value(1))
    }

    @Test
    fun `should list orders by customer`() {
        val orders = listOf(
            OrderDto(
                id = 1,
                customerId = 5,
                createdAt = Instant.now(),
                orderProducts = listOf(OrderProductDto(product = ProductDto(id = 2, title = "Mouse", price = BigDecimal("49.90"), description = ""), quantity = 2))
            )
        )

        given(getOrdersByCustomerIdUseCase.invoke(5)).willReturn(orders)

        mockMvc.perform(get("/api/order/customer/5"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].orderProducts[0].quantity").value(2))
    }
}
