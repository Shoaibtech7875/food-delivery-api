package com.food_delivery_app.service;

import com.food_delivery_app.dto.DashboardResponseDto;
import com.food_delivery_app.entity.*;

import java.util.List;

public interface AdminService {

    // User
    List<User> getAllUsers();
    User getUserById(Long id);
    void deleteUser(Long id);

    // Order
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    Order updateOrderStatus(Long orderId, OrderStatus status);

    // Food
    List<FoodItem> getAllFoods();

    // Payment
    List<Payment> getAllPayments();

    // Invoice
    List<Invoice> getAllInvoices();

    // Dashboard
    DashboardResponseDto getDashboard();
}
