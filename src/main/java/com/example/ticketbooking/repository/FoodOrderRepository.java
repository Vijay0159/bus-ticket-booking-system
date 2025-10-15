package com.example.ticketbooking.repository;

import com.example.ticketbooking.entity.FoodOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodOrderRepository extends JpaRepository<FoodOrder, Long> {

    List<FoodOrder> findByBookingBookingId(Long bookingId);
}
