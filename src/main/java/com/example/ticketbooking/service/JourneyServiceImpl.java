package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Journey;
import com.example.ticketbooking.repository.JourneyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JourneyServiceImpl implements JourneyService {

    private final JourneyRepository journeyRepository;

    public JourneyServiceImpl(JourneyRepository journeyRepository){
        this.journeyRepository = journeyRepository;
    }

    @Override
    public Journey saveJourney(Journey journey){
        return journeyRepository.save(journey);
    }

    @Override
    public Optional<Journey> getJourneyById(Long id){
        return journeyRepository.findById(id);
    }

    @Override
    public List<Journey> getJourneysByRouteId(Long routeId){
        return journeyRepository.findByRouteRouteId(routeId);
    }

    @Override
    public List<Journey> getJourneysBetweenDeparture(LocalDateTime start, LocalDateTime end){
        return journeyRepository.findByDepartureTimeBetween(start, end);
    }

    @Override
    public void deleteJourneyById(Long id){
        journeyRepository.deleteById(id);
    }
}
