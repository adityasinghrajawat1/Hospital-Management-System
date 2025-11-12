package com.ms.service;

import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.responseDto.DepartmentImageResponse;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.entity.Department;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface DepartmentService
{
    DepartmentResponse add(DepartmentRequest request);
    List<DepartmentResponse> findAll();
    DepartmentResponse findById(String id);
    DepartmentResponse update(String id, DepartmentRequest request);
    DepartmentResponse deptActiveInactive(String id);
    String delete(String id);

    Department getById(String id);

    Department saveDepartment(DepartmentRequest request, MultipartFile imageFile);

    DepartmentImageResponse fetchImage(String id);

    public Resource loadImageByDepartmentId(String id);
}
