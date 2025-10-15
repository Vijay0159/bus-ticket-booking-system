package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.RouteStop;

import java.util.List;
import java.util.Optional;

public interface RouteStopService {
    RouteStop saveRouteStop(RouteStop routeStop);
    Optional<RouteStop> getRouteStopById(Long id);
    List<RouteStop> getRouteStopsByRouteId(Long routeId);
    void deleteRouteStopById(Long id);
}
