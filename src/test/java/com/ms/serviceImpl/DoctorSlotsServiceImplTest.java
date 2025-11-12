package com.ms.serviceImpl;

import com.ms.constants.Helper;
import com.ms.entity.DoctorSlots;
import com.ms.exception.NotFoundException;
import com.ms.repository.DoctorSlotsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorSlotsServiceImplTest
{
    @Mock
    private DoctorSlotsRepository doctorSlotsRepository;

    @InjectMocks
    private DoctorSlotsServiceImpl doctorSlotsService;

    private DoctorSlots slot1;
    private DoctorSlots slot2;

    @BeforeEach
    void setUp()
    {
        slot1 = DoctorSlots.builder()
                .beginTime(Helper.DS_BEGIN_TIME_1)
                .endTime(Helper.DS_END_TIME_1)
                .build();

        slot2 = DoctorSlots.builder()
                .beginTime(Helper.DS_BEGIN_TIME_2)
                .endTime(Helper.DS_END_TIME_2)
                .build();
    }

    @Test
    void testSaveAll_success()
    {
        List<DoctorSlots> slots = Arrays.asList(slot1,slot2);

        when(doctorSlotsRepository.saveAll(slots)).thenReturn(slots);

        List<DoctorSlots> result = doctorSlotsService.saveAll(slots);

        assertEquals(2,result.size());
        verify(doctorSlotsRepository,times(1)).saveAll(slots);
    }

    @Test
    void testDeleteById_success()
    {
        doNothing().when(doctorSlotsRepository).deleteById(Helper.DS_ID);

        doctorSlotsService.delete(Helper.DS_ID);

        verify(doctorSlotsRepository,times(1)).deleteById(Helper.DS_ID);
    }

    @Test
    void testFindById_success()
    {
        when(doctorSlotsRepository.findById(Helper.DS_ID)).thenReturn(Optional.of(slot1));

        DoctorSlots result = doctorSlotsService.findById(Helper.DS_ID);

        assertEquals(slot1,result);
        verify(doctorSlotsRepository,times(1)).findById(Helper.DS_ID);
    }

    @Test
    void testFindById_NotFound()
    {
        when(doctorSlotsRepository.findById(Helper.DS_ID)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class,() -> doctorSlotsService.findById(Helper.DS_ID));
    }
}