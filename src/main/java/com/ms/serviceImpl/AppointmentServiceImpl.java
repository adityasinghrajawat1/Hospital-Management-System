package com.ms.serviceImpl;

import com.ms.constant.Message;
import com.ms.dto.requestDto.AppointmentRequest;
import com.ms.dto.responseDto.AppointmentResponse;
import com.ms.entity.Appointment;
import com.ms.entity.Doctor;
import com.ms.entity.DoctorSlots;
import com.ms.entity.Patient;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.AppointmentRepository;
import com.ms.service.*;
import com.ms.transformer.AppointmentTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentServiceImpl implements AppointmentService
{

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientService patientService;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private DoctorSlotsService doctorSlotsService;

    @Override
    public AppointmentResponse add(String patientId, String deptId,String doctorId,String slotId,AppointmentRequest request)
    {
        request.validate();
        Patient patient = patientService.getById(patientId);

        Doctor doctor = doctorService.findDoctorsByDepartment(deptId)
                .stream()
                .filter(d -> d.getId().equals(doctorId))
                .findFirst()
                .orElseThrow(() -> new NotFoundException(
                        Message.DOCTOR + Message.TAB + Message.NOT + Message.TAB +
                                Message.FOUND + Message.TAB + Message.IN + Message.TAB +
                                Message.THIS + Message.TAB + Message.DEPARTMENT + Message.DOT)
                );
        DoctorSlots doctorSlots = doctorSlotsService.findById(slotId);

        boolean exists = appointmentRepository.existsByDoctorSlot_Id(slotId);
        if (exists)
            throw new AlreadyPresentException(Message.SLOT+Message.TAB
                    +Message.ALREADY+Message.TAB
                    +Message.BOOKED+Message.DOT);

        Appointment appointment = AppointmentTransformer.appointmentRequestToAppointment(request);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDoctorSlot(doctorSlots);

        appointmentRepository.save(appointment);

        // sending emails
        String doctorEmail = appointment.getDoctor().getEmail();
        String patientEmail = appointment.getPatient().getEmail();

        String subject = "Appointment Confirmation";

        String doctorMessage = "Dear Dr. "+appointment.getDoctor().getName()+", You have a new appointment with "+
                appointment.getPatient().getName()+" from "+ appointment.getDoctorSlot().getBeginTime()
                +" - "+ appointment.getDoctorSlot().getEndTime()+"."+"\n\n\n " +
                "Regards, Medilab";

        String patientMessage = "Dear "+appointment.getPatient().getName()+" , Your appointment with Dr. "+appointment.getDoctor().getName()+" is confirmed.\n\n"+
                "Timings : "+appointment.getDoctorSlot().getBeginTime()
                +" - "+ appointment.getDoctorSlot().getEndTime()+"\n\n\n " +
                "Regards, Medilab";

        emailService.sendAppointmentEmail(doctorEmail,subject,doctorMessage);
        emailService.sendAppointmentEmail(patientEmail,subject,patientMessage);

        return AppointmentTransformer.appointmentToAppointmentResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getAll()
    {
        List<Appointment> appointments = appointmentRepository.findAll();

        if (appointments.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.APPOINTMENT);

        List<AppointmentResponse> responses = appointments
                                                    .stream()
                                                    .map(AppointmentTransformer::appointmentToAppointmentResponse)
                                                    .toList();
        return responses;
    }

    @Override
    public AppointmentResponse findById(String id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.APPOINTMENT));
        return AppointmentTransformer.appointmentToAppointmentResponse(appointment);
    }

  @Override
    public String delete(String id) {
      Appointment appointment = appointmentRepository.findById(id)
              .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.APPOINTMENT));

      appointment.setDeleted(true);
      appointmentRepository.save(appointment);

      return Message.APPOINTMENT+Message.TAB+Message.DELETED+Message.TAB+Message.SUCCESSFULLY+Message.DOT;
    }

    @Override
    public AppointmentResponse appointmentActiveInactive(String id)
    {
        Appointment appointment = appointmentRepository.findById(id)
            .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.APPOINTMENT));

        appointment.setIsActive(appointment.getIsActive()?Message.FALSE:Message.TRUE);

        appointmentRepository.save(appointment);
        return AppointmentTransformer.appointmentToAppointmentResponse(appointment);
    }

    @Override
    public void setAptStatus(Appointment appointment, String status) {
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
    }

    @Override
    public void markTodayAppointmentsCompleted() {
        LocalDate today = LocalDate.now();

        List<Appointment> todaysAppointments = appointmentRepository.findByAppointmentDateAndStatus(today,"Scheduled");

        for (Appointment appointment : todaysAppointments){
            appointment.setStatus("Completed");
        }
        appointmentRepository.saveAll(todaysAppointments);
        System.out.println(" All today's appointments marked as Completed at 10:30 AM.");
    }
}
