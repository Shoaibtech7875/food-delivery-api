package com.food_delivery_app.controller;

import com.food_delivery_app.dto.TrackingResponse;
import com.food_delivery_app.entity.Order;
import com.food_delivery_app.response.ApiResponse;
import com.food_delivery_app.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tracking")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    // Assign Delivery Boy
    @PutMapping("/assign")
    public ResponseEntity<ApiResponse> assignDeliveryBoy(
            @RequestParam Long orderId,
            @RequestParam Long deliveryBoyId) {

        Order order = trackingService.assignDeliveryBoy(orderId, deliveryBoyId);

        ApiResponse response = new ApiResponse(
                "Delivery Boy Assigned Successfully",
                order,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get Tracking Details
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse> getTracking(
            @PathVariable Long orderId) {

        TrackingResponse tracking = trackingService.getTracking(orderId);

        ApiResponse response = new ApiResponse(
                "Tracking Details Fetched Successfully",
                tracking,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Mark Order as Delivered
    @PutMapping("/delivered/{orderId}")
    public ResponseEntity<ApiResponse> markAsDelivered(
            @PathVariable Long orderId) {

        Order order = trackingService.markAsDelivered(orderId);

        ApiResponse response = new ApiResponse(
                "Order Delivered Successfully",
                order,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}