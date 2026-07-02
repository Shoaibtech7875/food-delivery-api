package com.food_delivery_app.controller;

import com.food_delivery_app.dto.DashboardResponseDto;
import com.food_delivery_app.entity.*;

import com.food_delivery_app.implementation.AdminServiceImple;
import com.food_delivery_app.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/api")
public class AdminController {

    @Autowired
    private AdminServiceImple adminServiceImpl;

    // ================= USER =================

    @GetMapping("/users")
    public ResponseEntity<ApiResponse> getAllUsers() {

        List<User> users = adminServiceImpl.getAllUsers();

        ApiResponse response = new ApiResponse(
                "Users fetched successfully",
                users,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse> getUserById(
            @PathVariable Long id) {

        User user = adminServiceImpl.getUserById(id);

        ApiResponse response = new ApiResponse(
                "User fetched successfully",
                user,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<ApiResponse> deleteUser(
            @PathVariable Long id) {

        adminServiceImpl.deleteUser(id);

        ApiResponse response = new ApiResponse(
                "User deleted successfully",
                null,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    // ================= ORDER =================

    @GetMapping("/orders")
    public ResponseEntity<ApiResponse> getAllOrders() {

        List<Order> orders = adminServiceImpl.getAllOrders();

        ApiResponse response = new ApiResponse(
                "Orders fetched successfully",
                orders,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<ApiResponse> getOrderById(
            @PathVariable Long id) {

        Order order = adminServiceImpl.getOrderById(id);

        ApiResponse response = new ApiResponse(
                "Order fetched successfully",
                order,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/orders/{id}/status")
    public ResponseEntity<ApiResponse> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status) {

        Order order =
                adminServiceImpl.updateOrderStatus(id, status);

        ApiResponse response = new ApiResponse(
                "Order status updated successfully",
                order,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    // ================= FOOD =================

    @GetMapping("/foods")
    public ResponseEntity<ApiResponse> getAllFoods() {

        List<FoodItem> foods = adminServiceImpl.getAllFoods();

        ApiResponse response = new ApiResponse(
                "Foods fetched successfully",
                foods,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    // ================= PAYMENT =================

    @GetMapping("/payments")
    public ResponseEntity<ApiResponse> getAllPayments() {

        List<Payment> payments =
                adminServiceImpl.getAllPayments();

        ApiResponse response = new ApiResponse(
                "Payments fetched successfully",
                payments,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    // ================= INVOICE =================

    @GetMapping("/invoices")
    public ResponseEntity<ApiResponse> getAllInvoices() {

        List<Invoice> invoices =
                adminServiceImpl.getAllInvoices();

        ApiResponse response = new ApiResponse(
                "Invoices fetched successfully",
                invoices,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    // ================= DASHBOARD =================

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse> getDashboard() {

        DashboardResponseDto dashboard =
                adminServiceImpl.getDashboard();

        ApiResponse response = new ApiResponse(
                "Dashboard fetched successfully",
                dashboard,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }
}