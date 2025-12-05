package com.flight.flightTrack.Flight.DTO;

import com.flight.flightTrack.Flight.Flight;
import com.flight.flightTrack.LocRecord.DTO.LocRecordResponseDTO;
import com.flight.flightTrack.LocRecord.LocRecord;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

@Data
public class FlightResponseDTO {

    private Long id;
    private String departureAirport;
    private String arrivalAirport;
    private LocalDateTime departureTime;
    private List<Double> departureLocation;
    private List<Double> arrivalLocation;
    private List<LocRecordResponseDTO> history;
    private List<Double> location;

    public FlightResponseDTO(Flight flight) {
        this.id = flight.getId();
        this.departureAirport = flight.getDepartureAirport();
        this.arrivalAirport = flight.getArrivalAirport();
        this.departureTime = flight.getDepartureTime();
        this.departureLocation = Arrays.asList(flight.getDepartureLocation().getLatitude(),flight.getDepartureLocation().getLongitude());
        this.arrivalLocation = Arrays.asList(flight.getArrivalLocation().getLatitude(),flight.getArrivalLocation().getLongitude());
    }

    public FlightResponseDTO(Flight flight, List<LocRecord> locRecords) {
        this.id = flight.getId();
        this.departureAirport = flight.getDepartureAirport();
        this.arrivalAirport = flight.getArrivalAirport();
        this.departureTime = flight.getDepartureTime();
        this.departureLocation = Arrays.asList(flight.getDepartureLocation().getLatitude(),flight.getDepartureLocation().getLongitude());
        this.arrivalLocation = Arrays.asList(flight.getArrivalLocation().getLatitude(),flight.getArrivalLocation().getLongitude());
        this.history = locRecords.stream().map(LocRecordResponseDTO::new).collect(Collectors.toList());
    }

    public FlightResponseDTO(Flight flight, LocRecord locRecord) {
        this.id = flight.getId();
        this.departureAirport = flight.getDepartureAirport();
        this.arrivalAirport = flight.getArrivalAirport();
        this.departureTime = flight.getDepartureTime();
        this.departureLocation = Arrays.asList(flight.getDepartureLocation().getLatitude(),flight.getDepartureLocation().getLongitude());
        this.arrivalLocation = Arrays.asList(flight.getArrivalLocation().getLatitude(),flight.getArrivalLocation().getLongitude());
        this.location = Arrays.asList(locRecord.getLocation().getLatitude(),locRecord.getLocation().getLongitude());
    }

}
