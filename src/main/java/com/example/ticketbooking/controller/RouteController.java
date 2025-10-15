package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Route;
import com.example.ticketbooking.service.RouteService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;

    public RouteController(RouteService routeService){
        this.routeService = routeService;
    }

    @Operation(summary = "Create a new Route")
    @PostMapping
    public ResponseEntity<Route> createRoute(@RequestBody Route route){
        Route savedRoute = routeService.saveRoute(route);
        return ResponseEntity.ok(savedRoute);
    }

    @Operation(summary = "Get Route by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Route> getRouteById(@PathVariable Long id){
        Optional<Route> route = routeService.getRouteById(id);
        return route.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all Routes")
    @GetMapping
    public List<Route> getAllRoutes(){
        return routeService.getAllRoutes();
    }

    @Operation(summary = "Delete Route by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id){
        routeService.deleteRouteById(id);
        return ResponseEntity.noContent().build();
    }
}
