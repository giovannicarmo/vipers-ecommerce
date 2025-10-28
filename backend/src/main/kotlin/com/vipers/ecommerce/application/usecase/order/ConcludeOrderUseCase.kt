package com.vipers.ecommerce.application.usecase.order

import com.vipers.ecommerce.application.dto.ConcludeOrderRequest
import com.vipers.ecommerce.application.dto.OrderDto
import com.vipers.ecommerce.application.dto.OrderProductDto
import com.vipers.ecommerce.application.mapper.OrderMapper
import com.vipers.ecommerce.application.mapper.ProductMapper
import com.vipers.ecommerce.domain.exception.BusinessException
import com.vipers.ecommerce.domain.model.Order
import com.vipers.ecommerce.domain.model.Product
import com.vipers.ecommerce.domain.repository.CustomerRepository
import com.vipers.ecommerce.domain.repository.OrderRepository
import com.vipers.ecommerce.domain.repository.ProductRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ConcludeOrderUseCase(
    private val customerRepository: CustomerRepository,
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository
) {
    private val logger = LoggerFactory.getLogger(ConcludeOrderUseCase::class.java)

    @Transactional
    operator fun invoke(request: ConcludeOrderRequest): OrderDto {
        logger.info("Concluding order for customer ID {}", request.customerId)

        val customer = customerRepository.findById(request.customerId)
            ?: throw BusinessException("Customer with ID ${request.customerId} not found.")

        val productDtos = request.orderProducts.map { it.product }
        val existingProducts = productRepository.findAllByIds(
            productDtos.mapNotNull { it.id }
        ).associateBy { it.id!! }

        val newProductDtos = productDtos.filter { it.id == null || !existingProducts.containsKey(it.id) }
        val newProducts = newProductDtos.map(ProductMapper::toDomain)

        val savedNewProducts = if (newProducts.isNotEmpty()) {
            productRepository.saveAll(newProducts)
        } else emptyList()

        val productsById = (existingProducts + savedNewProducts.associateBy { it.id!! })
        val productsBySignature = (existingProducts.values + savedNewProducts)
            .associateBy { productSignature(it) }

        val order = Order.create(
            customerId = customer.id ?: throw BusinessException("Customer ID is required."),
            orderItems = buildOrderItems(
                orderProducts = request.orderProducts,
                productsById = productsById,
                productsBySignature = productsBySignature
            )
        )

        val savedOrder = orderRepository.save(order)
        logger.info("Order created successfully: {}", savedOrder.id)
        return OrderMapper.toDto(savedOrder)
    }

    private fun buildOrderItems(
        orderProducts: List<OrderProductDto>,
        productsById: Map<Int, Product>,
        productsBySignature: Map<ProductSignature, Product>
    ): List<Order.OrderItem> = orderProducts.map { orderProductDto ->
        val resolvedProduct = resolveProduct(orderProductDto, productsById, productsBySignature)

        Order.OrderItem(
            product = resolvedProduct,
            quantity = orderProductDto.quantity
        )
    }

    private fun resolveProduct(
        orderProductDto: OrderProductDto,
        productsById: Map<Int, Product>,
        productsBySignature: Map<ProductSignature, Product>
    ): Product {
        val dto = orderProductDto.product
        dto.id?.let { productsById[it] }?.let { return it }

        val signature = ProductSignature(dto.title, dto.price, dto.description)
        return productsBySignature[signature]
            ?: throw BusinessException("Product ${dto.title} could not be resolved for the order.")
    }

    private fun productSignature(product: Product) = ProductSignature(
        title = product.title,
        price = product.price,
        description = product.description
    )

    private data class ProductSignature(
        val title: String,
        val price: java.math.BigDecimal,
        val description: String
    )
}
