package com.food_delivery_app.controller;

import com.food_delivery_app.entity.Invoice;
import com.food_delivery_app.implementation.InvoiceServiceImpl;
import com.food_delivery_app.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoice/api")
public class InvoiceController {

    @Autowired
    private InvoiceServiceImpl invoiceServiceImpl;

    @PostMapping("/generate/{orderId}")
    public ResponseEntity<ApiResponse> generateInvoice(
            @PathVariable Long orderId) {

        Invoice invoice =
                invoiceServiceImpl.generateInvoice(orderId);

        ApiResponse response = new ApiResponse(
                "Invoice Generated Successfully",
                invoice,
                HttpStatus.CREATED);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> getAllInvoices() {

        List<Invoice> invoices =
                invoiceServiceImpl.getAllInvoices();

        ApiResponse response = new ApiResponse(
                "Invoices Fetched Successfully",
                invoices,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> getInvoiceById(
            @PathVariable Long id) {

        Invoice invoice =
                invoiceServiceImpl.getInvoiceById(id);

        ApiResponse response = new ApiResponse(
                "Invoice Fetched Successfully",
                invoice,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getByOrderId/{orderId}")
    public ResponseEntity<ApiResponse> getInvoiceByOrderId(
            @PathVariable Long orderId) {

        Invoice invoice =
                invoiceServiceImpl.getInvoiceByOrderId(orderId);

        ApiResponse response = new ApiResponse(
                "Invoice Fetched Successfully",
                invoice,
                HttpStatus.OK);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}