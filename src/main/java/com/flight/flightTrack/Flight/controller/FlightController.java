package com.flight.flightTrack.Flight.controller;

import com.flight.flightTrack.Flight.DTO.FlightRequestDTO;
import com.flight.flightTrack.Flight.DTO.FlightResponseDTO;
import com.flight.flightTrack.Flight.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flight")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @GetMapping("/getFlights")
    public ResponseEntity<List<FlightResponseDTO>> getFlights() {
        List<FlightResponseDTO> saved = flightService.getAllFlights();
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    @PostMapping("/addFlight")
    public ResponseEntity<FlightResponseDTO> addFlight(@RequestBody FlightRequestDTO flight){
        FlightResponseDTO saved = flightService.addFlight(flight);
        return ResponseEntity.status(HttpStatus.OK).body(saved);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<FlightResponseDTO> updateFlight(@RequestBody FlightRequestDTO flight, @PathVariable Long id){
        FlightResponseDTO updated = flightService.updateFlight(flight, id);
        return ResponseEntity.status(HttpStatus.OK).body(updated);
    }

    @GetMapping("/records")
    public ResponseEntity<List<FlightResponseDTO>> getFlightRecords(@RequestParam Long range) {
        List<FlightResponseDTO> flights = flightService.getFlightRecords(range);
        return new ResponseEntity<>(flights, HttpStatus.OK);
    };

    @GetMapping("/live")
    public ResponseEntity<List<FlightResponseDTO>> getFlightLive() {
        List<FlightResponseDTO> flights = flightService.getFlightRecords();
        return new ResponseEntity<>(flights, HttpStatus.OK);
    }
}
