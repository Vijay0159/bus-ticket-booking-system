package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Bus;
import com.example.ticketbooking.service.BusService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    private final BusService busService;

    public BusController(BusService busService){
        this.busService = busService;
    }

    @Operation(summary = "Create a new Bus")
    @PostMapping
    public ResponseEntity<Bus> createBus(@RequestBody Bus bus){
        Bus savedBus = busService.saveBus(bus);
        return ResponseEntity.ok(savedBus);
    }

    @Operation(summary = "Get Bus by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Bus> getBusById(@PathVariable Long id){
        Optional<Bus> bus = busService.getBusById(id);
        return bus.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all Buses")
    @GetMapping
    public List<Bus> getAllBuses(){
        return busService.getAllBuses();
    }

    @Operation(summary = "Delete Bus by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id){
        busService.deleteBusById(id);
        return ResponseEntity.noContent().build();
    }
}
