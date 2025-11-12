package com.ms.service;

import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.DoctorDetails;
import com.ms.dto.responseDto.DoctorResponse;
import com.ms.entity.Doctor;

import java.util.List;

public interface DoctorService
{
    List<DoctorDetails> getAllDoctors();
    DoctorResponse save(String deptId,DoctorRequest doctorRequest);
    Doctor findById(String id);
    DoctorDetails update(String id, DoctorRequest doctorRequest);

    String delete(String id);
    DoctorResponse doctorActiveInactive(String id);

    Doctor getById(String id);

    List<Doctor> findDoctorsByDepartment(String deptId);
}
