package com.ms.controller;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital/appointment")
public class AppointmentController
{
    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/patient/{patientId}/department/{deptId}/doctor/{doctorId}/slot/{slotId}")
    public ResponseEntity<ApiResponse<AppointmentResponse>> addAppointment(
                                                                    @PathVariable String patientId,
                                                                    @PathVariable String deptId,
                                                                    @PathVariable String doctorId,
                                                                    @PathVariable String slotId,
                                                                    @RequestBody AppointmentRequest request)
    {
        ApiResponse<AppointmentResponse> response = ApiResponse.<AppointmentResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(appointmentService.add(patientId,deptId,doctorId,slotId,request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppointmentResponse>>> findAll()
    {
        ApiResponse<List<AppointmentResponse>> response = ApiResponse.<List<AppointmentResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.TRUE)
                .message(Message.SUCCESS)
                .data(appointmentService.getAll())
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentResponse>> findById(@PathVariable String id)
    {
        ApiResponse<AppointmentResponse> response = ApiResponse.<AppointmentResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(appointmentService.findById(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id)
    {
        ApiResponse<String> response = ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(appointmentService.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentResponse>> appointmentActiveInactive(@PathVariable String id)
    {
        ApiResponse<AppointmentResponse> response = ApiResponse.<AppointmentResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(appointmentService.appointmentActiveInactive(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
