package com.ms.controller;

import com.google.gson.Gson;
import com.ms.apiResponse.ApiResponse;
import com.ms.constant.Message;
import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.requestDto.DoctorRequest;
import com.ms.dto.responseDto.DepartmentImageResponse;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.dto.responseDto.DoctorResponse;
import com.ms.entity.Department;
import com.ms.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@RestController
@RequestMapping("/api/v1/hospital/department")
public class DepartmentController
{
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponse>>> findAll()
    {
        ApiResponse<List<DepartmentResponse>> response = ApiResponse.<List<DepartmentResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.TRUE)
                .message(Message.SUCCESS)
                .data(departmentService.findAll())
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

//    @PostMapping
//    public ResponseEntity<ApiResponse<DepartmentResponse>> save(@RequestBody DepartmentRequest departmentRequest)
//    {
//        ApiResponse<DepartmentResponse> response = ApiResponse.<DepartmentResponse>builder()
//                .statusCode(HttpStatus.OK.value())
//                .multiple(Message.FALSE)
//                .message(Message.SUCCESS)
//                .data(departmentService.add(departmentRequest))
//                .build();
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }

//    @GetMapping("/{id}")
//    public ResponseEntity<ApiResponse<DepartmentResponse>> findById(@PathVariable String id)
//    {
//        ApiResponse<DepartmentResponse> response = ApiResponse.<DepartmentResponse>builder()
//                .statusCode(HttpStatus.OK.value())
//                .multiple(Message.FALSE)
//                .message(Message.SUCCESS)
//                .data(departmentService.findById(id))
//                .build();
//        return new ResponseEntity<>(response,HttpStatus.OK);
//    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> update(@PathVariable String id, @RequestBody DepartmentRequest request)
    {
        ApiResponse<DepartmentResponse> response = ApiResponse.<DepartmentResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(departmentService.update(id,request))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponse>> deptActiveInactive(@PathVariable String id)
    {
        ApiResponse<DepartmentResponse> response = ApiResponse.<DepartmentResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(departmentService.deptActiveInactive(id))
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
                .data(departmentService.delete(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping(value = "/save", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Department>> createDepartment(
            @RequestPart("department") DepartmentRequest departmentRequest,
            @RequestPart("imageFile") MultipartFile imageFile
    )
    {
//        Gson gson = new Gson();
//        String json = gson.toJson(departmentRequest.toString());
       // DepartmentRequest request = gson.fromJson(json, DepartmentRequest.class);
        ApiResponse<Department> response = ApiResponse.<Department>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(departmentService.saveDepartment(departmentRequest, imageFile))
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentImageResponse>> findById(@PathVariable String id)
    {
        ApiResponse<DepartmentImageResponse> response = ApiResponse.<DepartmentImageResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .multiple(Message.FALSE)
                .message(Message.SUCCESS)
                .data(departmentService.fetchImage(id))
                .build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{id}/image")
    public ResponseEntity<Resource> getDepartmentImage(@PathVariable String id) {
        Resource resource = departmentService.loadImageByDepartmentId(id);

        try {
            // Detect MIME type dynamically
            String contentType = Files.probeContentType(resource.getFile().toPath());
            if (contentType == null) {
                contentType = "application/octet-stream"; // fallback
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);

        } catch (Exception e) {
            throw new RuntimeException("Could not determine file type.", e);
        }
    }

}
