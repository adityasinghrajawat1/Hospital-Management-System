package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDetails
{
    private String id;
    private String name;
    private String designation;
    private String email;
    private String contact;
    private String description;
    private Integer age;
    private Double experience;
    private Integer consultancyFee;
    private String twitter;
    private String facebook;
    private String instagram;
    private String linkedIn;
    private String image;
    private Boolean active;
    private DoctorDepartmentResponse department;
    private List<AppointmentResponse> appointments;
}
