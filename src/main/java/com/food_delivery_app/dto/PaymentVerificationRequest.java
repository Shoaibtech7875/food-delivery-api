package com.food_delivery_app.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentVerificationRequest {


    private String razorpayOrderId;

    private String razorpayPaymentId;

    private String razorpaySignature;


}
