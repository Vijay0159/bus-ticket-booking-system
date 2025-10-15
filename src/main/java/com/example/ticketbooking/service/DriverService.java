package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverService {
    Driver saveDriver(Driver driver);
    Optional<Driver> getDriverById(Long id);
    Optional<Driver> getDriverByLicenseNumber(String licenseNumber);
    List<Driver> getAllDrivers();
    void deleteDriverById(Long id);
}
