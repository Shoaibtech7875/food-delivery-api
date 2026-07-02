package com.food_delivery_app.repository;

import com.food_delivery_app.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InvoiceRepository extends JpaRepository<Invoice,Long> {

    Optional<Invoice> findByOrderId(Long orderId);
}
