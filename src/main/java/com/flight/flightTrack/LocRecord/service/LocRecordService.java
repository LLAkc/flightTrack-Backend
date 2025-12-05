package com.flight.flightTrack.LocRecord.service;

import com.flight.flightTrack.Flight.repo.FlightRepo;
import com.flight.flightTrack.GeoLoc.GeoLoc;
import com.flight.flightTrack.LocRecord.DTO.LocRecordRequestDTO;
import com.flight.flightTrack.LocRecord.DTO.LocRecordResponseDTO;
import com.flight.flightTrack.LocRecord.LocRecord;
import com.flight.flightTrack.LocRecord.repo.LocRecordRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class LocRecordService {

    private final LocRecordRepo locRecordRepo;
    private final FlightRepo flightRepo;

    public List<LocRecordResponseDTO> getAllLocRecords(){
        List<LocRecord> locRecords = locRecordRepo.findAll();
        return locRecords.stream().map(LocRecordResponseDTO::new).toList();
    };

    public LocRecordResponseDTO addLocRecords(LocRecordRequestDTO dto) {
        LocRecord locRecord = RequestToLocRecord(dto);
        locRecordRepo.save(locRecord);
        return new LocRecordResponseDTO(locRecord);
    };

    public List<LocRecordResponseDTO> addAllLocRecords(List<LocRecordRequestDTO> dtos) {
        List<LocRecord> records = dtos.stream().map(this::RequestToLocRecord).toList();
        List<LocRecord> saved = locRecordRepo.saveAll(records);
        return saved.stream().map(LocRecordResponseDTO::new).toList();
    }

    private LocRecord RequestToLocRecord(LocRecordRequestDTO dto) {
        LocRecord locRecord = new LocRecord();
        locRecord.setFlight(flightRepo.findById( dto.getFlightId()).orElseThrow(RuntimeException::new));
        locRecord.setLocation( new GeoLoc( dto.getLocation().get(0), dto.getLocation().get(1) ) );
        locRecord.setTime(dto.getTime());
        return locRecord;
    };

    public LocRecordResponseDTO updateLocRecord(Long id, LocRecordRequestDTO dto) {
        LocRecord locRecord = locRecordRepo.findById(id).orElseThrow(RuntimeException::new);
        locRecord.setFlight(flightRepo.findById(id).orElseThrow(RuntimeException::new));
        locRecord.setLocation( new GeoLoc( dto.getLocation().get(0), dto.getLocation().get(1) ) );
        locRecord.setTime(dto.getTime());
        return new LocRecordResponseDTO(locRecord);
    }

}
