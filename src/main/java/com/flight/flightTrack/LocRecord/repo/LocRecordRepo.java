package com.flight.flightTrack.LocRecord.repo;

import com.flight.flightTrack.LocRecord.LocRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LocRecordRepo extends JpaRepository<LocRecord, Long> {

    @Query("""
        SELECT r 
        FROM LocRecord r 
        JOIN FETCH r.flight f
        WHERE r.time > :threshold
        ORDER BY r.time DESC
    """)
    List<LocRecord> findRecentRecords(@Param("threshold")LocalDateTime threshold);

    @Query("""
        SELECT r
        FROM LocRecord r
        JOIN FETCH r.flight f
        WHERE r.time > :threshold
        AND r.time = (
            SELECT MAX(r2.time)
            FROM LocRecord r2
            WHERE r2.flight.id = f.id
            AND r2.time > :threshold
)
    """)
    List<LocRecord> findLatestRecordsByFlight(@Param("threshold") LocalDateTime threshold);

}
