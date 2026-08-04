package com.beauty.ecommerce_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
@NoArgsConstructor
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private String variantId;
    private String productName;
    private String imageUrl;

    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalPrice;
}
