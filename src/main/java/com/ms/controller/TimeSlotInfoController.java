package com.ms.controller;

import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.dto.responseDto.TimeSlotInfoResponse;
import com.ms.entity.TimeSlotInfo;
import com.ms.service.TimeSlotInfoService;
import com.ms.transformer.TimeSlotInfoTransformer;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital/timeslot")
@Tag(name = "Time Slot Info API",description = "API's related to Time Slot information of Doctor")
public class TimeSlotInfoController
{
    @Autowired
    private TimeSlotInfoService service;

    @PostMapping("/doctor/{doctorId}")
    @Operation(summary = "Save Time Slot Information",description = "Add a Doctor's Time Slot information")
    public ResponseEntity<ApiResponse<TimeSlotInfoResponse>> save(@PathVariable String doctorId, @RequestBody TimeSlotInfoRequest request)
    {
        TimeSlotInfo timeSlotInfo = service.create(doctorId,request);
        ApiResponse<TimeSlotInfoResponse> response = ApiResponse.<TimeSlotInfoResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(timeSlotInfo))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping
    @Operation(summary = "Get all Time Slot Information",description = "Returns List of all Time Slot Information")
    public ResponseEntity<ApiResponse<List<TimeSlotInfoResponse>>> getAll()
    {
        List<TimeSlotInfoResponse> timeSlotInfoResponses = service.getAll().stream()
                                            .map(TimeSlotInfoTransformer::tsiToTimeSlotInfoResponse)
                                            .toList();

        ApiResponse<List<TimeSlotInfoResponse>> response = ApiResponse.<List<TimeSlotInfoResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(timeSlotInfoResponses)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a Time Slot Info by id",description = "Returns a Time Slot Information by id")
    public ResponseEntity<ApiResponse<TimeSlotInfoResponse>> getById(@PathVariable String id)
    {
        TimeSlotInfoResponse timeSlotInfoResponse = TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(service.getById(id));

        ApiResponse<TimeSlotInfoResponse> response = ApiResponse.<TimeSlotInfoResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(timeSlotInfoResponse)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get all TimeSlot Information by doctorId",description = "Returns List of all TimeSlotInfo of a Doctor")
    public ResponseEntity<ApiResponse<List<TimeSlotInfoResponse>>> getTimeSlotsOfDoctor(@PathVariable String doctorId)
    {
        List<TimeSlotInfoResponse> timeSlotInfoResponses = service.timeSlotsOfDoctor(doctorId).stream()
                .map(TimeSlotInfoTransformer::tsiToTimeSlotInfoResponse)
                .toList();

        ApiResponse<List<TimeSlotInfoResponse>> response = ApiResponse.<List<TimeSlotInfoResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(timeSlotInfoResponses)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a time slot information",description = "Updating time slot info using id")
    public ResponseEntity<ApiResponse<TimeSlotInfoResponse>> update(@PathVariable String id, @RequestBody TimeSlotInfoRequest request)
    {
        TimeSlotInfoResponse slotInfoResponse = TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(service.update(id,request));
        ApiResponse<TimeSlotInfoResponse> response = ApiResponse.<TimeSlotInfoResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(slotInfoResponse)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Toggle for TimeSlot Status",description = "Returns updated active status of TimeSlotInfo")
    public ResponseEntity<ApiResponse<TimeSlotInfoResponse>> timSlotInfoStatus(@PathVariable String id)
    {
        TimeSlotInfoResponse slotInfoResponse = TimeSlotInfoTransformer.tsiToTimeSlotInfoResponse(service.timeSlotInfoStatus(id));
        ApiResponse<TimeSlotInfoResponse> response = ApiResponse.<TimeSlotInfoResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(slotInfoResponse)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete TimeSlotInfo",description = "Delete a TimeSlotInfo using id")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable String id)
    {
        ApiResponse<String> response = ApiResponse.<String>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(service.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/doctor/{doctorId}/byDate")
    public ResponseEntity<ApiResponse<List<TimeSlotInfoResponse>>> getTimeSlotsOfDoctorByDate(@PathVariable String doctorId, @RequestParam LocalDate date)
    {
        List<TimeSlotInfoResponse> timeSlotInfoResponses = service.getAllDoctorTimeSlotByDate(doctorId,date).stream()
                .map(TimeSlotInfoTransformer::tsiToTimeSlotInfoResponse)
                .toList();

        ApiResponse<List<TimeSlotInfoResponse>> response = ApiResponse.<List<TimeSlotInfoResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .message(Message.SUCCESS)
                .multiple(Message.FALSE)
                .data(timeSlotInfoResponses)
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }
}
