package com.ms.schedulers;

import com.ms.service.AppointmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AppointmentSchedulerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentScheduler appointmentScheduler;

    @Test
    void testCompleteTodayAppointments() {
        appointmentScheduler.completeTodayAppointments();

        verify(appointmentService, times(1))
                .markTodayAppointmentsCompleted();
    }
}
