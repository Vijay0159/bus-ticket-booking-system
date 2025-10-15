package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.RouteStop;
import com.example.ticketbooking.repository.RouteStopRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RouteStopServiceImpl implements RouteStopService {

    private final RouteStopRepository routeStopRepository;

    public RouteStopServiceImpl(RouteStopRepository routeStopRepository){
        this.routeStopRepository = routeStopRepository;
    }

    @Override
    public RouteStop saveRouteStop(RouteStop routeStop){
        return routeStopRepository.save(routeStop);
    }

    @Override
    public Optional<RouteStop> getRouteStopById(Long id){
        return routeStopRepository.findById(id);
    }

    @Override
    public List<RouteStop> getRouteStopsByRouteId(Long routeId){
        return routeStopRepository.findByRouteRouteId(routeId);
    }

    @Override
    public void deleteRouteStopById(Long id){
        routeStopRepository.deleteById(id);
    }
}
