package com.beauty.ecommerce_backend.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private String orderId;
    private String status;
    private String shippingMethod;
    private String paymentMethod;
    private String address;
    private String city;
    private String zip;
    private String country;
    private String phone;
    private BigDecimal subtotal;
    private BigDecimal shippingCost;
    private BigDecimal total;
    private Instant createdAt;
    private List<OrderItemResponse> items;
}
