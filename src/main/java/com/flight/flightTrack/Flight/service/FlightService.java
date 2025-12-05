package com.flight.flightTrack.Flight.service;

import com.flight.flightTrack.Flight.DTO.FlightRequestDTO;
import com.flight.flightTrack.Flight.DTO.FlightResponseDTO;
import com.flight.flightTrack.Flight.Flight;
import com.flight.flightTrack.Flight.repo.FlightRepo;
import com.flight.flightTrack.GeoLoc.GeoLoc;
import com.flight.flightTrack.LocRecord.LocRecord;
import com.flight.flightTrack.LocRecord.repo.LocRecordRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlightService {

    private final FlightRepo flightRepo;
    private final LocRecordRepo locRecordRepo;

    public List<FlightResponseDTO> getAllFlights() {
        List<Flight> flights = flightRepo.findAll();
        return flights.stream().map(FlightResponseDTO::new).toList();
    }

    public FlightResponseDTO addFlight(FlightRequestDTO dto) {
        Flight flight = RequestToFlight(dto,new Flight());
        return new FlightResponseDTO(flightRepo.save(flight));
    }

    public FlightResponseDTO updateFlight(FlightRequestDTO dto,Long id) {
        Flight flight = flightRepo.findById(id).orElseThrow(RuntimeException::new);
        RequestToFlight(dto,flight);
        return new FlightResponseDTO(flightRepo.save(flight));
    }

    private Flight RequestToFlight(FlightRequestDTO dto,Flight flight) {

        flight.setDepartureAirport(dto.getDepartureAirport());
        flight.setArrivalAirport(dto.getArrivalAirport());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setDepartureLocation(new GeoLoc(dto.getDepartureLocation().get(0), dto.getDepartureLocation().get(1)));
        flight.setArrivalLocation(new GeoLoc(dto.getArrivalLocation().get(0), dto.getArrivalLocation().get(1)));
        return flight;
    }


    public List<FlightResponseDTO> getFlightRecords(Long range) {
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(range);
        List<LocRecord> locRecords = locRecordRepo.findRecentRecords(threshold);

        Map<Flight, List<LocRecord>> groupedByFlight = locRecords.stream().collect(Collectors.groupingBy(LocRecord::getFlight));

        return groupedByFlight.entrySet().stream()
                .map(e -> new FlightResponseDTO(e.getKey(), e.getValue()))
                .toList();

    }

    public List<FlightResponseDTO> getFlightRecords() {
        LocalDateTime threshold = LocalDateTime.now().minusMinutes(60);
        List<LocRecord> latestRecords  = locRecordRepo.findLatestRecordsByFlight(threshold);


        return latestRecords.stream()
                .map(r -> new FlightResponseDTO(r.getFlight(), r))
                .toList();

    }
}
