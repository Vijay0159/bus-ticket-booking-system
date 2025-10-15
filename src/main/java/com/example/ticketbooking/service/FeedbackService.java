package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Feedback;

import java.util.List;
import java.util.Optional;

public interface FeedbackService {
    Feedback saveFeedback(Feedback feedback);
    Optional<Feedback> getFeedbackById(Long id);
    List<Feedback> getFeedbacksByDriverId(Long driverId);
    List<Feedback> getFeedbacksByBusId(Long busId);
    void deleteFeedbackById(Long id);
}
