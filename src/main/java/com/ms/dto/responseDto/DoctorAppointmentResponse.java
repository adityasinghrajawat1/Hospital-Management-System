package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorAppointmentResponse
{
    private String name;
    private String email;
    private Integer age;
    private Double experience;
    private Integer consultancyFee;
    private DoctorDepartmentResponse department;
}
