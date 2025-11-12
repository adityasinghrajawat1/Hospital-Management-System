package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.service.AppointmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AppointmentController.class)
class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AppointmentService appointmentService;

    @Autowired
    private ObjectMapper objectMapper;

    private AppointmentRequest appointmentRequest;
    private AppointmentResponse appointmentResponse;

    String baseUrl = "/api/v1/hospital/appointment";

    private final String patientId = Helper.PATIENT_ID;
    private final String deptId = Helper.CARDIO_ID;
    private final String doctorId = Helper.DOCTOR_ID;
    private final String slotId = Helper.TS_ID;
    private final String appointmentId = Helper.APPOINTMENT_ID;

    @BeforeEach
    void setUp() {
        appointmentRequest = AppointmentRequest.builder()
                .appointmentDate(LocalDate.now().plusDays(1))
                .purpose(Helper.APPOINTMENT_PURPOSE)
                .build();

        appointmentResponse = AppointmentResponse.builder()
                .id(appointmentId)
                .appointmentDate(LocalDate.now().plusDays(1))
                .appointmentTime(Helper.APPOINTMENT_TIME)
                .status(Helper.APPOINTMENT_STATUS)
                .purpose(Helper.APPOINTMENT_PURPOSE)
                .active(true)
                .build();
    }

    @Test
    void testAddAppointment() throws Exception {
        when(appointmentService.add(eq(patientId), eq(deptId), eq(doctorId), eq(slotId), any(AppointmentRequest.class)))
                .thenReturn(appointmentResponse);

        mockMvc.perform(post(baseUrl + "/patient/{patientId}/department/{deptId}/doctor/{doctorId}/slot/{slotId}",
                        patientId, deptId, doctorId, slotId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointmentRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data.id").value(appointmentId));

        verify(appointmentService, times(1))
                .add(eq(patientId), eq(deptId), eq(doctorId), eq(slotId), any(AppointmentRequest.class));
    }

    @Test
    void testFindAllAppointments() throws Exception {
        when(appointmentService.getAll()).thenReturn(List.of(appointmentResponse));

        mockMvc.perform(get(baseUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data[0].id").value(appointmentId));

        verify(appointmentService, times(1)).getAll();
    }

    @Test
    void testFindAppointmentById() throws Exception {
        when(appointmentService.findById(appointmentId)).thenReturn(appointmentResponse);

        mockMvc.perform(get(baseUrl + "/" + appointmentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(appointmentId));

        verify(appointmentService, times(1)).findById(appointmentId);
    }

    @Test
    void testDeleteAppointment() throws Exception {
        when(appointmentService.delete(appointmentId)).thenReturn("Deleted Successfully");

        mockMvc.perform(delete(baseUrl + "/" + appointmentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Deleted Successfully"));

        verify(appointmentService, times(1)).delete(appointmentId);
    }

    @Test
    void testAppointmentActiveInactive() throws Exception {
        when(appointmentService.appointmentActiveInactive(appointmentId)).thenReturn(appointmentResponse);

        mockMvc.perform(patch(baseUrl + "/" + appointmentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(appointmentId));

        verify(appointmentService, times(1)).appointmentActiveInactive(appointmentId);
    }
}
