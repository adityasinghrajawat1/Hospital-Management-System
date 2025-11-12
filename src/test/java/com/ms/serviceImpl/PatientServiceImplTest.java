package com.ms.serviceImpl;

import com.ms.constants.Helper;
import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.entity.Patient;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.crossstore.ChangeSetPersister;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PatientServiceImplTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientServiceImpl patientService;

    private PatientRequest patientRequest;
    private Patient patient;

    @BeforeEach
    void setUp()
    {
        patientRequest = new PatientRequest();
        patientRequest.setName(Helper.PATIENT_NAME);
        patientRequest.setDob(Helper.PATIENT_DOB);
        patientRequest.setGender(Helper.PATIENT_GENDER);
        patientRequest.setContact(Helper.PATIENT_CONTACT);
        patientRequest.setEmail(Helper.PATIENT_EMAIL);
        patientRequest.setAddress(Helper.PATIENT_ADDRESS);
        patientRequest.setBloodGroup(Helper.PATIENT_BLOOD_GROUP);
        patientRequest.setBodyWeight(Helper.PATIENT_BODY_WEIGHT);
        patientRequest.setHeight(Helper.PATIENT_HEIGHT);
        patientRequest.setImage(Helper.PATIENT_IMAGE);

        patient = new Patient();
        patient.setId(Helper.PATIENT_ID);
        patient.setIsActive(true);
        patient.setName(Helper.PATIENT_NAME);
        patient.setDob(Helper.PATIENT_DOB);
        patient.setGender(Helper.PATIENT_GENDER);
        patient.setContact(Helper.PATIENT_CONTACT);
        patient.setEmail(Helper.PATIENT_EMAIL);
        patient.setAddress(Helper.PATIENT_ADDRESS);
        patient.setBloodGroup(Helper.PATIENT_BLOOD_GROUP);
        patient.setBodyWeight(Helper.PATIENT_BODY_WEIGHT);
        patient.setHeight(Helper.PATIENT_HEIGHT);
        patient.setImage(Helper.PATIENT_IMAGE);
        patient.setAppointments(List.of());

    }

    @Test
    void testAdd_success()
    {
        when(patientRepository.existsByEmailAndContact(Helper.PATIENT_EMAIL,Helper.PATIENT_CONTACT)).thenReturn(false);

        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        PatientResponse response = patientService.add(patientRequest);

        assertEquals(Helper.PATIENT_NAME,response.getName());
        verify(patientRepository,times(1)).save(any(Patient.class));
    }

    @Test
    void testAdd_AlreadyPresent()
    {
        when(patientRepository.existsByEmailAndContact(anyString(),anyString())).thenReturn(true);

        assertThrows(AlreadyPresentException.class,() -> patientService.add(patientRequest));
        verify(patientRepository,never()).save(any(Patient.class));
    }

    @Test
    void testGetAll_success()
    {
        when(patientRepository.findAll()).thenReturn(List.of(patient));

        List<PatientDetails> result = patientService.getAll();

        assertEquals(1,result.size());
        assertEquals(Helper.PATIENT_NAME, result.get(0).getName());
    }

    @Test
    void testGetAll_NotFound()
    {
        when(patientRepository.findAll()).thenReturn(Collections.emptyList());
        assertThrows(NotFoundException.class,() -> patientService.getAll());
    }

    @Test
    void testFindById_success()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.of(patient));

        PatientResponse response = patientService.findById(Helper.PATIENT_ID);

        assertEquals(Helper.PATIENT_NAME,response.getName());
    }

    @Test
    void testFindById_NotFound()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> patientService.findById(Helper.PATIENT_ID));
    }

    @Test
    void testUpdate_success()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.of(patient));

        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        patientRequest.setName("Updated Name");
        PatientResponse response = patientService.update(Helper.PATIENT_ID,patientRequest);

        assertEquals("Updated Name",response.getName());
        verify(patientRepository,times(1)).save(any(Patient.class));
    }

    @Test
    void testUpdate_NotFound()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> patientService.update(Helper.PATIENT_ID,patientRequest));
    }

    @Test
    void testActiveInactive_success()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.of(patient));
        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        PatientResponse response = patientService.patientActiveInactive(Helper.PATIENT_ID);

        assertEquals(false,response.getActive());
    }

    @Test
    void testActiveInactive_NotFound()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> patientService.patientActiveInactive(Helper.PATIENT_ID));
        verify(patientRepository, never()).save(any(Patient.class));
    }

    @Test
    void testDelete_success()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.of(patient));
        String response = patientService.delete(Helper.PATIENT_ID);

        verify(patientRepository,times(1)).delete(patient);
    }

    @Test
    void testDelete_NotFound()
    {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> patientService.delete(Helper.PATIENT_ID));
    }

    @Test
    void testGetById_Success() {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.of(patient));

        Patient result = patientService.getById(Helper.PATIENT_ID);

        assertEquals(Helper.PATIENT_NAME, result.getName());
    }

    @Test
    void testGetById_NotFound() {
        when(patientRepository.findById(Helper.PATIENT_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> patientService.getById(Helper.PATIENT_ID));
    }
}
