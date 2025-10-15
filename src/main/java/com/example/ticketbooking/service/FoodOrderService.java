package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.FoodOrder;

import java.util.List;
import java.util.Optional;

public interface FoodOrderService {
    FoodOrder saveFoodOrder(FoodOrder foodOrder);
    Optional<FoodOrder> getFoodOrderById(Long id);
    List<FoodOrder> getFoodOrdersByBookingId(Long bookingId);
    void deleteFoodOrderById(Long id);
}
