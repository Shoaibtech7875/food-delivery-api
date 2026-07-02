package com.food_delivery_app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RazorpayOrderResponse {
    private String orderId;
    private Integer amount;
    private String currency;
}
