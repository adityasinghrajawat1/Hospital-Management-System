package com.ms.dto.responseDto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse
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
}
