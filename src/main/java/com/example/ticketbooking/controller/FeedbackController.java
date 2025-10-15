package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Feedback;
import com.example.ticketbooking.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService){
        this.feedbackService = feedbackService;
    }

    @Operation(summary = "Create Feedback")
    @PostMapping
    public ResponseEntity<Feedback> createFeedback(@RequestBody Feedback feedback){
        Feedback saved = feedbackService.saveFeedback(feedback);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Get Feedback by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable Long id){
        Optional<Feedback> feedback = feedbackService.getFeedbackById(id);
        return feedback.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Feedback by Driver ID")
    @GetMapping("/by-driver/{driverId}")
    public List<Feedback> getFeedbackByDriver(@PathVariable Long driverId){
        return feedbackService.getFeedbacksByDriverId(driverId);
    }

    @Operation(summary = "Get Feedback by Bus ID")
    @GetMapping("/by-bus/{busId}")
    public List<Feedback> getFeedbackByBus(@PathVariable Long busId){
        return feedbackService.getFeedbacksByBusId(busId);
    }

    @Operation(summary = "Delete Feedback by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Long id){
        feedbackService.deleteFeedbackById(id);
        return ResponseEntity.noContent().build();
    }
}
