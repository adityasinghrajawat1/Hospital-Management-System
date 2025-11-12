package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.entity.Patient;
import com.ms.enums.BloodGroup;
import com.ms.enums.Gender;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.PatientRepository;
import com.ms.service.PatientService;
import com.ms.transformer.PatientTransformer;
import com.ms.utils.AgeCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientServiceImpl implements PatientService
{
    @Autowired
    private PatientRepository patientRepository;


    @Override
    public PatientResponse add(PatientRequest patientRequest)
    {

        patientRequest.validate();

        if (patientRepository.existsByEmailAndContact(patientRequest.getEmail(),patientRequest.getContact()))
            throw AlreadyPresentException.getExceptionWithDesc(Message.PATIENT);

        Patient patient = PatientTransformer.patientRequestToPatient(patientRequest);
        patientRepository.save(patient);

        return PatientTransformer.patientToPatientResponse(patient);
    }

    @Override
    public List<PatientDetails> getAll() {
        List<Patient> patients = patientRepository.findAll();
        if(patients.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.PATIENT);

        List<PatientDetails> responses = patients.stream()
                                          .map(PatientTransformer::patientToPatientDetails)
                                          .toList();
        return responses;
    }

    @Override
    public PatientResponse findById(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.PATIENT));
        return PatientTransformer.patientToPatientResponse(patient);
    }

    @Override
    public PatientResponse update(String id, PatientRequest patientRequest)
    {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.PATIENT));

        patientRequest.validate();

        Gender gender = Gender.fromString(patientRequest.getGender());
        BloodGroup bg = BloodGroup.fromString(patientRequest.getBloodGroup());
        Integer age = AgeCalculator.calculateAge(patientRequest.getDob());

        patient.setName(patientRequest.getName());
        patient.setDob(patientRequest.getDob());
        patient.setGender(gender.getValue());
        patient.setAge(age);
        patient.setContact(patientRequest.getContact());
        patient.setEmail(patientRequest.getEmail());
        patient.setAddress(patientRequest.getAddress());
        patient.setBodyWeight(patientRequest.getBodyWeight());
        patient.setBloodGroup(bg.getValue());
        patient.setHeight(patientRequest.getHeight());
        patient.setImage(patientRequest.getImage());
        Patient updatedPatient = patientRepository.save(patient);
        return PatientTransformer.patientToPatientResponse(updatedPatient);
    }

    @Override
    public PatientResponse patientActiveInactive(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.PATIENT));

        patient.setIsActive(patient.getIsActive()?Message.FALSE:Message.TRUE);
        patientRepository.save(patient);
        return PatientTransformer.patientToPatientResponse(patient);
    }

    @Override
    public String delete(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.PATIENT));
        patientRepository.delete(patient);
        return Message.PATIENT+Message.TAB+Message.DELETED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
    }

    @Override
    public Patient getById(String id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.PATIENT));

        return patient;
    }
}
