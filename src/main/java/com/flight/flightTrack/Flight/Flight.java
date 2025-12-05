package com.flight.flightTrack.Flight;


import com.flight.flightTrack.GeoLoc.GeoLoc;
import com.flight.flightTrack.LocRecord.LocRecord;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "flight")
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(mappedBy = "flight",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
    private List<LocRecord> locRecords;

    @Column(name = "departure_time")
    private LocalDateTime departureTime;

    @Column(name = "departure_airport")
    private String departureAirport;

    @Column(name = "arrival_airport")
    private String arrivalAirport;


    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "longitude", column = @Column(name = "departure_longitude")),
            @AttributeOverride(name = "latitude", column = @Column(name = "departure_latitude"))
    })
    private GeoLoc DepartureLocation;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "longitude", column = @Column(name = "arrival_longitude")),
            @AttributeOverride(name = "latitude", column = @Column(name = "arrival_latitude"))
    })
    private GeoLoc ArrivalLocation;

}
