package com.vipers.ecommerce.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.application.usecase.customer.GetAllCustomersUseCase
import com.vipers.ecommerce.application.usecase.customer.GetCustomerByIdUseCase
import com.vipers.ecommerce.application.usecase.customer.LoginOrRegisterCustomerUseCase
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.mock.mockito.MockBean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.mockito.BDDMockito.given

@WebMvcTest(controllers = [CustomerController::class])
class CustomerControllerTest @Autowired constructor(
    private val mockMvc: MockMvc,
    private val objectMapper: ObjectMapper
) {

    @MockBean
    private lateinit var loginOrRegisterCustomerUseCase: LoginOrRegisterCustomerUseCase

    @MockBean
    private lateinit var getCustomerByIdUseCase: GetCustomerByIdUseCase

    @MockBean
    private lateinit var getAllCustomersUseCase: GetAllCustomersUseCase

    @Test
    fun `should login customer`() {
        val request = CustomerDto(name = "Alice", email = "alice@example.com")
        val response = request.copy(id = 1)

        given(loginOrRegisterCustomerUseCase.invoke(request)).willReturn(response)

        mockMvc.perform(
            post("/api/customer/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request))
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.email").value("alice@example.com"))
    }

    @Test
    fun `should get customer by id`() {
        given(getCustomerByIdUseCase.invoke(5)).willReturn(CustomerDto(id = 5, name = "Bob", email = "bob@example.com"))

        mockMvc.perform(get("/api/customer/5"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.name").value("Bob"))
    }

    @Test
    fun `should return not found when customer missing`() {
        given(getCustomerByIdUseCase.invoke(99)).willReturn(null)

        mockMvc.perform(get("/api/customer/99"))
            .andExpect(status().isNotFound)
    }

    @Test
    fun `should list customers`() {
        val customers = listOf(
            CustomerDto(id = 1, name = "Alice", email = "alice@example.com"),
            CustomerDto(id = 2, name = "Bob", email = "bob@example.com")
        )
        given(getAllCustomersUseCase.invoke()).willReturn(customers)

        mockMvc.perform(get("/api/customer"))
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[1].email").value("bob@example.com"))
    }
}
