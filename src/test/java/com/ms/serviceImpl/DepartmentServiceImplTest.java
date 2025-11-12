package com.ms.serviceImpl;

import com.ms.constants.Helper;
import com.ms.dto.requestDto.DepartmentRequest;
import com.ms.dto.responseDto.DepartmentResponse;
import com.ms.entity.Department;
import com.ms.enums.DepartmentName;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.exception.RequestFailedException;
import com.ms.repository.DepartmentRepository;
import com.ms.transformer.DepartmentTransformer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceImplTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    private DepartmentRequest departmentRequest;
    private Department department;
    private DepartmentResponse departmentResponse;

    @BeforeEach
    void setUp()
    {
        departmentRequest  = new DepartmentRequest();
        departmentRequest.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        departmentRequest.setDescription(Helper.CARDIO_DESC);
        departmentRequest.setImage(Helper.CARDIO_IMG);

        department = new Department();
        department.setId(Helper.CARDIO_ID);
        department.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        department.setDescription(Helper.CARDIO_DESC);
        department.setImage(Helper.CARDIO_IMG);
        department.setIsActive(true);

        departmentResponse = new DepartmentResponse();
        departmentResponse.setId(Helper.CARDIO_ID);
        departmentResponse.setName(DepartmentName.CARDIOLOGY.getDisplayName());
        departmentResponse.setDescription(Helper.CARDIO_DESC);
        departmentResponse.setImage(Helper.CARDIO_IMG);
    }


    @Test
    void testCreateDepartment_success() {
        when(departmentRepository.existsByName(department.getName())).thenReturn(false);

        try (MockedStatic<DepartmentTransformer> mockedStatic = mockStatic(DepartmentTransformer.class)) {
            mockedStatic.when(() -> DepartmentTransformer.departmentRequestToDepartment(departmentRequest))
                    .thenReturn(department);
            mockedStatic.when(() -> DepartmentTransformer.departmentToDepartmentResponse(department))
                    .thenReturn(departmentResponse);

            when(departmentRepository.save(department)).thenReturn(department);

            DepartmentResponse response = departmentService.add(departmentRequest);

            assertNotNull(response);
            assertEquals(Helper.CARDIO_ID, response.getId());
            assertEquals(DepartmentName.CARDIOLOGY.getDisplayName(), response.getName());

            verify(departmentRepository, times(1))
                    .existsByName(DepartmentName.CARDIOLOGY.getDisplayName());
            verify(departmentRepository, times(1)).save(department);
        }
    }

    @Test
    void testCreateDepartment_alreadyExists()
    {
        when(departmentRepository.existsByName(department.getName())).thenReturn(true);

        assertThrows(AlreadyPresentException.class,() -> departmentService.add(departmentRequest));

        verify(departmentRepository,times(1)).existsByName(DepartmentName.CARDIOLOGY.getDisplayName());
        verify(departmentRepository,never()).save(any());
    }

    @Test
    void testCreateDepartment_validationFails()
    {
        DepartmentRequest invalidRequest = new DepartmentRequest();
        invalidRequest.setName("");

        assertThrows(RequestFailedException.class, () -> departmentService.add(invalidRequest));

        verify(departmentRepository,never()).save(any());
    }

    @Test
    void testfindAllDepartments_success()
    {
        when(departmentRepository.findAll()).thenReturn(List.of(department));

        List<DepartmentResponse> responses = departmentService.findAll();

        assertEquals(responses.size(),1);
        assertEquals(responses.get(0).getId(),Helper.CARDIO_ID);
    }

    @Test
    void testfindAllDepartments_NotFound()
    {
        when(departmentRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(NotFoundException.class,() -> departmentService.findAll());
    }

    @Test
    void testFindById_success()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.of(department));
        DepartmentResponse response = departmentService.findById(Helper.CARDIO_ID);

        assertEquals(response.getDescription(),department.getDescription());
        assertEquals(response.getName(),department.getName());
    }

    @Test
    void testFindById_failure()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> departmentService.findById(Helper.CARDIO_ID));
    }

    @Test
    void testUpdate_success()
    {
        departmentRequest.setImage(Helper.CARDIO_UPDATE_IMG);

        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.of(department));
        when(departmentRepository.findByName(department.getName())).thenReturn(Optional.empty());

        DepartmentResponse response = departmentService.update(Helper.CARDIO_ID,departmentRequest);

        assertEquals(Helper.CARDIO_UPDATE_IMG, response.getImage());
    }

    @Test
    void testUpdate_NotFound()
    {
        departmentRequest.setImage(Helper.CARDIO_UPDATE_IMG);

        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> departmentService.update(Helper.CARDIO_ID,departmentRequest));
    }

    @Test
    void testUpdate_validationFailed() {
        departmentRequest.setDescription("Cardiology and Vascular related solutions.");

        when(departmentRepository.findById(Helper.CARDIO_ID))
                .thenReturn(Optional.of(department));

        assertThrows(RequestFailedException.class,
                () -> departmentService.update(Helper.CARDIO_ID, departmentRequest));

        verify(departmentRepository, never()).save(any());
    }

    @Test
    void testUpdate_alreadyPresent()
    {
        departmentRequest.setImage(Helper.CARDIO_UPDATE_IMG);

        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.of(department));

        // Simulate another department with the same name but a different ID
        Department anotherDepartment = new Department();
        anotherDepartment.setId("DIFF_ID_123");  // different ID
        anotherDepartment.setName(department.getName());

        when(departmentRepository.findByName(department.getName())).thenReturn(Optional.of(anotherDepartment));

        assertThrows(AlreadyPresentException.class,()->departmentService.update(Helper.CARDIO_ID,departmentRequest));

        verify(departmentRepository,never()).save(any());
    }

    @Test
    void testDelete_success()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.of(department));
        doNothing().when(departmentRepository).delete(any(Department.class));

        departmentService.delete(Helper.CARDIO_ID);
        verify(departmentRepository,times(1)).delete(department);
    }

    @Test
    void testDelete_failure()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> departmentService.delete(Helper.CARDIO_ID));
    }

    @Test
    void testActiveInactive_success()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.of(department));
        DepartmentResponse response = departmentService.deptActiveInactive(Helper.CARDIO_ID);

        assertEquals(false,response.getIsActive());
    }

    @Test
    void testActiveInactive_failure()
    {
        when(departmentRepository.findById(Helper.CARDIO_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> departmentService.deptActiveInactive(Helper.CARDIO_ID));
    }
}