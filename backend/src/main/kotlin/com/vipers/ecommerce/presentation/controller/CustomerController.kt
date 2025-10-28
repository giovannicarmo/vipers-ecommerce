package com.vipers.ecommerce.presentation.controller

import com.vipers.ecommerce.application.dto.CustomerDto
import com.vipers.ecommerce.application.usecase.customer.GetAllCustomersUseCase
import com.vipers.ecommerce.application.usecase.customer.GetCustomerByIdUseCase
import com.vipers.ecommerce.application.usecase.customer.LoginOrRegisterCustomerUseCase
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
@RequestMapping("/api/customer")
@Tag(name = "Customer", description = "Customer management endpoints")
class CustomerController(
    private val loginOrRegisterCustomerUseCase: LoginOrRegisterCustomerUseCase,
    private val getCustomerByIdUseCase: GetCustomerByIdUseCase,
    private val getAllCustomersUseCase: GetAllCustomersUseCase
) {
    @PostMapping("/login")
    @Operation(summary = "Login or register a customer")
    fun loginOrRegister(@Valid @RequestBody dto: CustomerDto): ResponseEntity<CustomerDto> {
        val result = loginOrRegisterCustomerUseCase(dto)
        return ResponseEntity.status(HttpStatus.OK).body(result)
    }

    @GetMapping("/{customerId}")
    @Operation(summary = "Get customer by ID")
    fun getById(@PathVariable customerId: Int): ResponseEntity<CustomerDto> {
        val customer = getCustomerByIdUseCase(customerId)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(customer)
    }

    @GetMapping
    @Operation(summary = "Get all customers")
    fun getAll(): ResponseEntity<List<CustomerDto>> =
        ResponseEntity.ok(getAllCustomersUseCase())
}
