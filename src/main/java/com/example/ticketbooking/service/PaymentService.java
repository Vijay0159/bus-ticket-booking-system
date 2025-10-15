package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Payment;

import java.util.Optional;

public interface PaymentService {
    Payment savePayment(Payment payment);
    Optional<Payment> getPaymentById(Long id);
    Optional<Payment> getPaymentByBookingId(Long bookingId);
    void deletePaymentById(Long id);
}
