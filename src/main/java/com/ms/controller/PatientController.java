package com.ms.controller;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.PatientRequest;
import com.ms.dto.responseDto.PatientDetails;
import com.ms.dto.responseDto.PatientResponse;
import com.ms.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital/patient")
public class PatientController
{
    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> save(@RequestBody PatientRequest request)
    {
        ApiResponse<PatientResponse> response = ApiResponse.<PatientResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.add(request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<PatientDetails>>> getAll()
    {
        ApiResponse<List<PatientDetails>> response = ApiResponse.<List<PatientDetails>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.getAll())
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> findById(@PathVariable String id)
    {
        ApiResponse<PatientResponse> response = ApiResponse.<PatientResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.findById(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> update(@PathVariable String id,
                                                               @RequestBody PatientRequest request)
    {
        ApiResponse<PatientResponse> response = ApiResponse.<PatientResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.update(id,request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public  ResponseEntity<ApiResponse<PatientResponse>> patientActiveInactive(@PathVariable String id)
    {
        ApiResponse<PatientResponse> response = ApiResponse.<PatientResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.patientActiveInactive(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse<String>> delete(@PathVariable String id)
    {
        ApiResponse<String> response = ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(patientService.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }


}
