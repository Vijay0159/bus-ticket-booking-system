package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Booking;
import com.example.ticketbooking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    @Operation(summary = "Create a Booking")
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking){
        Booking saved = bookingService.saveBooking(booking);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Booking by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id){
        Optional<Booking> booking = bookingService.getBookingById(id);
        return booking.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Bookings by User ID")
    @GetMapping("/by-user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId){
        return bookingService.getBookingsByUserId(userId);
    }

    @Operation(summary = "Get Bookings by Journey ID")
    @GetMapping("/by-journey/{journeyId}")
    public List<Booking> getBookingsByJourney(@PathVariable Long journeyId){
        return bookingService.getBookingsByJourneyId(journeyId);
    }

    @Operation(summary = "Delete Booking by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id){
        bookingService.deleteBookingById(id);
        return ResponseEntity.noContent().build();
    }
}
