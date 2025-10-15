package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Driver;
import com.example.ticketbooking.repository.DriverRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;

    public DriverServiceImpl(DriverRepository driverRepository){
        this.driverRepository = driverRepository;
    }

    @Override
    public Driver saveDriver(Driver driver){
        return driverRepository.save(driver);
    }

    @Override
    public Optional<Driver> getDriverById(Long id){
        return driverRepository.findById(id);
    }

    @Override
    public Optional<Driver> getDriverByLicenseNumber(String licenseNumber){
        return driverRepository.findByLicenseNumber(licenseNumber);
    }

    @Override
    public List<Driver> getAllDrivers(){
        return driverRepository.findAll();
    }

    @Override
    public void deleteDriverById(Long id){
        driverRepository.deleteById(id);
    }
}
