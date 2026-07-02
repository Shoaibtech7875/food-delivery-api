package com.food_delivery_app.controller;

import com.food_delivery_app.implementation.OrderServiceImple;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.food_delivery_app.entity.Order;
import com.food_delivery_app.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order/api")
public class OrderController {

    @Autowired
    private OrderServiceImple orderService;

    @PostMapping("/place")
    public ResponseEntity<ApiResponse> placeOrder(
            @RequestParam Long userId,
            @RequestParam Long addressId) {

        Order order = orderService.placeOrder(userId, addressId);

        ApiResponse response = new ApiResponse(
                "Order placed successfully",
                order,
                HttpStatus.CREATED);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse> getAllOrders() {

        List<Order> orders = orderService.getAllOrders();

        ApiResponse response = new ApiResponse(
                "All orders fetched successfully",
                orders,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getOrderById(
            @PathVariable Long id) {

        Order order = orderService.getOrderById(id);

        ApiResponse response = new ApiResponse(
                "Order fetched successfully",
                order,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> getOrdersByUserId(
            @PathVariable Long userId) {

        List<Order> orders = orderService.getOrdersByUserId(userId);

        ApiResponse response = new ApiResponse(
                "User orders fetched successfully",
                orders,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<ApiResponse> cancelOrder(
            @PathVariable Long id) {

        Order order = orderService.cancelOrder(id);

        ApiResponse response = new ApiResponse(
                "Order cancelled successfully",
                order,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
