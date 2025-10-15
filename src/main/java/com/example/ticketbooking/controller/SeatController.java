package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Seat;
import com.example.ticketbooking.service.SeatService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService){
        this.seatService = seatService;
    }

    @Operation(summary = "Create a new Seat")
    @PostMapping
    public ResponseEntity<Seat> createSeat(@RequestBody Seat seat){
        Seat saved = seatService.saveSeat(seat);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Seat by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Seat> getSeatById(@PathVariable Long id){
        Optional<Seat> seat = seatService.getSeatById(id);
        return seat.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Seats by Bus ID")
    @GetMapping("/by-bus/{busId}")
    public List<Seat> getSeatsByBus(@PathVariable Long busId){
        return seatService.getSeatsByBusId(busId);
    }

    @Operation(summary = "Get Seat by Bus ID and Seat Number")
    @GetMapping("/by-bus/{busId}/seat/{seatNumber}")
    public ResponseEntity<Seat> getSeatByBusAndNumber(@PathVariable Long busId, @PathVariable String seatNumber){
        Optional<Seat> seat = seatService.getSeatByBusIdAndSeatNumber(busId, seatNumber);
        return seat.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Delete Seat by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeat(@PathVariable Long id){
        seatService.deleteSeatById(id);
        return ResponseEntity.noContent().build();
    }
}
