package com.ms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.enums.DepartmentName;
import com.ms.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(DepartmentController.class)
public class DepartmentControllerTest
{
    @MockBean
    private DepartmentService departmentService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;


    String baseUrl ="/api/v1/hospital/department";

    private DepartmentRequest request;
    private DepartmentResponse response;

    @BeforeEach
    void setUp()
    {
        request = new DepartmentRequest();
        request.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        request.setDescription(Helper.CARDIO_DESC);
        request.setImage(Helper.CARDIO_IMG);

        response = new DepartmentResponse();
        response.setId(Helper.CARDIO_ID);
        response.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        response.setDescription(Helper.CARDIO_DESC);
        response.setImage(Helper.CARDIO_IMG);
        response.setIsActive(true);
    }

    @Test
    void testFindAll() throws Exception
    {
        List<DepartmentResponse> list = Arrays.asList(response);
        when(departmentService.findAll()).thenReturn(list);

        mockMvc.perform(get(baseUrl))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statusCode").value(200))
                .andExpect(jsonPath("$.message").value(Message.SUCCESS))
                .andExpect(jsonPath("$.data[0].name").value(DepartmentName.CARDIOLOGY.getDisplayName()));
    }

    @Test
    void testSave() throws Exception
    {
        when(departmentService.add(any(DepartmentRequest.class))).thenReturn(response);

        mockMvc.perform(post(baseUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.name").value(DepartmentName.CARDIOLOGY.getDisplayName()));
    }

    @Test
    void testFindById() throws Exception
    {
        when(departmentService.findById(Helper.CARDIO_ID)).thenReturn(response);

        mockMvc.perform(get(baseUrl+"/"+Helper.CARDIO_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(DepartmentName.CARDIOLOGY.getDisplayName()));
    }

    @Test
    void testUpdate() throws Exception
    {
        when(departmentService.update(any(String.class),any(DepartmentRequest.class))).thenReturn(response);

        mockMvc.perform(put(baseUrl+"/"+Helper.CARDIO_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value(DepartmentName.CARDIOLOGY.getDisplayName()));
    }

    @Test
    void testActiveInactiveStatus() throws Exception
    {
       when(departmentService.deptActiveInactive(any(String.class))).thenReturn(response);

       mockMvc.perform(patch(baseUrl+"/"+Helper.CARDIO_ID))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.data.name").value(DepartmentName.CARDIOLOGY.getDisplayName()));
    }

    @Test
    void testDeleteDepartment() throws Exception
    {
        when(departmentService.delete(any(String.class))).thenReturn("Deleted Successfully");

        mockMvc.perform(delete(baseUrl+"/"+Helper.CARDIO_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value("Deleted Successfully"));
    }
}
