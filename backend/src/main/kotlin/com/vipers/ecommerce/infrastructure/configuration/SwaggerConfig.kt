package com.vipers.ecommerce.infrastructure.configuration

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Contact
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfig {
    @Bean
    fun customOpenAPI(): OpenAPI = OpenAPI()
        .components(Components())
        .info(
            Info()
                .title("Vipers E-Commerce API")
                .description("API documentation for the Vipers E-Commerce Kotlin backend")
                .version("1.0.0")
                .contact(
                    Contact()
                        .name("Vipers Team")
                        .email("support@vipers.com")
                )
        )
}
