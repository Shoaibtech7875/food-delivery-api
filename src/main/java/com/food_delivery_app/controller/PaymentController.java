package com.food_delivery_app.controller;

import com.food_delivery_app.dto.PaymentVerificationRequest;
import com.food_delivery_app.entity.Payment;
import com.food_delivery_app.entity.PaymentMethod;
import com.food_delivery_app.entity.PaymentStatus;
import com.food_delivery_app.implementation.PaymentServiceImple;
import com.food_delivery_app.response.ApiResponse;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment/api")
public class PaymentController {

    @Autowired
    private PaymentServiceImple paymentServiceImple;

    @PostMapping("/create/{orderId}")
    public ResponseEntity<ApiResponse> createPayment(@PathVariable Long orderId
            ,@RequestParam PaymentMethod paymentMethod){

        Payment payment = paymentServiceImple.createPayment(orderId, paymentMethod);

        ApiResponse response=new ApiResponse(
                "Payment Create SuccessFully"
                ,payment
                ,HttpStatus.CREATED);

        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    @GetMapping("/getAllPayment")
    public ResponseEntity<ApiResponse> fetchAllPayment(){
        List<Payment> allPayments = paymentServiceImple.getAllPayments();

        ApiResponse response=new ApiResponse(
                "get all Payment successfully"
                ,allPayments
                ,HttpStatus.OK);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> paymentGetById(@PathVariable Long id){
        Payment paymentById = paymentServiceImple.getPaymentById(id);

        ApiResponse response=new ApiResponse(
                "get payment by id successfully"
                ,paymentById
                ,HttpStatus.OK);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/update/{id}")
    public  ResponseEntity<ApiResponse>  updatePayment(@PathVariable Long id
            ,@RequestParam PaymentStatus paymentStatus){
        Payment paymentUpdate = paymentServiceImple.updatePaymentStatus(id, paymentStatus);
        ApiResponse response=new ApiResponse(
                "payment update successfully"
                ,paymentUpdate
                ,HttpStatus.OK);
        return  new ResponseEntity<>(response,HttpStatus.OK);

    }

    @PostMapping("/razorpay/{orderId}")
    public ResponseEntity<?> createRazorpayOrder(
            @PathVariable Long orderId)
            throws RazorpayException {

        JSONObject razorpayOrder =
                paymentServiceImple.createRazorpayOrder(orderId);

        ApiResponse response = new ApiResponse(
                "Razorpay Order Created Successfully",
                razorpayOrder,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify")
    public ResponseEntity<ApiResponse> verifyPayment(
            @RequestBody PaymentVerificationRequest request)
            throws RazorpayException {

        Payment payment =
                paymentServiceImple.verifyPayment(request);

        ApiResponse response = new ApiResponse(
                "Payment Verified Successfully",
                payment,
                HttpStatus.OK);

        return ResponseEntity.ok(response);
    }

}
