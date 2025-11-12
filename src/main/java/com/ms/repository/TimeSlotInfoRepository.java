package com.ms.repository;

import com.ms.entity.TimeSlotInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface TimeSlotInfoRepository extends JpaRepository<TimeSlotInfo,String>
{
    @Query("""
    SELECT COUNT(t) > 0
    FROM TimeSlotInfo t
    WHERE t.doctor.id = :doctorId
      AND t.date = :date
      AND (
             t.startTime < :endTime
         AND t.endTime > :startTime
      )
    """)
    boolean existsOverlappingSlot(
            @Param("doctorId") String doctorId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime
    );

    @Query("""
    SELECT COUNT(t) > 0 
    FROM TimeSlotInfo t
    WHERE t.doctor.id = :doctorId
      AND t.date = :date
      AND t.id <> :excludeId
      AND (
            (t.startTime < :endTime AND t.endTime > :startTime)
          )
""")
    boolean existsOverlappingSlotExcludingId(
            @Param("doctorId") String doctorId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime,
            @Param("excludeId") String excludeId
    );

    List<TimeSlotInfo> findAllByDoctorId(String doctorId);

    List<TimeSlotInfo> findAllByDoctorIdAndDate(String doctorId,LocalDate date);
}
