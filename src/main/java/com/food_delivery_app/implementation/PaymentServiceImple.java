package com.food_delivery_app.implementation;

import com.food_delivery_app.dto.PaymentVerificationRequest;
import com.food_delivery_app.entity.*;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.OrderRepository;
import com.food_delivery_app.repository.PaymentRepository;
import com.food_delivery_app.service.PaymentService;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentServiceImple implements PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private RazorpayClient razorpayClient;

    @Value("${razorpay.key.secret}")
    private String secretKey;

    @Override
    public Payment createPayment(Long orderId, PaymentMethod paymentMethod) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found with id : " + orderId));
        Payment payment=new Payment();
        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPymentMethod(paymentMethod);
        payment.setPaymentStatus(PaymentStatus.PENDING);
        payment.setPymentTime(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public Payment getPaymentById(Long id) {

        return paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found with id " + id));
    }

    @Override
    public Payment updatePaymentStatus(Long id, PaymentStatus paymentStatus) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found with id" + id));
        payment.setPaymentStatus(paymentStatus);

        return paymentRepository.save(payment);
    }

    @Override
    public JSONObject createRazorpayOrder(Long orderId) throws RazorpayException {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Order not found with id : " + orderId));

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found"));

        JSONObject orderRequest = new JSONObject();

        orderRequest.put(
                "amount",
                order.getTotalAmount().intValue() * 100);

        orderRequest.put("currency", "INR");

        orderRequest.put(
                "receipt",
                "receipt_" + order.getId());

        com.razorpay.Order razorpayOrder =
                razorpayClient.orders.create(orderRequest);

        // Save razorpay order id in payment table
        payment.setRazorpayOrderId(
                razorpayOrder.get("id"));

        paymentRepository.save(payment);

        return razorpayOrder.toJson();
    }

    @Override
    public Payment verifyPayment(PaymentVerificationRequest request) throws RazorpayException {


        JSONObject options = new JSONObject();

        options.put("razorpay_order_id",
                request.getRazorpayOrderId());

        options.put("razorpay_payment_id",
                request.getRazorpayPaymentId());

        options.put("razorpay_signature",
                request.getRazorpaySignature());

        boolean isValid =
                Utils.verifyPaymentSignature(options, secretKey);

        Payment payment =
                paymentRepository.findByRazorpayOrderId(
                                request.getRazorpayOrderId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Payment not found"));

        payment.setRazorpayPaymentId(
                request.getRazorpayPaymentId());

        payment.setRazorpaySignature(
                request.getRazorpaySignature());

        payment.setTransactionId(
                request.getRazorpayPaymentId());

        if (isValid) {

            payment.setPaymentStatus(PaymentStatus.SUCCESS);

            Order order = payment.getOrder();

            order.setStatus(OrderStatus.CONFIRMED);

            orderRepository.save(order);

        } else {

            payment.setPaymentStatus(PaymentStatus.FAILED);
        }

        return paymentRepository.save(payment);
    }
}
