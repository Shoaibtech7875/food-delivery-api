package com.food_delivery_app.service;

import com.food_delivery_app.entity.DeliveryBoy;

import java.util.List;

public interface DeliveryBoyService {
    DeliveryBoy createDeliveryBoy(DeliveryBoy deliveryBoy);

    List<DeliveryBoy> getAllDeliveryBoy();

    DeliveryBoy getDeliveryBoyById(Long id);

    DeliveryBoy updateDeliveryBoy(DeliveryBoy deliveryBoy, Long id);

    void deleteDeliveryBoy(Long id);

    DeliveryBoy updateLocation(Long id, Double latitude, Double longitude);
}
