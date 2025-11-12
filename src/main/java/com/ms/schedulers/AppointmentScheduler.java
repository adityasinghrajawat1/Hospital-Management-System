package com.ms.schedulers;

import com.ms.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AppointmentScheduler
{
    @Autowired
    private AppointmentService appointmentService;

    @Scheduled(cron = "0 55 23 * * ?")
    public void completeTodayAppointments()
    {
        appointmentService.markTodayAppointmentsCompleted();
    }
}
