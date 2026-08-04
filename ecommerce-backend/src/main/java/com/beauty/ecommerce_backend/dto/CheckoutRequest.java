package com.beauty.ecommerce_backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CheckoutRequest {

    @NotNull
    @Valid
    private List<CartItemDto> items;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String address;

    @NotBlank
    private String city;

    @NotBlank
    private String zip;

    @NotBlank
    private String country;

    @NotBlank
    private String phone;

    @NotBlank
    private String shipping;

    @NotBlank
    private String payment;
}
