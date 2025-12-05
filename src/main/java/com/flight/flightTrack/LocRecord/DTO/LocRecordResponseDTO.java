package com.flight.flightTrack.LocRecord.DTO;

import com.flight.flightTrack.LocRecord.LocRecord;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Arrays;

@Data

public class LocRecordResponseDTO {
    private Long id;
    private Long flightId;
    private LocalDateTime time;
    private List<Double> location;


    public LocRecordResponseDTO(LocRecord locRecord) {
        this.id = locRecord.getId();
        this.flightId = locRecord.getFlight().getId();
        this.time = locRecord.getTime();
        this.location = Arrays.asList(locRecord.getLocation().getLatitude(), locRecord.getLocation().getLongitude());
    }
}
