package com.ms.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PatientAppointmentResponse
{
    private String name;
    private String gender;
    private String contact;
    private String email;
    private Integer age;
    private String bloodGroup;
    private Double bodyWeight;
    private Integer height;
    private String image;
}
