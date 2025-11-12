package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.entity.Appointment;
import com.ms.enums.Status;
import com.ms.utils.IdGenerator;

import java.time.LocalTime;

public class AppointmentTransformer
{
    public static Appointment appointmentRequestToAppointment(AppointmentRequest request)
    {
        Status status = Status.SCHEDULED;
        Appointment appointment = Appointment.builder()
                .id(IdGenerator.generateId())
                .appointmentDate(request.getAppointmentDate())
                .status(status.getValue())
                .purpose(request.getPurpose())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .build();
        return appointment;
    }

    public static AppointmentResponse appointmentToAppointmentResponse(Appointment appointment)
    {

        LocalTime startTime = appointment.getDoctorSlot().getBeginTime();
        LocalTime endTime = appointment.getDoctorSlot().getEndTime();

        AppointmentResponse response = AppointmentResponse.builder()
                .id(appointment.getId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(startTime+" - "+endTime)
                .status(appointment.getStatus())
                .purpose(appointment.getPurpose())
                .active(appointment.getIsActive())
                .patient(PatientTransformer.patientToPatientAppointmentResponse(appointment.getPatient()))
                .doctor(DoctorTransformer.doctorToDoctorAppointmentResponse(appointment.getDoctor()))
                .build();
        return response;
    }

}
