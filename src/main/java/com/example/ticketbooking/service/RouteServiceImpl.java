package com.example.ticketbooking.service;

import com.example.ticketbooking.entity.Route;
import com.example.ticketbooking.repository.RouteRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;

    public RouteServiceImpl(RouteRepository routeRepository){
        this.routeRepository = routeRepository;
    }

    @Override
    public Route saveRoute(Route route){
        return routeRepository.save(route);
    }

    @Override
    public Optional<Route> getRouteById(Long id){
        return routeRepository.findById(id);
    }

    @Override
    public List<Route> getAllRoutes(){
        return routeRepository.findAll();
    }

    @Override
    public void deleteRouteById(Long id){
        routeRepository.deleteById(id);
    }
}
