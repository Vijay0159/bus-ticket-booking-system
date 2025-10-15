package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Payment;
import com.example.ticketbooking.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @Operation(summary = "Create a Payment")
    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment){
        Payment saved = paymentService.savePayment(payment);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Payment by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id){
        Optional<Payment> payment = paymentService.getPaymentById(id);
        return payment.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Payment by Booking ID")
    @GetMapping("/by-booking/{bookingId}")
    public ResponseEntity<Payment> getPaymentByBookingId(@PathVariable Long bookingId){
        Optional<Payment> payment = paymentService.getPaymentByBookingId(bookingId);
        return payment.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete Payment by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id){
        paymentService.deletePaymentById(id);
        return ResponseEntity.noContent().build();
    }
}
