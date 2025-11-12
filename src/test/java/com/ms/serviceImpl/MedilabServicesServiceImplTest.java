package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.MedilabServicesRequest;
import com.ms.dto.responseDto.MedilabServicesResponse;
import com.ms.entity.MedilabServices;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.MedilabServicesRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedilabServicesServiceImplTest {

    @Mock
    private MedilabServicesRepository repository;

    @InjectMocks
    private MedilabServicesServiceImpl service;

    private MedilabServices medilabService;
    private MedilabServicesRequest request;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        medilabService = MedilabServices.builder()
                .id(Helper.MS_ID)
                .name(Helper.MS_NAME)
                .description(Helper.MS_DESCRIPTION)
                .image(Helper.MS_IMAGE)
                .isActive(Message.TRUE)
                .build();

        request = new MedilabServicesRequest();
        request.setName(Helper.MS_NAME);
        request.setDescription(Helper.MS_DESCRIPTION);
        request.setImage(Helper.MS_IMAGE);
    }

    @Test
    void getAll_ShouldReturnServices_WhenDataExists() {
        when(repository.findAll()).thenReturn(List.of(medilabService));

        MedilabServicesResponse response = service.getAll();

        assertNotNull(response);
        assertEquals(1, response.getMedilabServices().size());
        assertTrue(response.getMedilabServices().containsKey(Helper.MS_NAME));
    }

    @Test
    void getAll_ShouldThrowNotFound_WhenNoData() {
        when(repository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(NotFoundException.class, () -> service.getAll());
    }

    @Test
    void add_ShouldSaveService_WhenNotExists() {
        when(repository.existsByName(Helper.MS_NAME)).thenReturn(false);
        when(repository.save(any(MedilabServices.class))).thenReturn(medilabService);

        MedilabServicesResponse response = service.add(request);

        assertNotNull(response);
        assertTrue(response.getMedilabServices().containsKey(Helper.MS_NAME));
        verify(repository).save(any(MedilabServices.class));
    }

    @Test
    void add_ShouldThrowAlreadyPresent_WhenExists() {
        when(repository.existsByName(Helper.MS_NAME)).thenReturn(true);

        assertThrows(AlreadyPresentException.class, () -> service.add(request));
        verify(repository, never()).save(any());
    }

    @Test
    void getById_ShouldReturnService_WhenExists() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.of(medilabService));

        MedilabServicesResponse response = service.getById(Helper.MS_ID);

        assertNotNull(response);
        assertTrue(response.getMedilabServices().containsKey(Helper.MS_NAME));
    }

    @Test
    void getById_ShouldThrowNotFound_WhenNotExists() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.getById(Helper.MS_ID));
    }

    @Test
    void update_ShouldModifyService_WhenValid() {
        MedilabServices updated = MedilabServices.builder()
                .id(Helper.MS_ID)
                .name(Helper.MS_UPDATED_NAME)
                .description(Helper.MS_UPDATED_DESCRIPTION)
                .image(Helper.MS_UPDATED_IMAGE)
                .isActive(Message.TRUE)
                .build();

        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.of(medilabService));
        when(repository.findByNameAndIdNot(Helper.MS_NAME, Helper.MS_ID)).thenReturn(Optional.empty());
        when(repository.save(any(MedilabServices.class))).thenReturn(updated);

        MedilabServicesResponse response = service.update(Helper.MS_ID, request);

        assertNotNull(response);
        verify(repository).save(any(MedilabServices.class));
    }

    @Test
    void update_ShouldThrowAlreadyPresent_WhenNameConflict() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.of(medilabService));
        when(repository.findByNameAndIdNot(Helper.MS_NAME, Helper.MS_ID)).thenReturn(Optional.of(new MedilabServices()));

        assertThrows(AlreadyPresentException.class, () -> service.update("M1", request));
    }

    @Test
    void update_ShouldThrowNotFound_WhenIdNotExists() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.update(Helper.MS_ID, request));
    }

    @Test
    void serviceStatus_ShouldToggleStatus() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.of(medilabService));
        when(repository.save(any(MedilabServices.class))).thenReturn(medilabService);

        MedilabServicesResponse response = service.serviceStatus(Helper.MS_ID);

        assertNotNull(response);
        verify(repository).save(any(MedilabServices.class));
    }

    @Test
    void serviceStatus_ShouldThrowNotFound_WhenIdNotExists() {
        when(repository.findById(Helper.MS_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.serviceStatus(Helper.MS_ID));
    }
}
