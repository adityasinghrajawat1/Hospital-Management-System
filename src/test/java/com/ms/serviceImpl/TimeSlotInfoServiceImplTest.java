package com.ms.serviceImpl;

import com.ms.config.MedilabConfig;
import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.entity.*;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.TimeSlotInfoRepository;
import com.ms.service.DoctorService;
import com.ms.service.DoctorSlotsService;
import com.ms.service.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TimeSlotInfoServiceImplTest
{
    @Mock
    private TimeSlotInfoRepository timeSlotInfoRepository;

    @Mock
    private DoctorService doctorService;

    @Mock
    private MedilabConfig medilabConfig;

    @Mock
    private DoctorSlotsService doctorSlotsService;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private TimeSlotInfoServiceImpl timeSlotInfoService;

    private Doctor doctor;
    private TimeSlotInfoRequest request;
    private TimeSlotInfo timeSlotInfo;


    @BeforeEach
    void setUp()
    {
        doctor = new Doctor();
        doctor.setId(Helper.DOCTOR_ID);
        doctor.setName(Helper.DOCTOR_NAME);

        request = new TimeSlotInfoRequest();
        request.setDate(Helper.TS_DATE);
        request.setStartTime(Helper.TS_START_TIME);
        request.setEndTime(Helper.TS_END_TIME);
        request.setPerSlotTime(Helper.TS_PER_SLOT_TIME);
        request.setBufferTime(Helper.TS_BUFFER_TIME);

        timeSlotInfo = TimeSlotInfo.builder()
                .id(Helper.TS_ID)
                .date(Helper.TS_DATE)
                .startTime(Helper.TS_START_TIME)
                .endTime(Helper.TS_END_TIME)
                .perSlotTime(Helper.TS_PER_SLOT_TIME)
                .bufferTime(Helper.TS_BUFFER_TIME)
                .doctor(doctor)
                .build();
    }

    @Test
    void testCreate_success()
    {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
        when(timeSlotInfoRepository.existsOverlappingSlot(anyString(),any(),any(),any())).thenReturn(false);

        when(timeSlotInfoRepository.save(any(TimeSlotInfo.class))).thenReturn(timeSlotInfo);
        when(doctorSlotsService.saveAll(anyList())).thenReturn(List.of());

        TimeSlotInfo result = timeSlotInfoService.create(Helper.DOCTOR_ID,request);

        assertNotNull(result);

        assertEquals(doctor,result.getDoctor());
        verify(doctorService, times(1)).findById(Helper.DOCTOR_ID);
        verify(timeSlotInfoRepository, times(2)).save(any(TimeSlotInfo.class));
        verify(doctorSlotsService, times(1)).saveAll(anyList());
    }

    @Test
    void testCreate_AlreadyPresent()
    {
       when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
       when(timeSlotInfoRepository.existsOverlappingSlot(anyString(),any(),any(),any())).thenReturn(true);

       assertThrows(AlreadyPresentException.class,() -> timeSlotInfoService.create(Helper.DOCTOR_ID,request));
    }

    @Test
    void testGetAll_success()
    {
        when(timeSlotInfoRepository.findAll()).thenReturn(Arrays.asList(timeSlotInfo));

        List<TimeSlotInfo> result = timeSlotInfoService.getAll();

        assertEquals(1,result.size());
        verify(timeSlotInfoRepository).findAll();
    }

    @Test
    void testGetAll_NotFound()
    {
       when(timeSlotInfoRepository.findAll()).thenReturn(Collections.emptyList());

       assertThrows(NotFoundException.class,() -> timeSlotInfoService.getAll());
    }

    @Test
    void testTimeSlotsOfDoctor_success()
    {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
        when(timeSlotInfoRepository.findAllByDoctorId(Helper.DOCTOR_ID)).thenReturn(Arrays.asList(timeSlotInfo));

        List<TimeSlotInfo> result = timeSlotInfoService.timeSlotsOfDoctor(Helper.DOCTOR_ID);

        assertEquals(1,result.size());
        verify(timeSlotInfoRepository).findAllByDoctorId(Helper.DOCTOR_ID);
    }

    @Test
    void testTimeSlotsOfDoctor_notFound()
    {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
        when(timeSlotInfoRepository.findAllByDoctorId(Helper.DOCTOR_ID)).thenReturn(Collections.emptyList());

        assertThrows(NotFoundException.class,() -> timeSlotInfoService.timeSlotsOfDoctor(Helper.DOCTOR_ID));
    }

    @Test
    void testGetById_success()
    {
        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.of(timeSlotInfo));

        TimeSlotInfo result = timeSlotInfoService.getById(Helper.TS_ID);
        assertEquals(timeSlotInfo,result);
    }


    @Test
    void testGetById_NotFound()
    {
        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class,() -> timeSlotInfoService.getById(Helper.TS_ID));
    }

    @Test
    void testUpdate_Success() {
        TimeSlotInfoRequest updateRequest = new TimeSlotInfoRequest();
        updateRequest.setDate(Helper.TS_DATE);
        updateRequest.setStartTime(Helper.TS_UPDATED_START_TIME);
        updateRequest.setEndTime(Helper.TS_UPDATED_END_TIME);
        updateRequest.setPerSlotTime(Helper.TS_PER_SLOT_TIME);
        updateRequest.setBufferTime(Helper.TS_BUFFER_TIME);

        timeSlotInfo.setSlots(Arrays.asList(new DoctorSlots()));
        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.of(timeSlotInfo));
        when(timeSlotInfoRepository.existsOverlappingSlotExcludingId(any(), any(), any(), any(), any())).thenReturn(false);
        when(doctorSlotsService.saveAll(anyList())).thenReturn(List.of());
        when(timeSlotInfoRepository.save(any())).thenReturn(timeSlotInfo);

        TimeSlotInfo result = timeSlotInfoService.update(Helper.TS_ID, updateRequest);

        assertNotNull(result);
        assertEquals(5, result.getBufferTime());
        verify(doctorSlotsService).saveAll(anyList());
    }

    @Test
    void testUpdate_AlreadyPresent() {
        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.of(timeSlotInfo));
        when(timeSlotInfoRepository.existsOverlappingSlotExcludingId(any(), any(), any(), any(), any())).thenReturn(true);

        assertThrows(AlreadyPresentException.class,
                () -> timeSlotInfoService.update(Helper.TS_ID, request));
    }

    @Test
    void testTimeSlotInfoStatus_TogglesActive() {
        timeSlotInfo.setIsActive(true);
        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.of(timeSlotInfo));
        when(timeSlotInfoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        TimeSlotInfo result = timeSlotInfoService.timeSlotInfoStatus(Helper.TS_ID);

        assertFalse(result.getIsActive());
        verify(timeSlotInfoRepository).save(timeSlotInfo);
    }

    @Test
    void testDelete_Success() {
        DoctorSlots doctorSlot = new DoctorSlots();
        Appointment appointment = new Appointment();
        Patient patient = new Patient();
        patient.setName(Helper.PATIENT_NAME);
        patient.setEmail(Helper.PATIENT_EMAIL);

        appointment.setPatient(patient);
        doctorSlot.setAppointment(appointment);

        timeSlotInfo.setSlots(Arrays.asList(doctorSlot));
        timeSlotInfo.setDoctor(doctor);

        when(timeSlotInfoRepository.findById(Helper.TS_ID)).thenReturn(Optional.of(timeSlotInfo));

        String result = timeSlotInfoService.delete(Helper.TS_ID);

        assertTrue(result.contains(Message.DELETED));
        verify(emailService, times(1)).sendAppointmentEmail(anyString(), anyString(), anyString());
        verify(timeSlotInfoRepository).save(timeSlotInfo);
    }

    @Test
    void testGetAllDoctorTimeSlotByDate_Success() {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
        when(timeSlotInfoRepository.findAllByDoctorIdAndDate(eq(Helper.DOCTOR_ID), any()))
                .thenReturn(Arrays.asList(timeSlotInfo));

        List<TimeSlotInfo> result = timeSlotInfoService.getAllDoctorTimeSlotByDate(Helper.DOCTOR_ID, LocalDate.now());

        assertEquals(1, result.size());
    }

    @Test
    void testGetAllDoctorTimeSlotByDate_NotFound() {
        when(doctorService.findById(Helper.DOCTOR_ID)).thenReturn(doctor);
        when(timeSlotInfoRepository.findAllByDoctorIdAndDate(eq(Helper.DOCTOR_ID), any()))
                .thenReturn(Collections.emptyList());

        assertThrows(NotFoundException.class, () ->
                timeSlotInfoService.getAllDoctorTimeSlotByDate(Helper.DOCTOR_ID, LocalDate.now()));
    }

}
