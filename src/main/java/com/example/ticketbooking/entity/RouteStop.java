package com.example.ticketbooking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;

@Entity
@Table(name = "route_stops")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeStopId;

    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Route route;

    @Column(nullable = false, length = 100)
    private String stopName;

    @Column(nullable = false)
    private Integer stopSequence;

    @Column
    private LocalTime arrivalTime;

    @Column
    private LocalTime departureTime;

    @Column
    private Float distanceFromStart;

}
