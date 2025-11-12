package com.ms.service;

import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.entity.TimeSlotInfo;

import java.time.LocalDate;
import java.util.List;

public interface TimeSlotInfoService
{
    TimeSlotInfo create(String doctorId, TimeSlotInfoRequest request);

    List<TimeSlotInfo> getAll();


    List<TimeSlotInfo> timeSlotsOfDoctor(String doctorId);

    TimeSlotInfo getById(String id);

    TimeSlotInfo update(String id, TimeSlotInfoRequest request);

    TimeSlotInfo timeSlotInfoStatus(String id);

    String delete(String id);

    List<TimeSlotInfo> getAllDoctorTimeSlotByDate(String doctorId,LocalDate date);


}
