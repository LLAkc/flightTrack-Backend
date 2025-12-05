package com.flight.flightTrack.LocRecord.DTO;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LocRecordRequestDTO {

    private Long flightId;
    private LocalDateTime time;
    private List<Double> location;

}
