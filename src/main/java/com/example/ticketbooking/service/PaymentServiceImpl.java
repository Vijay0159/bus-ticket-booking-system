package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Payment;
import com.example.ticketbooking.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentServiceImpl(PaymentRepository paymentRepository){
        this.paymentRepository = paymentRepository;
    }

    @Override
    public Payment savePayment(Payment payment){
        // Add payment processing validation if needed
        return paymentRepository.save(payment);
    }

    @Override
    public Optional<Payment> getPaymentById(Long id){
        return paymentRepository.findById(id);
    }

    @Override
    public Optional<Payment> getPaymentByBookingId(Long bookingId){
        return Optional.ofNullable(paymentRepository.findByBookingBookingId(bookingId));
    }

    @Override
    public void deletePaymentById(Long id){
        paymentRepository.deleteById(id);
    }
}
