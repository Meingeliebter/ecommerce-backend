package com.beauty.ecommerce_backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CartDto {

    @NotNull
    @Valid
    private List<CartItemDto> items;
}
