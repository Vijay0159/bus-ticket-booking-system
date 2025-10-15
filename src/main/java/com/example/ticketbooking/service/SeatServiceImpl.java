package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Seat;
import com.example.ticketbooking.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;

    public SeatServiceImpl(SeatRepository seatRepository){
        this.seatRepository = seatRepository;
    }

    @Override
    public Seat saveSeat(Seat seat){
        return seatRepository.save(seat);
    }

    @Override
    public Optional<Seat> getSeatById(Long id){
        return seatRepository.findById(id);
    }

    @Override
    public List<Seat> getSeatsByBusId(Long busId){
        return seatRepository.findByBusBusId(busId);
    }

    @Override
    public Optional<Seat> getSeatByBusIdAndSeatNumber(Long busId, String seatNumber){
        return Optional.ofNullable(seatRepository.findByBusBusIdAndSeatNumber(busId, seatNumber));
    }

    @Override
    public void deleteSeatById(Long id){
        seatRepository.deleteById(id);
    }
}
