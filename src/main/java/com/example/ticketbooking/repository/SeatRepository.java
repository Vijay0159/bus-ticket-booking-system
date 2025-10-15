package com.example.ticketbooking.repository;

import com.example.ticketbooking.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByBusBusId(Long busId);

    Seat findByBusBusIdAndSeatNumber(Long busId, String seatNumber);
}
