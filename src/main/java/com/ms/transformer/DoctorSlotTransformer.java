package com.ms.transformer;

import com.ms.dto.responseDto.DoctorSlotResponse;
import com.ms.entity.DoctorSlots;

public class DoctorSlotTransformer
{
    public static DoctorSlotResponse doctorSlotsToDoctorSlotResponse(DoctorSlots doctorSlots)
    {
        DoctorSlotResponse response = DoctorSlotResponse.builder()
                .beginTime(doctorSlots.getBeginTime())
                .endTime(doctorSlots.getEndTime())
                .build();
        return response;
    }
}
