package com.flight.flightTrack.LocRecord;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.flight.flightTrack.Flight.Flight;
import com.flight.flightTrack.GeoLoc.GeoLoc;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "locrecords")
public class LocRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;


    @ManyToOne(fetch = FetchType.EAGER,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.DETACH})
    @JoinColumn(name = "flight_id")
    @JsonIgnore
    private Flight flight;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "longitude", column = @Column(name = "loc_longitude")),
            @AttributeOverride(name = "latitude", column = @Column(name = "loc_latitude"))
    })
    private GeoLoc location;

    private LocalDateTime time;
}
