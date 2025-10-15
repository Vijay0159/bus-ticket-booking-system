package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Route;

import java.util.List;
import java.util.Optional;

public interface RouteService {
    Route saveRoute(Route route);
    Optional<Route> getRouteById(Long id);
    List<Route> getAllRoutes();
    void deleteRouteById(Long id);
}
