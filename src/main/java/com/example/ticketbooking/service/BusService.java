package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Bus;

import java.util.List;
import java.util.Optional;

public interface BusService {
    Bus saveBus(Bus bus);
    Optional<Bus> getBusById(Long id);
    Optional<Bus> getBusByBusNumber(String busNumber);
    List<Bus> getAllBuses();
    void deleteBusById(Long id);
}
