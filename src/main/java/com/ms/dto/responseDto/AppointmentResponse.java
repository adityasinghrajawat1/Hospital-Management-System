package com.ms.dto.responseDto;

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
public class AppointmentResponse {

    private String id;
    private LocalDate appointmentDate;
    private String appointmentTime;
    private String status;
    private String purpose;
    private Boolean active;
    private PatientAppointmentResponse patient;
    private DoctorAppointmentResponse doctor;
}
