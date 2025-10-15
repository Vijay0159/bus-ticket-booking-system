package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.FoodOrder;
import com.example.ticketbooking.service.FoodOrderService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/food-orders")
public class FoodOrderController {

    private final FoodOrderService foodOrderService;

    public FoodOrderController(FoodOrderService foodOrderService){
        this.foodOrderService = foodOrderService;
    }

    @Operation(summary = "Create Food Order")
    @PostMapping
    public ResponseEntity<FoodOrder> createFoodOrder(@RequestBody FoodOrder foodOrder){
        FoodOrder saved = foodOrderService.saveFoodOrder(foodOrder);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Food Order by ID")
    @GetMapping("/{id}")
    public ResponseEntity<FoodOrder> getFoodOrderById(@PathVariable Long id){
        Optional<FoodOrder> order = foodOrderService.getFoodOrderById(id);
        return order.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Food Orders by Booking ID")
    @GetMapping("/by-booking/{bookingId}")
    public List<FoodOrder> getFoodOrdersByBooking(@PathVariable Long bookingId){
        return foodOrderService.getFoodOrdersByBookingId(bookingId);
    }

    @Operation(summary = "Delete Food Order by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodOrder(@PathVariable Long id){
        foodOrderService.deleteFoodOrderById(id);
        return ResponseEntity.noContent().build();
    }
}
