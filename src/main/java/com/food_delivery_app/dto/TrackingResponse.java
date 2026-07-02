package com.food_delivery_app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TrackingResponse {

    private Long orderId;

    private String orderStatus;

    private String deliveryBoyName;

    private String phoneNumber;

    private String vehicleNumber;

    private Double latitude;

    private Double longitude;
}