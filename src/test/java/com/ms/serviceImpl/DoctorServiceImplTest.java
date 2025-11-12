package com.ms.serviceImpl;

import com.ms.constants.Helper;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.*;
import com.ms.entity.Department;
import com.ms.entity.Doctor;
import com.ms.enums.DepartmentName;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.DoctorRepository;
import com.ms.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorServiceImplTest
{
    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DepartmentService departmentService;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor;
    private DoctorRequest doctorRequest;
    private Department department;

    @BeforeEach
    void setUp() {
        department = new Department();
        department.setId(Helper.CARDIO_ID);
        department.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        department.setIsActive(true);

        doctor = new Doctor();
        doctor.setId(Helper.DOCTOR_ID);
        doctor.setName(Helper.DOCTOR_NAME);
        doctor.setEmail(Helper.DOCTOR_EMAIL);
        doctor.setContact(Helper.DOCTOR_CONTACT);
        doctor.setIsActive(true);
        doctor.setDesignation(Helper.DOCTOR_DESIGNATION);
        doctor.setDescription(Helper.DOCTOR_DESCRIPTION);
        doctor.setTwitter(Helper.DOCTOR_TWITTER);
        doctor.setFacebook(Helper.DOCTOR_FACEBOOK);
        doctor.setInstagram(Helper.DOCTOR_INSTAGRAM);
        doctor.setLinkedIn(Helper.DOCTOR_LINKEDIN);
        doctor.setDepartment(department);
        doctor.setAppointments(List.of());

        doctorRequest = new DoctorRequest();
        doctorRequest.setName(Helper.DOCTOR_NAME);
        doctorRequest.setDesignation(Helper.DOCTOR_DESIGNATION);
        doctorRequest.setEmail(Helper.DOCTOR_EMAIL);
        doctorRequest.setContact(Helper.DOCTOR_CONTACT);
        doctorRequest.setDescription(Helper.DOCTOR_DESCRIPTION);
        doctorRequest.setAge(Helper.DOCTOR_AGE);
        doctorRequest.setExperience(Helper.DOCTOR_EXPERIENCE);
        doctorRequest.setConsultancyFee(Helper.DOCTOR_CONSULTANCY_FEE);
        doctorRequest.setTwitter(Helper.DOCTOR_TWITTER);
        doctorRequest.setFacebook(Helper.DOCTOR_FACEBOOK);
        doctorRequest.setInstagram(Helper.DOCTOR_INSTAGRAM);
        doctorRequest.setLinkedIn(Helper.DOCTOR_LINKEDIN);
        doctorRequest.setImage("img.jpg");
    }

    @Test
    void testGetAll_success() {
        when(doctorRepository.findAll()).thenReturn(List.of(doctor));

        List<DoctorDetails> result = doctorService.getAllDoctors();

        assertEquals(1, result.size());
        assertEquals(Helper.DOCTOR_NAME, result.get(0).getName());
    }

    @Test
    void testGetAll_NotFound()
    {
        when(doctorRepository.findAll()).thenReturn(Collections.emptyList());
        assertThrows(NotFoundException.class,() -> doctorService.getAllDoctors());
    }

    @Test
    void testSave_success()
    {
        when(departmentService.getById(Helper.CARDIO_ID)).thenReturn(department);

        when(doctorRepository.existsByEmailAndContact(Helper.DOCTOR_EMAIL,Helper.DOCTOR_CONTACT)).thenReturn(false);

        when(doctorRepository.save(any(Doctor.class))).thenReturn(doctor);

        DoctorResponse response = doctorService.save(Helper.CARDIO_ID,doctorRequest);

        assertEquals(Helper.DOCTOR_NAME,response.getName());
        verify(doctorRepository,times(1)).save(any(Doctor.class));
    }

    @Test
    void testSave_alreadyPresent()
    {
        when(departmentService.getById(Helper.CARDIO_ID)).thenReturn(department);

        when(doctorRepository.existsByEmailAndContact(Helper.DOCTOR_EMAIL,Helper.DOCTOR_CONTACT)).thenReturn(true);

        assertThrows(AlreadyPresentException.class, () -> doctorService.save(Helper.CARDIO_ID,doctorRequest));
        verify(doctorRepository,never()).save(any());
    }

    @Test
    void testFindById_success()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.of(doctor));

        Doctor foundDoctor = doctorService.findById(Helper.DOCTOR_ID);

        assertEquals(Helper.DOCTOR_NAME,foundDoctor.getName());
    }

    @Test
    void testFindById_NotFound()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,() -> doctorService.findById(Helper.DOCTOR_ID));
    }

    @Test
    void testUpdate_success()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.of(doctor));
        when(doctorRepository.save(any())).thenReturn(doctor);

        DoctorDetails updatedDotor = doctorService.update(Helper.DOCTOR_ID,doctorRequest);

        assertEquals(Helper.DOCTOR_NAME,updatedDotor.getName());
        verify(doctorRepository,times(1)).save(any());
    }

    @Test
    void testUpdate_NotFound()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,() -> doctorService.update(Helper.DOCTOR_ID,doctorRequest));
        verify(doctorRepository,never()).save(any());
    }

    @Test
    void testDelete_success()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.of(doctor));

        String result = doctorService.delete(Helper.DOCTOR_ID);
         verify(doctorRepository,times(1)).deleteById(Helper.DOCTOR_ID);
    }

    @Test
    void testDelete_NotFound()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,() -> doctorService.delete(Helper.DOCTOR_ID));
    }

    @Test
    void testActiveInactive_success()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.of(doctor));
        when(doctorRepository.save(any())).thenReturn(doctor);

        DoctorResponse doctor = doctorService.doctorActiveInactive(Helper.DOCTOR_ID);

        assertEquals(false,doctor.getActive());
        verify(doctorRepository,times(1)).save(any());
    }

    @Test
    void testActiveInactive_NotFound()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> doctorService.doctorActiveInactive(Helper.DOCTOR_ID));

        verify(doctorRepository,never()).save(any());
    }

    @Test
    void testGetById_success()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.of(doctor));

        Doctor result = doctorService.getById(Helper.DOCTOR_ID);

        assertEquals(Helper.DOCTOR_NAME,result.getName());
    }

    @Test
    void testGetById_NotFound()
    {
        when(doctorRepository.findById(Helper.DOCTOR_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> doctorService.getById(Helper.DOCTOR_ID));
    }


    @Test
    void testFindDoctorsByName_success()
    {
        when(departmentService.findById(Helper.CARDIO_ID)).thenReturn(null);

        when(doctorRepository.findAllByDepartmentId(Helper.CARDIO_ID)).thenReturn(List.of(doctor));

        List<Doctor> doctors = doctorService.findDoctorsByDepartment(Helper.CARDIO_ID);

        assertEquals(1,doctors.size());
    }

    @Test
    void testFindDoctorsByName_NotFound()
    {
        when(departmentService.findById(Helper.CARDIO_ID)).thenReturn(null);

        when(doctorRepository.findAllByDepartmentId(Helper.CARDIO_ID)).thenReturn(Collections.emptyList());

        assertThrows(NotFoundException.class, () -> doctorService.findDoctorsByDepartment(Helper.CARDIO_ID));
    }
}
