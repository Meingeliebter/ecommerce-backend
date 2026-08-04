package com.beauty.ecommerce_backend.service;

import com.beauty.ecommerce_backend.dto.CheckoutRequest;
import com.beauty.ecommerce_backend.dto.CheckoutResponse;
import com.beauty.ecommerce_backend.dto.OrderItemResponse;
import com.beauty.ecommerce_backend.dto.OrderResponse;
import com.beauty.ecommerce_backend.dto.OrderSummaryResponse;
import com.beauty.ecommerce_backend.model.Order;
import com.beauty.ecommerce_backend.model.OrderItem;
import com.beauty.ecommerce_backend.model.User;
import com.beauty.ecommerce_backend.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CheckoutService {

    private final OrderRepository orderRepository;

    @Transactional
    public CheckoutResponse createOrder(User user, CheckoutRequest request) {
        Order order = new Order();
        order.setOrderId("BTY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setUser(user);
        order.setStatus("processing");
        order.setShippingMethod(request.getShipping());
        order.setPaymentMethod(request.getPayment());
        order.setAddress(request.getAddress());
        order.setCity(request.getCity());
        order.setZip(request.getZip());
        order.setCountry(request.getCountry());
        order.setPhone(request.getPhone());

        BigDecimal subtotal = BigDecimal.ZERO;
        for (var itemDto : request.getItems()) {
            OrderItem item = new OrderItem();
            item.setProductId(itemDto.getProductId());
            item.setVariantId(itemDto.getVariantId());
            item.setProductName(itemDto.getProductName());
            item.setImageUrl(itemDto.getImageUrl());
            item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(itemDto.getUnitPrice());
            item.setTotalPrice(itemDto.getUnitPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity())));
            subtotal = subtotal.add(item.getTotalPrice());
            order.getItems().add(item);
        }

        BigDecimal shippingCost = "express".equalsIgnoreCase(request.getShipping()) ? BigDecimal.valueOf(9.99) : BigDecimal.ZERO;
        order.setSubtotal(subtotal);
        order.setShippingCost(shippingCost);
        order.setTotal(subtotal.add(shippingCost));

        Order savedOrder = orderRepository.save(order);

        return new CheckoutResponse(savedOrder.getOrderId(), savedOrder.getStatus(), "Orden creada correctamente");
    }

    public List<OrderSummaryResponse> getOrderSummariesForUser(User user) {
        return orderRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .map(order -> {
                    OrderSummaryResponse summary = new OrderSummaryResponse();
                    summary.setId(order.getId());
                    summary.setOrderId(order.getOrderId());
                    summary.setStatus(order.getStatus());
                    summary.setTotal(order.getTotal());
                    summary.setCreatedAt(order.getCreatedAt());
                    summary.setItemCount(order.getItems().size());
                    return summary;
                })
                .toList();
    }

    public OrderResponse getOrderByOrderId(User user, String orderId) {
        Order order = orderRepository.findByUserOrderByCreatedAtDesc(user).stream()
                .filter(o -> o.getOrderId().equals(orderId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setOrderId(order.getOrderId());
        response.setStatus(order.getStatus());
        response.setShippingMethod(order.getShippingMethod());
        response.setPaymentMethod(order.getPaymentMethod());
        response.setAddress(order.getAddress());
        response.setCity(order.getCity());
        response.setZip(order.getZip());
        response.setCountry(order.getCountry());
        response.setPhone(order.getPhone());
        response.setSubtotal(order.getSubtotal());
        response.setShippingCost(order.getShippingCost());
        response.setTotal(order.getTotal());
        response.setCreatedAt(order.getCreatedAt());
        response.setItems(order.getItems().stream().map(item -> {
            OrderItemResponse itemResponse = new OrderItemResponse();
            itemResponse.setProductId(item.getProductId());
            itemResponse.setVariantId(item.getVariantId());
            itemResponse.setProductName(item.getProductName());
            itemResponse.setImageUrl(item.getImageUrl());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setUnitPrice(item.getUnitPrice());
            itemResponse.setTotalPrice(item.getTotalPrice());
            return itemResponse;
        }).toList());

        return response;
    }
}
