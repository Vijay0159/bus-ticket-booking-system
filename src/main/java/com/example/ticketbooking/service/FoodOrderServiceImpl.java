package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.FoodOrder;
import com.example.ticketbooking.repository.FoodOrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodOrderServiceImpl implements FoodOrderService {

    private final FoodOrderRepository foodOrderRepository;

    public FoodOrderServiceImpl(FoodOrderRepository foodOrderRepository){
        this.foodOrderRepository = foodOrderRepository;
    }

    @Override
    public FoodOrder saveFoodOrder(FoodOrder foodOrder){
        return foodOrderRepository.save(foodOrder);
    }

    @Override
    public Optional<FoodOrder> getFoodOrderById(Long id){
        return foodOrderRepository.findById(id);
    }

    @Override
    public List<FoodOrder> getFoodOrdersByBookingId(Long bookingId){
        return foodOrderRepository.findByBookingBookingId(bookingId);
    }

    @Override
    public void deleteFoodOrderById(Long id){
        foodOrderRepository.deleteById(id);
    }
}
