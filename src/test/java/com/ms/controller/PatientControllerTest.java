package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PatientController.class)
public class PatientControllerTest
{

    @MockBean
    private PatientService patientService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    String baseUrl = "/api/v1/hospital/patient";

    private PatientRequest patientRequest;
    private PatientResponse patientResponse;
    private PatientDetails patientDetails;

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

        patientResponse = new PatientResponse();
        patientResponse.setId(Helper.PATIENT_ID);
        patientResponse.setActive(true);
        patientResponse.setName(Helper.PATIENT_NAME);
        patientResponse.setGender(Helper.PATIENT_GENDER);
        patientResponse.setAge(Helper.PATIENT_AGE);
        patientResponse.setContact(Helper.PATIENT_CONTACT);
        patientResponse.setEmail(Helper.PATIENT_EMAIL);
        patientResponse.setAddress(Helper.PATIENT_ADDRESS);
        patientResponse.setBloodGroup(Helper.PATIENT_BLOOD_GROUP);
        patientResponse.setBodyWeight(Helper.PATIENT_BODY_WEIGHT);
        patientResponse.setHeight(Helper.PATIENT_HEIGHT);
        patientResponse.setImage(Helper.PATIENT_IMAGE);

        patientDetails = new PatientDetails();
        patientDetails.setId(Helper.PATIENT_ID);
        patientDetails.setActive(true);
        patientDetails.setName(Helper.PATIENT_NAME);
        patientDetails.setGender(Helper.PATIENT_GENDER);
        patientDetails.setAge(Helper.PATIENT_AGE);
        patientDetails.setContact(Helper.PATIENT_CONTACT);
        patientDetails.setEmail(Helper.PATIENT_EMAIL);
        patientDetails.setAddress(Helper.PATIENT_ADDRESS);
        patientDetails.setBloodGroup(Helper.PATIENT_BLOOD_GROUP);
        patientDetails.setBodyWeight(Helper.PATIENT_BODY_WEIGHT);
        patientDetails.setHeight(Helper.PATIENT_HEIGHT);
        patientDetails.setImage(Helper.PATIENT_IMAGE);
    }

    @Test
    void testSave() throws Exception
    {
        when(patientService.add(any(PatientRequest.class))).thenReturn(patientResponse);

        mockMvc.perform(post(baseUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(patientRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.PATIENT_NAME))
                .andExpect(jsonPath("$.message").value(Message.SUCCESS));
    }

    @Test
    void testGetAll() throws Exception
    {
        when(patientService.getAll()).thenReturn(List.of(patientDetails));

        mockMvc.perform(get(baseUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].name").value(Helper.PATIENT_NAME));
    }

    @Test
    void testFindById() throws Exception
    {
        when(patientService.findById(anyString())).thenReturn(patientResponse);

        mockMvc.perform(get(baseUrl+"/"+Helper.PATIENT_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.PATIENT_NAME))
                .andExpect(jsonPath("$.statusCode").value(200));
    }

    @Test
    void testUpdate() throws Exception
    {
        when(patientService.update(any(String.class),any(PatientRequest.class))).thenReturn(patientResponse);

        mockMvc.perform(put(baseUrl+"/"+Helper.PATIENT_ID)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patientRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.PATIENT_NAME));
    }


    @Test
    void testPatientActiveInactive() throws Exception {
        when(patientService.patientActiveInactive(anyString())).thenReturn(patientResponse);

        mockMvc.perform(patch(baseUrl+"/"+Helper.PATIENT_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(Helper.PATIENT_NAME));
    }

    @Test
    void testDeletePatient() throws Exception {
        when(patientService.delete(anyString())).thenReturn("Patient Deleted Successfully.");

        mockMvc.perform(delete(baseUrl+"/"+Helper.PATIENT_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Patient Deleted Successfully."));
    }
}
