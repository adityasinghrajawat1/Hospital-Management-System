package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSlotInfoResponse
{
    private String id;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer perSlotTime;
    private Integer bufferTime;
    private Integer totalSlots;
    private Boolean active;
    private List<DoctorSlotResponse> slots;
}
