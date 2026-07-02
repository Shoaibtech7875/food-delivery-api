package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.DeliveryBoy;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.DeliveryBoyRepository;
import com.food_delivery_app.service.DeliveryBoyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeliveryBoyServiceImpl implements DeliveryBoyService {
    @Autowired
    private DeliveryBoyRepository deliveryBoyRepository;

    @Override
    public DeliveryBoy createDeliveryBoy(DeliveryBoy deliveryBoy) {
        return deliveryBoyRepository.save(deliveryBoy);
    }

    @Override
    public List<DeliveryBoy> getAllDeliveryBoy() {
        return deliveryBoyRepository.findAll();
    }

    @Override
    public DeliveryBoy getDeliveryBoyById(Long id) {

        return deliveryBoyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery Boy not found with id : " + id));
    }

    @Override
    public DeliveryBoy updateDeliveryBoy(DeliveryBoy deliveryBoy, Long id) {

        DeliveryBoy existingDeliveryBoy = deliveryBoyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery Boy not found with id : " + id));

        existingDeliveryBoy.setName(deliveryBoy.getName());
        existingDeliveryBoy.setPhoneNumber(deliveryBoy.getPhoneNumber());
        existingDeliveryBoy.setEmail(deliveryBoy.getEmail());
        existingDeliveryBoy.setVehicleNumber(deliveryBoy.getVehicleNumber());
        existingDeliveryBoy.setLatitude(deliveryBoy.getLatitude());
        existingDeliveryBoy.setLongitude(deliveryBoy.getLongitude());
        existingDeliveryBoy.setAvailable(deliveryBoy.getAvailable());

        return deliveryBoyRepository.save(existingDeliveryBoy);
    }

    @Override
    public void deleteDeliveryBoy(Long id) {

        DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery Boy not found with id : " + id));

        deliveryBoyRepository.delete(deliveryBoy);
    }

    @Override
    public DeliveryBoy updateLocation(Long id, Double latitude, Double longitude) {

        DeliveryBoy deliveryBoy = deliveryBoyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Delivery Boy not found with id : " + id));

        deliveryBoy.setLatitude(latitude);
        deliveryBoy.setLongitude(longitude);

        return deliveryBoyRepository.save(deliveryBoy);
    }

}
