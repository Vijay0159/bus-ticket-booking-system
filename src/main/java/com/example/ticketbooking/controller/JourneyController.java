package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Journey;
import com.example.ticketbooking.service.JourneyService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/journeys")
public class JourneyController {

    private final JourneyService journeyService;

    public JourneyController(JourneyService journeyService){
        this.journeyService = journeyService;
    }

    @Operation(summary = "Create a new Journey")
    @PostMapping
    public ResponseEntity<Journey> createJourney(@RequestBody Journey journey){
        Journey saved = journeyService.saveJourney(journey);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Journey by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Journey> getJourneyById(@PathVariable Long id){
        Optional<Journey> journey = journeyService.getJourneyById(id);
        return journey.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Journeys by Route ID")
    @GetMapping("/by-route/{routeId}")
    public List<Journey> getJourneysByRoute(@PathVariable Long routeId){
        return journeyService.getJourneysByRouteId(routeId);
    }

    @Operation(summary = "Get Journeys by Departure Time Range")
    @GetMapping("/between")
    public List<Journey> getJourneysBetweenDeparture(
            @RequestParam String start,
            @RequestParam String end){
        LocalDateTime startTime = LocalDateTime.parse(start);
        LocalDateTime endTime = LocalDateTime.parse(end);
        return journeyService.getJourneysBetweenDeparture(startTime, endTime);
    }

    @Operation(summary = "Delete Journey by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJourney(@PathVariable Long id){
        journeyService.deleteJourneyById(id);
        return ResponseEntity.noContent().build();
    }
}
