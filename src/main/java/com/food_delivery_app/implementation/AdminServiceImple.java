package com.food_delivery_app.implementation;

import com.food_delivery_app.dto.DashboardResponseDto;
import com.food_delivery_app.entity.*;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.*;
import com.food_delivery_app.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImple implements AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("User Id not found"+id));
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        userRepository.delete(user);

    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Order Id not Found of this "+id));
    }

    @Override
    public Order updateOrderStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order Id Not Found of this" + orderId));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public List<FoodItem> getAllFoods() {
        return foodItemRepository.findAll();
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public DashboardResponseDto getDashboard() {

        DashboardResponseDto dashboardResponseDto
                =new DashboardResponseDto();

        dashboardResponseDto.setTotalUsers((long)
                userRepository.findAll().size());

        dashboardResponseDto.setTotalOrders((long)
                orderRepository.findAll().size());

        dashboardResponseDto.setTotalFoods((long)
                foodItemRepository.findAll().size());

        dashboardResponseDto.setTotalPayments((long)
                paymentRepository.findAll().size());

        double revenue = orderRepository.findAll()
                .stream().mapToDouble(Order::getTotalAmount).sum();

        dashboardResponseDto.setTotalRevenue(revenue);

        return dashboardResponseDto;
    }
}
