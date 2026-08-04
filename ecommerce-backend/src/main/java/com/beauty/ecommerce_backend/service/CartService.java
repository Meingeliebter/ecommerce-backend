package com.beauty.ecommerce_backend.service;

import com.beauty.ecommerce_backend.dto.CartDto;
import com.beauty.ecommerce_backend.model.Cart;
import com.beauty.ecommerce_backend.model.CartItem;
import com.beauty.ecommerce_backend.model.User;
import com.beauty.ecommerce_backend.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    public Cart getCartForUser(User user) {
        return cartRepository.findByUser(user).orElseGet(() -> {
            Cart cart = new Cart();
            cart.setUser(user);
            return cartRepository.save(cart);
        });
    }

    @Transactional
    public Cart updateCartForUser(User user, CartDto cartDto) {
        Cart cart = getCartForUser(user);
        cart.getItems().clear();
        List<CartItem> items = new ArrayList<>();

        for (var itemDto : cartDto.getItems()) {
            CartItem item = new CartItem();
            item.setProductId(itemDto.getProductId());
            item.setVariantId(itemDto.getVariantId());
            item.setProductName(itemDto.getProductName());
            item.setImageUrl(itemDto.getImageUrl());
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(itemDto.getUnitPrice());
            items.add(item);
        }
        cart.getItems().addAll(items);
        return cartRepository.save(cart);
    }
}
