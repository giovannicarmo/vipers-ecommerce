package com.vipers.ecommerce.presentation.controller

import com.vipers.ecommerce.application.dto.ProductDto
import com.vipers.ecommerce.application.usecase.product.CreateProductUseCase
import com.vipers.ecommerce.application.usecase.product.GetAllAndCreateNewProductsUseCase
import com.vipers.ecommerce.application.usecase.product.GetAllProductsUseCase
import com.vipers.ecommerce.application.usecase.product.GetProductUseCase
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
@RequestMapping("/api/product")
@Tag(name = "Product", description = "Product management endpoints")
class ProductController(
    private val createProductUseCase: CreateProductUseCase,
    private val getProductUseCase: GetProductUseCase,
    private val getAllProductsUseCase: GetAllProductsUseCase,
    private val getAllAndCreateNewProductsUseCase: GetAllAndCreateNewProductsUseCase
) {
    @PostMapping
    @Operation(summary = "Create a new product")
    fun create(@Valid @RequestBody dto: ProductDto): ResponseEntity<ProductDto> {
        val created = createProductUseCase(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(created)
    }

    @GetMapping("/{productId}")
    @Operation(summary = "Get product by ID")
    fun getById(@PathVariable productId: Int): ResponseEntity<ProductDto> {
        val product = getProductUseCase(productId)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(product)
    }

    @GetMapping
    @Operation(summary = "Get all products")
    fun getAll(): ResponseEntity<List<ProductDto>> =
        ResponseEntity.ok(getAllProductsUseCase())

    @PostMapping("/sync")
    @Operation(summary = "Ensure all provided products exist, creating new ones as needed")
    fun getAllAndCreateNew(@Valid @RequestBody products: List<ProductDto>): ResponseEntity<List<ProductDto>> {
        val synced = getAllAndCreateNewProductsUseCase(products)
        return ResponseEntity.status(HttpStatus.CREATED).body(synced)
    }
}
