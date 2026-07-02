package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.Invoice;
import com.food_delivery_app.entity.Order;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.InvoiceRepository;
import com.food_delivery_app.repository.OrderRepository;
import com.food_delivery_app.service.InvoiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Invoice generateInvoice(Long orderId) {

        if (invoiceRepository.findByOrderId(orderId).isPresent()) {
            throw new RuntimeException("Invoice already exists for this order");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("order id not found"));

        Invoice invoice=new Invoice();
        invoice.setInvoiceNumber("INV-" +System.currentTimeMillis());
        invoice.setCustomerName(order.getUser().getName());
        invoice.setCustomerPhone(order.getUser().getPhoneNumber());
        invoice.setAmount(order.getTotalAmount());
        invoice.setInvoiceDate(LocalDateTime.now());
        invoice.setOrder(order);

       return invoiceRepository.save(invoice);
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    @Override
    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Invoice not found"));
    }

    @Override
    public Invoice getInvoiceByOrderId(Long orderId) {

        return invoiceRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Invoice not found for order id : "
                                        + orderId));
    }
}
