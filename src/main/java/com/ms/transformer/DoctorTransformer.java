package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.*;
import com.ms.entity.Doctor;
import com.ms.enums.DepartmentName;
import com.ms.enums.Specialization;
import com.ms.utils.IdGenerator;

import javax.print.Doc;
import java.util.List;

public class DoctorTransformer
{
    public static Doctor doctorRequestToDoctor(DoctorRequest request)
    {
        Doctor doctor = Doctor.builder()
                .name(request.getName())
                .designation(request.getDesignation())
                .email(request.getEmail())
                .contact(request.getContact())
                .description(request.getDescription())
                .age(request.getAge())
                .experience(request.getExperience())
                .consultancyFee(request.getConsultancyFee())
                .twitter(request.getTwitter())
                .facebook(request.getFacebook())
                .instagram(request.getInstagram())
                .linkedIn(request.getLinkedIn())
                .image(request.getImage())
                .id(IdGenerator.generateId())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .build();
        return doctor;
    }

    public static DoctorResponse doctorToDoctorResponse(Doctor doctor)
    {
        DoctorResponse response = DoctorResponse.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .designation(doctor.getDesignation())
                .email(doctor.getEmail())
                .contact(doctor.getContact())
                .description(doctor.getDescription())
                .age(doctor.getAge())
                .experience(doctor.getExperience())
                .consultancyFee(doctor.getConsultancyFee())
                .twitter(doctor.getTwitter())
                .facebook(doctor.getFacebook())
                .instagram(doctor.getInstagram())
                .linkedIn(doctor.getLinkedIn())
                .image(doctor.getImage())
                .active(doctor.getIsActive())
                .age(doctor.getAge())
                .department(DoctorTransformer.doctorToDoctorDepartmentResponse(doctor))
                .build();
        return response;
    }

    public static DoctorAppointmentResponse doctorToDoctorAppointmentResponse(Doctor doctor)
    {
        DoctorAppointmentResponse response = DoctorAppointmentResponse.builder()
                .name(doctor.getName())
                .email(doctor.getEmail())
                .age(doctor.getAge())
                .experience(doctor.getExperience())
                .consultancyFee(doctor.getConsultancyFee())
                .department(DoctorTransformer.doctorToDoctorDepartmentResponse(doctor))
                .build();
        return response;
    }

    public static DoctorDetails doctorToDoctorDetails(Doctor doctor)
    {
        List<AppointmentResponse> appointmentResponses = doctor.getAppointments().stream()
                                .map(AppointmentTransformer::appointmentToAppointmentResponse)
                                .toList();

        appointmentResponses.stream().peek(response -> response.setDoctor(null)).toList();

        DoctorDetails details = DoctorDetails.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .designation(doctor.getDesignation())
                .email(doctor.getEmail())
                .contact(doctor.getContact())
                .description(doctor.getDescription())
                .age(doctor.getAge())
                .experience(doctor.getExperience())
                .consultancyFee(doctor.getConsultancyFee())
                .twitter(doctor.getTwitter())
                .facebook(doctor.getFacebook())
                .instagram(doctor.getInstagram())
                .linkedIn(doctor.getLinkedIn())
                .image(doctor.getImage())
                .active(doctor.getIsActive())
                .department(DoctorTransformer.doctorToDoctorDepartmentResponse(doctor))
                .appointments(appointmentResponses)
                .build();
        return details;
    }

    private static DoctorDepartmentResponse doctorToDoctorDepartmentResponse(Doctor doctor)
    {
        DoctorDepartmentResponse response = DoctorDepartmentResponse.builder()
                .name(doctor.getDepartment().getName())
                .build();
        return response;
    }
}
