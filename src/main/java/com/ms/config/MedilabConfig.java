package com.ms.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MedilabConfig
{
    @Value("${doctor.timeslot.default-buffer-time}")
    private Integer defaultBufferTime;

    public Integer getDefaultBufferTime()
    {
        return defaultBufferTime;
    }
}
