package com.example.rentalservice.controller;

import com.example.rentalservice.model.Payment;
import com.example.rentalservice.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<Payment> all() {
        return paymentService.getAll();
    }

    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody Payment payment,
            @RequestParam Long rentalId
    ) {
        return ResponseEntity.ok(paymentService.create(payment, rentalId));
    }
}