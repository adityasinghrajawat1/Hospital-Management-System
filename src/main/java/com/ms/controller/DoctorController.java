package com.ms.controller;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.DoctorDetails;
import com.ms.dto.responseDto.DoctorResponse;
import com.ms.service.DoctorService;
import com.ms.transformer.DoctorTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital/doctor")
public class DoctorController
{
    @Autowired
    private DoctorService doctorService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<DoctorDetails>>> findAll()
    {
        ApiResponse<List<DoctorDetails>> response = ApiResponse.<List<DoctorDetails>>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.TRUE)
                .message(Message.SUCCESS)
                .data(doctorService.getAllDoctors())
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping("/department/{deptId}")
    public ResponseEntity<ApiResponse<DoctorResponse>> save(@PathVariable String deptId,@RequestBody DoctorRequest doctorRequest)
    {
        ApiResponse<DoctorResponse> response = ApiResponse.<DoctorResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(doctorService.save(deptId,doctorRequest))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorDetails>> findById(@PathVariable String id)
    {
        ;
        ApiResponse<DoctorDetails> response = ApiResponse.<DoctorDetails>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(DoctorTransformer.doctorToDoctorDetails(doctorService.findById(id)))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorDetails>> update(@PathVariable String id, @RequestBody DoctorRequest doctorRequest)
    {
        ApiResponse<DoctorDetails> response = ApiResponse.<DoctorDetails>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(doctorService.update(id,doctorRequest))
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
                .data(doctorService.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DoctorResponse>> doctorActiveInactive(@PathVariable String id)
    {
        ApiResponse<DoctorResponse> response = ApiResponse.<DoctorResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(doctorService.doctorActiveInactive(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/department/{deptId}")
    public ResponseEntity<ApiResponse<List<DoctorResponse>>> findDoctorsByDept(@PathVariable String deptId)
    {
        List<DoctorResponse> doctorResponses = doctorService.findDoctorsByDepartment(deptId)
                .stream()
                .map(DoctorTransformer::doctorToDoctorResponse).toList();

        ApiResponse<List<DoctorResponse>> response = ApiResponse.<List<DoctorResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(doctorResponses)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

}
