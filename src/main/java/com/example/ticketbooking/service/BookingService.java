package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    Booking saveBooking(Booking booking);
    Optional<Booking> getBookingById(Long id);
    List<Booking> getBookingsByUserId(Long userId);
    List<Booking> getBookingsByJourneyId(Long journeyId);
    void deleteBookingById(Long id);
}
