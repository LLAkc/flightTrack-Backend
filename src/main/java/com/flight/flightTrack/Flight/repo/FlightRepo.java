package com.flight.flightTrack.Flight.repo;


import com.flight.flightTrack.Flight.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepo extends JpaRepository<Flight, Long> {


}
