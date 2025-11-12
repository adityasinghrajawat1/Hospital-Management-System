package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;
import com.ms.service.MedilabServicesService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MedilabServicesController.class)
class MedilabServicesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MedilabServicesService medilabServicesService;

    @Autowired
    private ObjectMapper objectMapper;

    private MedilabServicesRequest medilabServicesRequest;
    private MedilabServicesResponse medilabServicesResponse;

    private final String baseUrl = "/api/v1/hospital/services";
    private final String serviceId = Helper.MS_ID;

    @BeforeEach
    void setUp() {
        medilabServicesRequest = MedilabServicesRequest.builder()
                .name(Helper.MS_NAME)
                .description(Helper.MS_DESCRIPTION)
                .image(Helper.MS_IMAGE)
                .build();

        medilabServicesResponse = MedilabServicesResponse.builder()
                .medilabServices(Map.of("name", Helper.MS_NAME, "description", Helper.MS_DESCRIPTION))
                .active(true)
                .build();
    }

    @Test
    void testFindAll() throws Exception {
        when(medilabServicesService.getAll()).thenReturn(medilabServicesResponse);

        mockMvc.perform(get(baseUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data.medilabServices.name").value(Helper.MS_NAME));

        verify(medilabServicesService, times(1)).getAll();
    }

    @Test
    void testSave() throws Exception {
        when(medilabServicesService.add(any(MedilabServicesRequest.class))).thenReturn(medilabServicesResponse);

        mockMvc.perform(post(baseUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(medilabServicesRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data.medilabServices.name").value(Helper.MS_NAME));

        verify(medilabServicesService, times(1)).add(any(MedilabServicesRequest.class));
    }

    @Test
    void testFindById() throws Exception {
        when(medilabServicesService.getById(serviceId)).thenReturn(medilabServicesResponse);

        mockMvc.perform(get(baseUrl + "/" + serviceId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.medilabServices.name").value(Helper.MS_NAME));

        verify(medilabServicesService, times(1)).getById(serviceId);
    }

    @Test
    void testUpdate() throws Exception {
        when(medilabServicesService.update(eq(serviceId), any(MedilabServicesRequest.class)))
                .thenReturn(medilabServicesResponse);

        mockMvc.perform(put(baseUrl + "/" + serviceId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(medilabServicesRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.medilabServices.name").value(Helper.MS_NAME));

        verify(medilabServicesService, times(1)).update(eq(serviceId), any(MedilabServicesRequest.class));
    }

    @Test
    void testServiceStatus() throws Exception {
        when(medilabServicesService.serviceStatus(serviceId)).thenReturn(medilabServicesResponse);

        mockMvc.perform(patch(baseUrl + "/" + serviceId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.medilabServices.name").value(Helper.MS_NAME));

        verify(medilabServicesService, times(1)).serviceStatus(serviceId);
    }
}
