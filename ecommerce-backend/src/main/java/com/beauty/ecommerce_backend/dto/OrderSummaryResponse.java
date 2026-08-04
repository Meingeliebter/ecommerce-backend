package com.beauty.ecommerce_backend.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class OrderSummaryResponse {
    private Long id;
    private String orderId;
    private String status;
    private BigDecimal total;
    private Instant createdAt;
    private int itemCount;
}
