package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.RouteStop;
import com.example.ticketbooking.service.RouteStopService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/route-stops")
public class RouteStopController {

    private final RouteStopService routeStopService;

    public RouteStopController(RouteStopService routeStopService){
        this.routeStopService = routeStopService;
    }

    @Operation(summary = "Create a new Route Stop")
    @PostMapping
    public ResponseEntity<RouteStop> createRouteStop(@RequestBody RouteStop routeStop){
        RouteStop savedStop = routeStopService.saveRouteStop(routeStop);
        return ResponseEntity.ok(savedStop);
    }

    @Operation(summary = "Get Route Stop by ID")
    @GetMapping("/{id}")
    public ResponseEntity<RouteStop> getRouteStopById(@PathVariable Long id){
        Optional<RouteStop> stop = routeStopService.getRouteStopById(id);
        return stop.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get Route Stops by Route ID")
    @GetMapping("/by-route/{routeId}")
    public List<RouteStop> getStopsByRouteId(@PathVariable Long routeId){
        return routeStopService.getRouteStopsByRouteId(routeId);
    }

    @Operation(summary = "Delete Route Stop by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRouteStop(@PathVariable Long id){
        routeStopService.deleteRouteStopById(id);
        return ResponseEntity.noContent().build();
    }
}
