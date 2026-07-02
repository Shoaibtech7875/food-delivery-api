package com.food_delivery_app.repository;

import com.food_delivery_app.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CartRepository extends JpaRepository<Cart ,Long> {
    Optional<Cart> findByUserId(Long userId);
}
