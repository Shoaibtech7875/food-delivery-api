package com.food_delivery_app.service;

import com.food_delivery_app.dto.PaymentVerificationRequest;
import com.food_delivery_app.entity.Payment;
import com.food_delivery_app.entity.PaymentMethod;
import com.food_delivery_app.entity.PaymentStatus;
import com.razorpay.RazorpayException;
import org.json.JSONObject;

import java.util.List;

public interface PaymentService {
    Payment createPayment(Long orderId, PaymentMethod paymentMethod);

    List<Payment> getAllPayments();

    Payment getPaymentById(Long id);

    Payment updatePaymentStatus(Long id, PaymentStatus paymentStatus);

    JSONObject createRazorpayOrder(Long orderId) throws RazorpayException;

    Payment verifyPayment(PaymentVerificationRequest request)
            throws RazorpayException;
}
