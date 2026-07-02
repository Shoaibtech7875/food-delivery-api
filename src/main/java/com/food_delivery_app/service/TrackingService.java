package com.food_delivery_app.service;

import com.food_delivery_app.dto.TrackingResponse;
import com.food_delivery_app.entity.Order;

public interface TrackingService {

    Order assignDeliveryBoy(Long orderId, Long deliveryBoyId);

    TrackingResponse getTracking(Long orderId);

    Order markAsDelivered(Long orderId);
}
