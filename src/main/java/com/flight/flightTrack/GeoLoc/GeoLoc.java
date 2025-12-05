package com.flight.flightTrack.GeoLoc;


import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class GeoLoc {

    private Double latitude;
    private Double longitude;

    public GeoLoc(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

}
