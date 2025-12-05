package com.flight.flightTrack.Flight.DTO;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FlightRequestDTO {

    private String departureAirport;
    private String arrivalAirport;
    private LocalDateTime departureTime;
    private List<Double> departureLocation;
    private List<Double> arrivalLocation;
}
