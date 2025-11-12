package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.constants.Helper;
import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.entity.*;
import com.ms.enums.DepartmentName;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.AppointmentRepository;
import com.ms.service.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppointmentServiceImplTest {

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private PatientService patientService;
    @Mock
    private DoctorService doctorService;
    @Mock
    private EmailService emailService;
    @Mock
    private DoctorSlotsService doctorSlotsService;

    private Patient patient;
    private Doctor doctor;
    private DoctorSlots slot;
    private Appointment appointment;
    private AppointmentRequest request;
    private Department department;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        patient = new Patient();
        patient.setId(Helper.PATIENT_ID);
        patient.setName(Helper.PATIENT_NAME);
        patient.setEmail(Helper.PATIENT_EMAIL);

        department = new Department();
        department.setId(Helper.CARDIO_ID);
        department.setName(DepartmentName.CARDIOLOGY.getDisplayName());

        doctor = new Doctor();
        doctor.setId(Helper.DOCTOR_ID);
        doctor.setName(Helper.DOCTOR_NAME);
        doctor.setEmail(Helper.DOCTOR_EMAIL);
        doctor.setDepartment(department);

        slot = new DoctorSlots();
        slot.setId(Helper.DS_ID);
        slot.setBeginTime(Helper.DS_BEGIN_TIME_1);
        slot.setEndTime(Helper.DS_END_TIME_1);

        appointment = new Appointment();
        appointment.setId(Helper.APPOINTMENT_ID);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDoctorSlot(slot);
        appointment.setAppointmentDate(LocalDate.now());
        appointment.setStatus(Helper.APPOINTMENT_STATUS);

        request = new AppointmentRequest();
        request.setPurpose(Helper.APPOINTMENT_PURPOSE);
        request.setAppointmentDate(LocalDate.now());
    }

    @Test
    void add_ShouldCreateAppointmentSuccessfully() {
        when(patientService.getById(Helper.PATIENT_ID)).thenReturn(patient);
        when(doctorService.findDoctorsByDepartment(Helper.CARDIO_ID)).thenReturn(List.of(doctor));
        when(doctorSlotsService.findById(Helper.DS_ID)).thenReturn(slot);
        when(appointmentRepository.existsByDoctorSlot_Id(Helper.DS_ID)).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentResponse response = appointmentService.add(Helper.PATIENT_ID, Helper.CARDIO_ID, Helper.DOCTOR_ID, Helper.DS_ID, request);

        assertNotNull(response);
        assertEquals(Helper.APPOINTMENT_PURPOSE, response.getPurpose());
        verify(emailService, times(2)).sendAppointmentEmail(anyString(), anyString(), anyString());
    }

    @Test
    void add_ShouldThrowException_WhenDoctorNotInDepartment() {
        when(patientService.getById(Helper.PATIENT_ID)).thenReturn(patient);
        when(doctorService.findDoctorsByDepartment(Helper.CARDIO_ID)).thenReturn(List.of()); // no matching doctor

        assertThrows(NotFoundException.class, () ->
                appointmentService.add(Helper.PATIENT_ID, Helper.CARDIO_ID, Helper.DOCTOR_ID, Helper.DS_ID, request));
    }

    @Test
    void add_ShouldThrowException_WhenSlotAlreadyBooked() {
        when(patientService.getById(Helper.PATIENT_ID)).thenReturn(patient);
        when(doctorService.findDoctorsByDepartment(Helper.CARDIO_ID)).thenReturn(List.of(doctor));
        when(doctorSlotsService.findById(Helper.DS_ID)).thenReturn(slot);
        when(appointmentRepository.existsByDoctorSlot_Id(Helper.DS_ID)).thenReturn(true);

        assertThrows(AlreadyPresentException.class, () ->
                appointmentService.add(Helper.PATIENT_ID, Helper.CARDIO_ID, Helper.DOCTOR_ID, Helper.DS_ID, request));
    }

    @Test
    void getAll_ShouldReturnAppointments() {
        when(appointmentRepository.findAll()).thenReturn(List.of(appointment));

        List<AppointmentResponse> responses = appointmentService.getAll();

        assertEquals(1, responses.size());
        assertEquals(Helper.APPOINTMENT_ID, responses.get(0).getId());
    }

    @Test
    void getAll_ShouldThrowException_WhenEmpty() {
        when(appointmentRepository.findAll()).thenReturn(List.of());

        assertThrows(NotFoundException.class, () -> appointmentService.getAll());
    }

    @Test
    void findById_ShouldReturnAppointment() {
        when(appointmentRepository.findById(Helper.APPOINTMENT_ID)).thenReturn(Optional.of(appointment));

        AppointmentResponse response = appointmentService.findById(Helper.APPOINTMENT_ID);

        assertEquals(Helper.APPOINTMENT_ID, response.getId());
    }

    @Test
    void findById_ShouldThrowException_WhenNotFound() {
        when(appointmentRepository.findById(Helper.APPOINTMENT_ID)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> appointmentService.findById(Helper.APPOINTMENT_ID));
    }

    @Test
    void delete_ShouldRemoveAppointment() {
        when(appointmentRepository.findById(Helper.APPOINTMENT_ID)).thenReturn(Optional.of(appointment));

        String result = appointmentService.delete(Helper.APPOINTMENT_ID);

        assertTrue(result.contains(Message.DELETED));
        verify(appointmentRepository, times(1)).delete(appointment);
    }

    @Test
    void appointmentActiveInactive_ShouldToggleStatus() {
        appointment.setIsActive(true);
        when(appointmentRepository.findById(Helper.APPOINTMENT_ID)).thenReturn(Optional.of(appointment));

        AppointmentResponse response = appointmentService.appointmentActiveInactive(Helper.APPOINTMENT_ID);

        assertFalse(response.getActive());
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void markTodayAppointmentsCompleted_ShouldUpdateStatuses() {
        when(appointmentRepository.findByAppointmentDateAndStatus(Helper.APPOINTMENT_DATE, Helper.APPOINTMENT_STATUS))
                .thenReturn(List.of(appointment));

        appointmentService.markTodayAppointmentsCompleted();

        assertEquals(Helper.APPOINTMENT_COMPLETED, appointment.getStatus());
        verify(appointmentRepository, times(1)).saveAll(anyList());
    }
}
