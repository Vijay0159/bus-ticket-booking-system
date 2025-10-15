package com.example.ticketbooking.repository;

import com.example.ticketbooking.entity.Journey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface JourneyRepository extends JpaRepository<Journey, Long> {

    List<Journey> findByRouteRouteId(Long routeId);

    List<Journey> findByDepartureTimeBetween(LocalDateTime start, LocalDateTime end);
}
