package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientDetails
{
    private String id;
    private String name;
    private String gender;
    private Integer age;
    private String contact;
    private String email;
    private String address;
    private String bloodGroup;
    private Double bodyWeight;
    private Integer height;
    private String image;
    private Boolean active;
    private List<AppointmentResponse> appointments;
}
