package com.vipers.ecommerce.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * JPA Entity for OrderProduct join table.
 */
@Entity
@Table(name = "order_products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderProductEntity {
    
    @EmbeddedId
    private OrderProductId id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("orderId")
    @JoinColumn(name = "order_id")
    private OrderEntity order;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("productId")
    @JoinColumn(name = "product_id")
    private ProductEntity product;
    
    @Column(nullable = false)
    private Integer quantity;
    
    /**
     * Composite key for OrderProduct.
     */
    @Embeddable
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderProductId implements Serializable {
        
        @Column(name = "order_id")
        private Integer orderId;
        
        @Column(name = "product_id")
        private Integer productId;
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof OrderProductId that)) return false;
            return orderId.equals(that.orderId) && productId.equals(that.productId);
        }
        
        @Override
        public int hashCode() {
            return 31 * orderId.hashCode() + productId.hashCode();
        }
    }
}
