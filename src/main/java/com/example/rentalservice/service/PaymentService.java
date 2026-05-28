package com.example.rentalservice.service;

import com.example.rentalservice.model.Payment;
import com.example.rentalservice.model.Rental;
import com.example.rentalservice.repository.PaymentRepository;
import com.example.rentalservice.repository.RentalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RentalRepository rentalRepository;

    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    public Payment create(Payment payment, Long rentalId) {

        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        payment.setRental(rental);
        payment.setPaymentDate(LocalDateTime.now());

        if (payment.getStatus() == null || payment.getStatus().isBlank()) {
            payment.setStatus("CREATED");
        }

        return paymentRepository.save(payment);
    }
}