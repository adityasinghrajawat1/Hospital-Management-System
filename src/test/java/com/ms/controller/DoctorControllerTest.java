package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.DoctorDetails;
import com.ms.dto.responseDto.DoctorResponse;
import com.ms.entity.Department;
import com.ms.entity.Doctor;
import com.ms.enums.DepartmentName;
import com.ms.service.DoctorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DoctorController.class)
public class DoctorControllerTest
{
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DoctorService doctorService;

    @Autowired
    private ObjectMapper objectMapper;

    String baseUrl = "/api/v1/hospital/doctor";

    private DoctorRequest doctorRequest;
    private DoctorResponse doctorResponse;
    private DoctorDetails doctorDetails;
    private Doctor doctor;
    private Department department;


    @BeforeEach
    void setUp()
    {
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

        doctorResponse = new DoctorResponse();
        doctorResponse.setId(Helper.DOCTOR_ID);
        doctorResponse.setName(Helper.DOCTOR_NAME);
        doctorResponse.setDesignation(Helper.DOCTOR_DESIGNATION);
        doctorResponse.setEmail(Helper.DOCTOR_EMAIL);
        doctorResponse.setContact(Helper.DOCTOR_CONTACT);
        doctorResponse.setDescription(Helper.DOCTOR_DESCRIPTION);
        doctorResponse.setAge(Helper.DOCTOR_AGE);
        doctorResponse.setExperience(Helper.DOCTOR_EXPERIENCE);
        doctorResponse.setConsultancyFee(Helper.DOCTOR_CONSULTANCY_FEE);
        doctorResponse.setTwitter(Helper.DOCTOR_TWITTER);
        doctorResponse.setFacebook(Helper.DOCTOR_FACEBOOK);
        doctorResponse.setInstagram(Helper.DOCTOR_INSTAGRAM);
        doctorResponse.setLinkedIn(Helper.DOCTOR_LINKEDIN);
        doctorResponse.setActive(true);
        doctorResponse.setImage("img.jpg");

        doctorDetails = new DoctorDetails();
        doctorDetails.setId(Helper.DOCTOR_ID);
        doctorDetails.setName(Helper.DOCTOR_NAME);
        doctorDetails.setDesignation(Helper.DOCTOR_DESIGNATION);
        doctorDetails.setEmail(Helper.DOCTOR_EMAIL);
        doctorDetails.setContact(Helper.DOCTOR_CONTACT);
        doctorDetails.setDescription(Helper.DOCTOR_DESCRIPTION);
        doctorDetails.setAge(Helper.DOCTOR_AGE);
        doctorDetails.setExperience(Helper.DOCTOR_EXPERIENCE);
        doctorDetails.setConsultancyFee(Helper.DOCTOR_CONSULTANCY_FEE);
        doctorDetails.setTwitter(Helper.DOCTOR_TWITTER);
        doctorDetails.setFacebook(Helper.DOCTOR_FACEBOOK);
        doctorDetails.setInstagram(Helper.DOCTOR_INSTAGRAM);
        doctorDetails.setLinkedIn(Helper.DOCTOR_LINKEDIN);
        doctorDetails.setActive(true);
        doctorDetails.setImage("img.jpg");

        department = new Department();
        department.setId(Helper.CARDIO_ID);
        department.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        department.setDescription(Helper.CARDIO_DESC);
        department.setImage(Helper.CARDIO_IMG);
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
    }


    @Test
    void testFindAllDoctors() throws Exception
    {
        when(doctorService.getAllDoctors()).thenReturn(List.of(doctorDetails));

        mockMvc.perform(get(baseUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data[0].name").value(Helper.DOCTOR_NAME));

        verify(doctorService,times(1)).getAllDoctors();
    }

    @Test
    void testSave() throws Exception
    {
       when(doctorService.save(any(String.class),any(DoctorRequest.class))).thenReturn(doctorResponse);

       mockMvc.perform(post(baseUrl+"/department/"+Helper.CARDIO_ID)
               .contentType(MediaType.APPLICATION_JSON)
               .content(objectMapper.writeValueAsString(doctorRequest)))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.data.name").value(Helper.DOCTOR_NAME));

       verify(doctorService,times(1)).save(eq(Helper.CARDIO_ID),any(DoctorRequest.class));
    }

    @Test
    void testFindById() throws Exception
    {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);

        mockMvc.perform(get(baseUrl+"/"+Helper.DOCTOR_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.DOCTOR_NAME));

        verify(doctorService,times(1)).findById(Helper.DOCTOR_ID);
    }

    @Test
    void testUpdate() throws Exception
    {
        when(doctorService.update(any(String.class),any(DoctorRequest.class))).thenReturn(doctorDetails);

        mockMvc.perform(put(baseUrl+"/"+Helper.DOCTOR_ID)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(doctorRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.DOCTOR_NAME));

        verify(doctorService,times(1)).update(eq(Helper.DOCTOR_ID),any(DoctorRequest.class));
    }

    @Test
    void testDelete() throws Exception
    {
        when(doctorService.delete(any(String.class))).thenReturn("Deleted Successfully");

        mockMvc.perform(delete(baseUrl+"/"+Helper.DOCTOR_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Deleted Successfully"));

        verify(doctorService,times(1)).delete(Helper.DOCTOR_ID);
    }

    @Test
    void testActiveInactive() throws Exception
    {
        when(doctorService.doctorActiveInactive(any(String.class))).thenReturn(doctorResponse);

        mockMvc.perform(patch(baseUrl+"/"+Helper.DOCTOR_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.DOCTOR_NAME));

        verify(doctorService,times(1)).doctorActiveInactive(Helper.DOCTOR_ID);
    }

    @Test
    void testFindDoctorsByDept() throws Exception
    {
        when(doctorService.findDoctorsByDepartment(Helper.CARDIO_ID)).thenReturn(List.of(doctor));

        mockMvc.perform(get(baseUrl+"/department/"+Helper.CARDIO_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS));

        verify(doctorService,times(1)).findDoctorsByDepartment(Helper.CARDIO_ID);
    }
}
