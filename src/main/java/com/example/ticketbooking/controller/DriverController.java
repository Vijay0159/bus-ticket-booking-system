package com.example.ticketbooking.controller;

import com.example.ticketbooking.entity.Driver;
import com.example.ticketbooking.service.DriverService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService){
        this.driverService = driverService;
    }

    @Operation(summary = "Create a new Driver")
    @PostMapping
    public ResponseEntity<Driver> createDriver(@RequestBody Driver driver){
        Driver savedDriver = driverService.saveDriver(driver);
        return ResponseEntity.ok(savedDriver);
    }

    @Operation(summary = "Get Driver by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Driver> getDriverById(@PathVariable Long id){
        Optional<Driver> driver = driverService.getDriverById(id);
        return driver.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all Drivers")
    @GetMapping
    public List<Driver> getAllDrivers(){
        return driverService.getAllDrivers();
    }

    @Operation(summary = "Delete Driver by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id){
        driverService.deleteDriverById(id);
        return ResponseEntity.noContent().build();
    }
}
