package com.ms.service;

import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.entity.Appointment;

import java.util.List;

public interface AppointmentService
{
    AppointmentResponse add(String patientId, String deptId,String doctorId, String slotId,AppointmentRequest request);

    List<AppointmentResponse> getAll();

    AppointmentResponse findById(String id);

    String delete(String id);

    AppointmentResponse appointmentActiveInactive(String id);

    void setAptStatus(Appointment appointment, String status);

    void markTodayAppointmentsCompleted();
}
