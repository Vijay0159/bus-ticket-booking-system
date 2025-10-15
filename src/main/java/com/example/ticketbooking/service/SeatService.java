package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Seat;

import java.util.List;
import java.util.Optional;

public interface SeatService {
    Seat saveSeat(Seat seat);
    Optional<Seat> getSeatById(Long id);
    List<Seat> getSeatsByBusId(Long busId);
    Optional<Seat> getSeatByBusIdAndSeatNumber(Long busId, String seatNumber);
    void deleteSeatById(Long id);
}
