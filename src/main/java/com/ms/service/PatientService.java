package com.ms.service;

import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.entity.Patient;

import java.util.List;

public interface PatientService {

    PatientResponse add(PatientRequest patientRequest);
    List<PatientDetails> getAll();
    PatientResponse findById(String id);
    PatientResponse update(String id, PatientRequest patientRequest);
    PatientResponse patientActiveInactive(String id);
    String delete(String id);

    Patient getById(String id);
}
