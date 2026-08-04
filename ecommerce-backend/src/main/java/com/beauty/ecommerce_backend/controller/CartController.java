package com.beauty.ecommerce_backend.controller;

import com.beauty.ecommerce_backend.dto.CartDto;
import com.beauty.ecommerce_backend.model.Cart;
import com.beauty.ecommerce_backend.model.User;
import com.beauty.ecommerce_backend.service.CartService;
import com.beauty.ecommerce_backend.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping
    public ResponseEntity<Cart> getCart(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(cartService.getCartForUser(user));
    }

    @PutMapping
    public ResponseEntity<Cart> updateCart(
            @AuthenticationPrincipal User user,
            @RequestBody CartDto cartDto) {
        return ResponseEntity.ok(cartService.updateCartForUser(user, cartDto));
    }
}
