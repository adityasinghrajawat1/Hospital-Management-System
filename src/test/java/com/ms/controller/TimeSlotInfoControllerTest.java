package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.dto.responseDto.TimeSlotInfoResponse;
import com.ms.entity.TimeSlotInfo;
import com.ms.service.TimeSlotInfoService;
import com.ms.transformer.TimeSlotInfoTransformer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TimeSlotInfoController.class)
class TimeSlotInfoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TimeSlotInfoService timeSlotInfoService;

    @Autowired
    private ObjectMapper objectMapper;

    private String baseUrl = "/api/v1/hospital/timeslot";

    private TimeSlotInfoRequest request;
    private TimeSlotInfo timeSlotInfo;
    private TimeSlotInfoResponse response;

    @BeforeEach
    void setUp() {
        request = TimeSlotInfoRequest.builder()
                .date(Helper.TS_DATE)
                .startTime(Helper.TS_START_TIME)
                .endTime(Helper.TS_END_TIME)
                .perSlotTime(Helper.TS_PER_SLOT_TIME)
                .bufferTime(Helper.TS_BUFFER_TIME)
                .build();

        timeSlotInfo = TimeSlotInfo.builder()
                .id(Helper.TS_ID)
                .date(Helper.TS_DATE)
                .startTime(Helper.TS_START_TIME)
                .endTime(Helper.TS_END_TIME)
                .perSlotTime(Helper.TS_PER_SLOT_TIME)
                .totalSlots(Helper.TOTAL_SLOTS)
                .bufferTime(Helper.BUFFER_TIME)
                .build();

        response = TimeSlotInfoResponse.builder()
                .id(Helper.TS_ID)
                .date(Helper.TS_DATE)
                .startTime(Helper.TS_START_TIME)
                .endTime(Helper.TS_END_TIME)
                .perSlotTime(Helper.TS_PER_SLOT_TIME)
                .totalSlots(Helper.TOTAL_SLOTS)
                .bufferTime(Helper.BUFFER_TIME)
                .active(true)
                .slots(List.of())
                .build();
    }

    @Test
    void testSave() throws Exception {
        when(timeSlotInfoService.create(eq(Helper.DOCTOR_ID), any(TimeSlotInfoRequest.class))).thenReturn(timeSlotInfo);

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(post(baseUrl + "/doctor/"+Helper.DOCTOR_ID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.id").value(Helper.TS_ID))
                    .andExpect(jsonPath("$.data.perSlotTime").value(Helper.TS_PER_SLOT_TIME));

            verify(timeSlotInfoService, times(1)).create(eq(Helper.DOCTOR_ID), any(TimeSlotInfoRequest.class));
        }
    }

    @Test
    void testGetAll() throws Exception {
        when(timeSlotInfoService.getAll()).thenReturn(List.of(timeSlotInfo));

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(get(baseUrl))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                    .andExpect(jsonPath("$.data[0].id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1)).getAll();
        }
    }

    @Test
    void testGetById() throws Exception {
        when(timeSlotInfoService.getById(Helper.TS_ID)).thenReturn(timeSlotInfo);

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(get(baseUrl + "/"+Helper.TS_ID))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1)).getById(Helper.TS_ID);
        }
    }

    @Test
    void testGetTimeSlotsOfDoctor() throws Exception {
        when(timeSlotInfoService.timeSlotsOfDoctor(Helper.DOCTOR_ID)).thenReturn(List.of(timeSlotInfo));

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(get(baseUrl + "/doctor/"+Helper.DOCTOR_ID))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data[0].id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1)).timeSlotsOfDoctor(Helper.DOCTOR_ID);
        }
    }

    @Test
    void testUpdate() throws Exception {
        when(timeSlotInfoService.update(eq(Helper.TS_ID), any(TimeSlotInfoRequest.class))).thenReturn(timeSlotInfo);

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(put(baseUrl + "/"+Helper.TS_ID)
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1)).update(eq(Helper.TS_ID), any(TimeSlotInfoRequest.class));
        }
    }

    @Test
    void testToggleStatus() throws Exception {
        when(timeSlotInfoService.timeSlotInfoStatus(Helper.TS_ID)).thenReturn(timeSlotInfo);

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(patch(baseUrl + "/"+Helper.TS_ID))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data.id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1)).timeSlotInfoStatus(Helper.TS_ID);
        }
    }

    @Test
    void testDelete() throws Exception {
        when(timeSlotInfoService.delete(Helper.TS_ID)).thenReturn("Deleted Successfully");

        mockMvc.perform(delete(baseUrl + "/"+Helper.TS_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Deleted Successfully"));

        verify(timeSlotInfoService, times(1)).delete(Helper.TS_ID);
    }

    @Test
    void testGetTimeSlotsOfDoctorByDate() throws Exception {
        when(timeSlotInfoService.getAllDoctorTimeSlotByDate(eq(Helper.DOCTOR_ID), any(LocalDate.class)))
                .thenReturn(List.of(timeSlotInfo));

        try (MockedStatic<TimeSlotInfoTransformer> mocked = mockStatic(TimeSlotInfoTransformer.class)) {
            mocked.when(() -> TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(any(TimeSlotInfo.class)))
                    .thenReturn(response);

            mockMvc.perform(get(baseUrl + "/doctor/"+Helper.DOCTOR_ID+"/byDate")
                            .param("date", String.valueOf(Helper.TS_DATE)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.data[0].id").value(Helper.TS_ID));

            verify(timeSlotInfoService, times(1))
                    .getAllDoctorTimeSlotByDate(eq(Helper.DOCTOR_ID), eq(Helper.TS_DATE));
        }
    }
}
