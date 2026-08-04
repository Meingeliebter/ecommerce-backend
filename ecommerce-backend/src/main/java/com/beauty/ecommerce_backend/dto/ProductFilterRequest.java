package com.beauty.ecommerce_backend.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductFilterRequest {
    private String category;
    private List<String> brand;
    private List<String> skinType;
    private List<String> skinTone;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private String q;
}
