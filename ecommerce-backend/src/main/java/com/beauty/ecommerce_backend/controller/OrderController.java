package com.beauty.ecommerce_backend.controller;

import com.beauty.ecommerce_backend.dto.OrderResponse;
import com.beauty.ecommerce_backend.dto.OrderSummaryResponse;
import com.beauty.ecommerce_backend.model.User;
import com.beauty.ecommerce_backend.service.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OrderController {

    private final CheckoutService checkoutService;

    @GetMapping
    public ResponseEntity<List<OrderSummaryResponse>> getOrders(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(checkoutService.getOrderSummariesForUser(user));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponse> getOrderById(
            @AuthenticationPrincipal User user,
            @PathVariable String orderId) {
        return ResponseEntity.ok(checkoutService.getOrderByOrderId(user, orderId));
    }
}
