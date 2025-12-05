package com.flight.flightTrack.LocRecord.controller;

import com.flight.flightTrack.LocRecord.DTO.LocRecordRequestDTO;
import com.flight.flightTrack.LocRecord.DTO.LocRecordResponseDTO;
import com.flight.flightTrack.LocRecord.service.LocRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class LocRecordController {

    private final LocRecordService locRecordService;


    @GetMapping("/all")
    public ResponseEntity<List<LocRecordResponseDTO>> getAllLocRecords() {
        List<LocRecordResponseDTO> locRecords = locRecordService.getAllLocRecords();
        return new ResponseEntity<>(locRecords, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<LocRecordResponseDTO> addLocRecords(@RequestBody LocRecordRequestDTO dto){
        LocRecordResponseDTO saved = locRecordService.addLocRecords(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/addAll")
    public ResponseEntity<List<LocRecordResponseDTO>> addAllLocRecords(@RequestBody List<LocRecordRequestDTO> dtos){

        List<LocRecordResponseDTO> saved = locRecordService.addAllLocRecords(dtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<LocRecordResponseDTO> updateLocRecords(@PathVariable Long id, @RequestBody LocRecordRequestDTO dto){
        LocRecordResponseDTO saved = locRecordService.updateLocRecord(id,dto);
        return ResponseEntity.status(HttpStatus.OK).body(saved);
    }
}
