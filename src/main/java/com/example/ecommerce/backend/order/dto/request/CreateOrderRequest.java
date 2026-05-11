package com.example.ecommerce.backend.order.dto.request;

import jakarta.validation.constraints.NotNull;

/**
 * Request payload used to checkout a cart into a confirmed order.
 */
public record CreateOrderRequest(
        @NotNull(message = "Cart ID is required")
        Long cartId,
        String couponCode
) {
}