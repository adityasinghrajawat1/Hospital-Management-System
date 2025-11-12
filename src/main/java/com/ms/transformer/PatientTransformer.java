package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.dto.responseDto.PatientAppointmentResponse;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.entity.Patient;
import com.ms.enums.BloodGroup;
import com.ms.enums.Gender;
import com.ms.enums.InsuranceProvider;
import com.ms.utils.AgeCalculator;
import com.ms.utils.IdGenerator;

import java.util.List;

public class PatientTransformer
{
    public static Patient patientRequestToPatient(PatientRequest request)
    {
        Gender gender = Gender.fromString(request.getGender());
        BloodGroup bg = BloodGroup.fromString(request.getBloodGroup());
        Integer age = AgeCalculator.calculateAge(request.getDob());

        Patient patient = Patient.builder()
                .id(IdGenerator.generateId())
                .name(request.getName())
                .dob(request.getDob())
                .gender(gender.getValue())
                .age(age)
                .contact(request.getContact())
                .email(request.getEmail())
                .address(request.getAddress())
                .bloodGroup(bg.getValue())
                .bodyWeight(request.getBodyWeight())
                .height(request.getHeight())
                .image(request.getImage())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .build();
        return patient;
    }

    public static PatientResponse patientToPatientResponse(Patient patient)
    {
        PatientResponse patientResponse = PatientResponse.builder()
                .id(patient.getId())
                .name(patient.getName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .age(patient.getAge())
                .contact(patient.getContact())
                .email(patient.getEmail())
                .address(patient.getAddress())
                .bloodGroup(patient.getBloodGroup())
                .bodyWeight(patient.getBodyWeight())
                .height(patient.getHeight())
                .image(patient.getImage())
                .active(patient.getIsActive())
                .build();
        return patientResponse;
    }

    public static PatientAppointmentResponse patientToPatientAppointmentResponse(Patient patient)
    {
            PatientAppointmentResponse response = PatientAppointmentResponse.builder()
                    .name(patient.getName())
                    .gender(patient.getGender())
                    .email(patient.getEmail())
                    .contact(patient.getContact())
                    .age(patient.getAge())
                    .bloodGroup(patient.getBloodGroup())
                    .bodyWeight(patient.getBodyWeight())
                    .height(patient.getHeight())
                    .image(patient.getImage())
                    .build();
            return response;
    }

    public static PatientDetails patientToPatientDetails(Patient patient)
    {
        List<AppointmentResponse> appointmentResponses = patient.getAppointments().stream()
                .map(AppointmentTransformer::appointmentToAppointmentResponse)
                .toList();

        appointmentResponses.stream().peek(response -> response.setPatient(null)).toList();

        PatientDetails details = PatientDetails.builder()
                .id(patient.getId())
                .name(patient.getName())
                .gender(patient.getGender())
                .age(patient.getAge())
                .contact(patient.getContact())
                .email(patient.getEmail())
                .address(patient.getAddress())
                .bodyWeight(patient.getBodyWeight())
                .bloodGroup(patient.getBloodGroup())
                .height(patient.getHeight())
                .image(patient.getImage())
                .active(patient.getIsActive())
                .appointments(appointmentResponses)
                .build();
        return details;
    }
}
