package com.example.ticketbooking.repository;

import com.example.ticketbooking.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Payment findByBookingBookingId(Long bookingId);
}
