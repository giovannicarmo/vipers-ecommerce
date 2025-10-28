package com.vipers.ecommerce.infrastructure.persistence.adapter;

import com.vipers.ecommerce.domain.model.Product;
import com.vipers.ecommerce.domain.repository.ProductRepository;
import com.vipers.ecommerce.infrastructure.persistence.mapper.ProductMapper;
import com.vipers.ecommerce.infrastructure.persistence.repository.JpaProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adapter implementing ProductRepository using JPA.
 */
@Component
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepository {
    
    private final JpaProductRepository jpaRepository;
    private final ProductMapper mapper;
    
    @Override
    public Product save(Product product) {
        var entity = mapper.toEntity(product);
        var saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
    
    @Override
    public Optional<Product> findById(Integer id) {
        return jpaRepository.findById(id)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Product> findByTitle(String title) {
        return jpaRepository.findByTitle(title)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Product> findAll() {
        return jpaRepository.findAll().stream()
            .map(mapper::toDomain)
            .toList();
    }
}
