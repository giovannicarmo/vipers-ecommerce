package com.vipers.ecommerce.infrastructure.configuration

import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.context.annotation.Configuration
import org.springframework.data.jpa.repository.config.EnableJpaRepositories
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EnableTransactionManagement
@EntityScan("com.vipers.ecommerce.infrastructure.persistence.entity")
@EnableJpaRepositories(basePackages = [
    "com.vipers.ecommerce.infrastructure.persistence.repository.jpa"
])
class DatabaseConfig
