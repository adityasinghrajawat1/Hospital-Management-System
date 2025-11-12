package com.ms.transformer;

import com.ms.constant.Message;
import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.entity.Department;
import com.ms.enums.DepartmentName;
import com.ms.utils.IdGenerator;

public class DepartmentTransformer
{
    public static Department departmentRequestToDepartment(DepartmentRequest request)
    {
        DepartmentName departmentName = DepartmentName.fromString(request.getName());

        Department department = Department.builder()
                .id(IdGenerator.generateId())
                .name(departmentName.getDisplayName())
                .description(request.getDescription())
                .isActive(Message.TRUE)
                .deleted(Message.FALSE)
                .build();
        return department;
    }

    public static DepartmentResponse departmentToDepartmentResponse(Department department)
    {
        DepartmentResponse departmentResponse = DepartmentResponse.builder()
                .id(department.getId())
                .name(department.getName())
                .description(department.getDescription())
                .isActive(department.getIsActive())
                .build();
        return departmentResponse;
    }
}
