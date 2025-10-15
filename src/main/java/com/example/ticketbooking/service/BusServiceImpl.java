package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Bus;
import com.example.ticketbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BusServiceImpl implements BusService {

    private final BusRepository busRepository;

    public BusServiceImpl(BusRepository busRepository){
        this.busRepository = busRepository;
    }

    @Override
    public Bus saveBus(Bus bus){
        return busRepository.save(bus);
    }

    @Override
    public Optional<Bus> getBusById(Long id){
        return busRepository.findById(id);
    }

    @Override
    public Optional<Bus> getBusByBusNumber(String busNumber){
        return busRepository.findByBusNumber(busNumber);
    }

    @Override
    public List<Bus> getAllBuses(){
        return busRepository.findAll();
    }

    @Override
    public void deleteBusById(Long id){
        busRepository.deleteById(id);
    }
}
