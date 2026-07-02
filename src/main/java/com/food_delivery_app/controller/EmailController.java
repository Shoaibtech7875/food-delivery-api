package com.food_delivery_app.controller;

import com.food_delivery_app.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("email/api")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public String sendMail(@RequestParam String to) {

        emailService.sendEmail(
                to,
                "Order Confirmed",
                "Your order has been placed successfully."
        );

        return "Email Sent Successfully";
    }

}
