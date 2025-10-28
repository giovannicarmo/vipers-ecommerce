package com.vipers.ecommerce.application.usecase.product;

import com.vipers.ecommerce.domain.model.Product;
import com.vipers.ecommerce.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Use case for getting existing products or creating new ones.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class GetOrCreateProductsUseCase {
    
    private final ProductRepository productRepository;
    
    @Transactional
    public List<Product> execute(List<Product> products) {
        log.info("Getting or creating {} products", products.size());
        
        var result = new ArrayList<Product>();
        
        for (Product product : products) {
            var existing = productRepository.findByTitle(product.title());
            if (existing.isPresent()) {
                log.debug("Product already exists: {}", product.title());
                result.add(existing.get());
            } else {
                log.info("Creating new product: {}", product.title());
                var saved = productRepository.save(product);
                result.add(saved);
            }
        }
        
        return result;
    }
}
