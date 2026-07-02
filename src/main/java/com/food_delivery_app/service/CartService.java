package com.food_delivery_app.service;

import com.food_delivery_app.entity.Cart;

public interface CartService {
    Cart createCart(Long userId);

    Cart addToCart(Long cartId, Long foodId, Integer quantity);

    Cart getCartById(Long id);

    void clearCart(Long id);
}
