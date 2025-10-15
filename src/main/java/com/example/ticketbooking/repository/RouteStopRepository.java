package com.example.ticketbooking.repository;

import com.example.ticketbooking.entity.RouteStop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RouteStopRepository extends JpaRepository<RouteStop, Long> {
    List<RouteStop> findByRouteRouteId(Long routeId);
}
