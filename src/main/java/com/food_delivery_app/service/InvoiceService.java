package com.food_delivery_app.service;

import com.food_delivery_app.entity.Invoice;

import java.util.List;

public interface InvoiceService {

    Invoice generateInvoice(Long orderId);

    List<Invoice> getAllInvoices();

    Invoice getInvoiceById(Long id);

    Invoice getInvoiceByOrderId(Long orderId);
}
