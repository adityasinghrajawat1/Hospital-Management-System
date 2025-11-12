package com.ms.controller;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;
import com.ms.service.MedilabServicesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/hospital/services")
@Tag(name = "Medilab Services API", description = "API's related to services provided by medilab")
public class MedilabServicesController
{
    @Autowired
    private MedilabServicesService service;

    @GetMapping
    @Operation(summary = "Get all the medilab services" ,description = "List of all the services provided by medilab")
    public ResponseEntity<ApiResponse<MedilabServicesResponse>> findAll()
    {
        ApiResponse<MedilabServicesResponse> response = ApiResponse.<MedilabServicesResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.TRUE)
                .message(Message.SUCCESS)
                .data(service.getAll())
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Add Medilab Services", description = "Adding services to Medilab")
    public ResponseEntity<ApiResponse<MedilabServicesResponse>> save(@RequestBody MedilabServicesRequest request)
    {
        ApiResponse<MedilabServicesResponse> response = ApiResponse.<MedilabServicesResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(service.add(request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get MedilabService by id",description = "Return Medilab Service using id")
    public ResponseEntity<ApiResponse<MedilabServicesResponse>> findById(@PathVariable String id)
    {
        ApiResponse<MedilabServicesResponse> response = ApiResponse.<MedilabServicesResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(service.getById(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Medilab Service",description = "Returns updated Medilab Service")
    public ResponseEntity<ApiResponse<MedilabServicesResponse>> update(@PathVariable String id,
                                                               @RequestBody MedilabServicesRequest request)
    {
        ApiResponse<MedilabServicesResponse> response = ApiResponse.<MedilabServicesResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(service.update(id,request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Toggle for Service Status", description = "Returns updated active status of Service")
    public  ResponseEntity<ApiResponse<MedilabServicesResponse>> serviceStatus(@PathVariable String id)
    {
        ApiResponse<MedilabServicesResponse> response = ApiResponse.<MedilabServicesResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(service.serviceStatus(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
