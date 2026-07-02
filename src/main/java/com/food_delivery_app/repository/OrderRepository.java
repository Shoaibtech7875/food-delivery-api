package com.food_delivery_app.repository;

import com.food_delivery_app.entity.Order;
import com.food_delivery_app.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order,Long> {

    List<Order> findOrdersByUserId(Long userId);

    boolean existsByUserIdAndStatus(Long userId, OrderStatus status);
}
