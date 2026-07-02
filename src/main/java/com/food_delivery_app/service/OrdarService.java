package com.food_delivery_app.service;

import com.food_delivery_app.entity.Order;

import java.util.List;

public interface OrdarService {

    Order placeOrder(Long userId, Long addressId);

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    List<Order> getOrdersByUserId(Long userId);

    Order cancelOrder(Long id);
}
