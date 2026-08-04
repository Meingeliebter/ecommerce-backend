package com.beauty.ecommerce_backend.controller;

import com.beauty.ecommerce_backend.dto.CheckoutRequest;
import com.beauty.ecommerce_backend.dto.CheckoutResponse;
import com.beauty.ecommerce_backend.model.User;
import com.beauty.ecommerce_backend.service.CheckoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkouts")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CheckoutController {

    private final CheckoutService checkoutService;

    @PostMapping
    public ResponseEntity<CheckoutResponse> createCheckout(
            @AuthenticationPrincipal User user,
            @Valid @RequestBody CheckoutRequest request) {
        return ResponseEntity.ok(checkoutService.createOrder(user, request));
    }
}
