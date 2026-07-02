package com.food_delivery_app.implementation;

import com.food_delivery_app.dto.TrackingResponse;
import com.food_delivery_app.entity.DeliveryBoy;
import com.food_delivery_app.entity.Order;
import com.food_delivery_app.entity.OrderStatus;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.DeliveryBoyRepository;
import com.food_delivery_app.repository.OrderRepository;
import com.food_delivery_app.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrackingServiceImpl implements TrackingService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DeliveryBoyRepository deliveryBoyRepository;

    @Override
    public Order assignDeliveryBoy(Long orderId, Long deliveryBoyId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id : " + orderId));

        DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(deliveryBoyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery Boy not found with id : " + deliveryBoyId));

        order.setDeliveryBoy(deliveryBoy);
        order.setStatus(OrderStatus.OUT_FOR_DELIVERY);

        return orderRepository.save(order);
    }

    @Override
    public TrackingResponse getTracking(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id : " + orderId));

        DeliveryBoy deliveryBoy = order.getDeliveryBoy();

        TrackingResponse response = new TrackingResponse();

        response.setOrderId(order.getId());
        response.setOrderStatus(order.getStatus().name());
        response.setDeliveryBoyName(deliveryBoy.getName());
        response.setPhoneNumber(deliveryBoy.getPhoneNumber());
        response.setVehicleNumber(deliveryBoy.getVehicleNumber());
        response.setLatitude(deliveryBoy.getLatitude());
        response.setLongitude(deliveryBoy.getLongitude());

        return response;
    }

    @Override
    public Order markAsDelivered(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id : " + orderId));

        order.setStatus(OrderStatus.DELIVERED);

        DeliveryBoy deliveryBoy = order.getDeliveryBoy();
        deliveryBoy.setAvailable(true);

        deliveryBoyRepository.save(deliveryBoy);

        return orderRepository.save(order);
    }
}