package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Journey;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface JourneyService {
    Journey saveJourney(Journey journey);
    Optional<Journey> getJourneyById(Long id);
    List<Journey> getJourneysByRouteId(Long routeId);
    List<Journey> getJourneysBetweenDeparture(LocalDateTime start, LocalDateTime end);
    void deleteJourneyById(Long id);
}
