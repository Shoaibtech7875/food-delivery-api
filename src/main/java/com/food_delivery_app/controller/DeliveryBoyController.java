package com.food_delivery_app.controller;

import com.food_delivery_app.entity.DeliveryBoy;
import com.food_delivery_app.response.ApiResponse;
import com.food_delivery_app.service.DeliveryBoyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/delivery-boy")
public class DeliveryBoyController {

    @Autowired
    private DeliveryBoyService deliveryBoyService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createDeliveryBoy(
            @RequestBody DeliveryBoy deliveryBoy) {

        DeliveryBoy saveDeliveryBoy =
                deliveryBoyService.createDeliveryBoy(deliveryBoy);

        ApiResponse response = new ApiResponse(
                "Delivery Boy Created Successfully",
                saveDeliveryBoy,
                HttpStatus.CREATED);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> getAllDeliveryBoy() {

        List<DeliveryBoy> deliveryBoys =
                deliveryBoyService.getAllDeliveryBoy();

        ApiResponse response = new ApiResponse(
                "Delivery Boy List Fetched Successfully",
                deliveryBoys,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> getDeliveryBoyById(
            @PathVariable Long id) {

        DeliveryBoy deliveryBoy =
                deliveryBoyService.getDeliveryBoyById(id);

        ApiResponse response = new ApiResponse(
                "Delivery Boy Fetched Successfully",
                deliveryBoy,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateDeliveryBoy(
            @RequestBody DeliveryBoy deliveryBoy,
            @PathVariable Long id) {

        DeliveryBoy updateDeliveryBoy =
                deliveryBoyService.updateDeliveryBoy(deliveryBoy, id);

        ApiResponse response = new ApiResponse(
                "Delivery Boy Updated Successfully",
                updateDeliveryBoy,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteDeliveryBoy(
            @PathVariable Long id) {

        deliveryBoyService.deleteDeliveryBoy(id);

        ApiResponse response = new ApiResponse(
                "Delivery Boy Deleted Successfully",
                null,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/updateLocation/{id}")
    public ResponseEntity<ApiResponse> updateLocation(
            @PathVariable Long id,
            @RequestParam Double latitude,
            @RequestParam Double longitude) {

        DeliveryBoy deliveryBoy =
                deliveryBoyService.updateLocation(id, latitude, longitude);

        ApiResponse response = new ApiResponse(
                "Location Updated Successfully",
                deliveryBoy,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
