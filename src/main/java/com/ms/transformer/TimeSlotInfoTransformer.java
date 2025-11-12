package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.dto.responseDto.DoctorSlotResponse;
import com.ms.dto.responseDto.TimeSlotInfoResponse;
import com.ms.entity.DoctorSlots;
import com.ms.entity.TimeSlotInfo;
import com.ms.utils.IdGenerator;

import java.util.List;

public class TimeSlotInfoTransformer
{
    public static TimeSlotInfo tsiRequestToTimeSlotInfo(TimeSlotInfoRequest request)
    {
        TimeSlotInfo timeSlotInfo = TimeSlotInfo.builder()
                .id(IdGenerator.generateId())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .perSlotTime(request.getPerSlotTime())
                .bufferTime(request.getBufferTime())
                .build();
        return timeSlotInfo;
    }

    public static TimeSlotInfoResponse tsiToTimeSlotInfoResponse(TimeSlotInfo info)
    {
        List<DoctorSlotResponse> doctorSlotResponses = info.getSlots().stream()
                                            .map(DoctorSlotTransformer::doctorSlotsToDoctorSlotResponse)
                                            .toList();
        TimeSlotInfoResponse response = TimeSlotInfoResponse.builder()
                .id(info.getId())
                .date(info.getDate())
                .startTime(info.getStartTime())
                .endTime(info.getEndTime())
                .perSlotTime(info.getPerSlotTime())
                .bufferTime(info.getBufferTime())
                .totalSlots(info.getTotalSlots())
                .active(info.getIsActive())
                .slots(doctorSlotResponses)
                .build();
        return response;
    }
}
