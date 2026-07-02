package com.food_delivery_app.repository;


import com.food_delivery_app.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CartItemRepository extends JpaRepository<CartItem ,Long> {


}
