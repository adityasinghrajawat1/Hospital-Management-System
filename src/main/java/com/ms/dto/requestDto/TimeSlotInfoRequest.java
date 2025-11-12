package com.ms.dto.requestDto;

import com.ms.exception.RequestFailedException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TimeSlotInfoRequest
{
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer perSlotTime;
    private Integer bufferTime;

    public void validate()
    {
        if ((date == null || date.isBefore(LocalDate.now())) ||
            (startTime == null || (date.isEqual(LocalDate.now()) && startTime.isBefore(LocalTime.now()))) ||
            (endTime == null || endTime.isBefore(startTime)) ||
            (perSlotTime == null || perSlotTime < 0 || perSlotTime > 60) || (bufferTime >60)
           )
            throw new  RequestFailedException();
    }
}
