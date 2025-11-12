package com.ms.serviceImpl;

import com.ms.config.MedilabConfig;
import com.ms.constant.Message;
import com.ms.dto.requestDto.TimeSlotInfoRequest;
import com.ms.entity.*;
import com.ms.exception.AlreadyPresentException;
import com.ms.exception.NotFoundException;
import com.ms.repository.TimeSlotInfoRepository;
import com.ms.service.DoctorService;
import com.ms.service.DoctorSlotsService;
import com.ms.service.EmailService;
import com.ms.service.TimeSlotInfoService;
import com.ms.transformer.TimeSlotInfoTransformer;
import com.ms.utils.IdGenerator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class TimeSlotInfoServiceImpl implements TimeSlotInfoService {

    @Autowired
    private TimeSlotInfoRepository timeSlotInfoRepository;

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private MedilabConfig medilabConfig;

    @Autowired
    private DoctorSlotsService doctorSlotsService;

    @Autowired
    private EmailService emailService;

    @Override
    public TimeSlotInfo create(String doctorId, TimeSlotInfoRequest request)
    {
        request.validate();
        Doctor doctor  = doctorService.findById(doctorId);

        // checking overlapping time slots
        boolean exists = timeSlotInfoRepository.existsOverlappingSlot(doctorId,
                                                                      request.getDate(),
                                                                      request.getStartTime().minusMinutes(10),
                                                                      request.getEndTime().plusMinutes(10));

        if (exists)
            throw new AlreadyPresentException(Message.DOCTOR+Message.TAB+Message.ALREADY+
                                              Message.TAB+Message.HAS+Message.TAB+Message.THIS+
                                              Message.TAB+Message.TIMESLOT+Message.DOT);

        //setting buffer time
        if (request.getBufferTime() == null || request.getBufferTime() <= 0)
            request.setBufferTime(medilabConfig.getDefaultBufferTime());

        // time slot saved
        TimeSlotInfo timeSlotInfo = TimeSlotInfoTransformer.tsiRequestToTimeSlotInfo(request);
        timeSlotInfoRepository.save(timeSlotInfo);

        // making slots of doctor
        List<DoctorSlots> slots = generateDoctorSlots(timeSlotInfo);

        // adding all slots to db
        doctorSlotsService.saveAll(slots);

        // adding all slots to timeSlotInfo
        timeSlotInfo.setSlots(slots);
        timeSlotInfo.setTotalSlots(slots.size());
        timeSlotInfo.setDoctor(doctor);
        timeSlotInfoRepository.save(timeSlotInfo);
        return timeSlotInfo;
    }

    @Override
    public List<TimeSlotInfo> getAll()
    {
        List<TimeSlotInfo> timeSlotInfos = timeSlotInfoRepository.findAll();

        if (timeSlotInfos.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.TIMESLOT);

        return timeSlotInfos;
    }

    @Override
    public List<TimeSlotInfo> timeSlotsOfDoctor(String doctorId)
    {
        doctorService.findById(doctorId);

        List<TimeSlotInfo> timeSlotInfos = timeSlotInfoRepository.findAllByDoctorId(doctorId);

        if (timeSlotInfos.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.TIMESLOT);

        return timeSlotInfos;
    }


    @Override
    public TimeSlotInfo getById(String id) {
        return timeSlotInfoRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.TIMESLOT));
    }

    @Override
    public TimeSlotInfo update(String id, TimeSlotInfoRequest request) {
         TimeSlotInfo existingSlotInfo = timeSlotInfoRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.TIMESLOT));

         request.validate();

         Doctor doctor = existingSlotInfo.getDoctor();

         boolean exists = timeSlotInfoRepository.existsOverlappingSlotExcludingId(doctor.getId(),
                                                                                  request.getDate(),
                                                                                  request.getStartTime(),
                                                                                  request.getEndTime(),
                                                                                  id);

         if (exists)
             throw new AlreadyPresentException(Message.DOCTOR+Message.TAB+Message.ALREADY+
                     Message.TAB+Message.HAS+Message.TAB+Message.THIS+
                     Message.TAB+Message.TIMESLOT+Message.DOT);

         if (request.getBufferTime() == null || request.getBufferTime() <= 0)
             request.setBufferTime(medilabConfig.getDefaultBufferTime());

         existingSlotInfo.setDate(request.getDate());
         existingSlotInfo.setStartTime(request.getStartTime());
         existingSlotInfo.setEndTime(request.getEndTime());
         existingSlotInfo.setPerSlotTime(request.getPerSlotTime());
         existingSlotInfo.setBufferTime(request.getBufferTime());

         // removing old doctor slots
         existingSlotInfo.getSlots().forEach(slot -> doctorSlotsService.delete(slot.getId()));

         List<DoctorSlots> newSlots = generateDoctorSlots(existingSlotInfo);
         doctorSlotsService.saveAll(newSlots);

         existingSlotInfo.setSlots(newSlots);
         existingSlotInfo.setTotalSlots(newSlots.size());
         return timeSlotInfoRepository.save(existingSlotInfo);
    }


    private List<DoctorSlots> generateDoctorSlots(TimeSlotInfo info)
    {
        List<DoctorSlots> slots = new ArrayList<>();

        LocalTime currentStart = info.getStartTime().plusMinutes(info.getBufferTime());
        LocalTime slotEnd = currentStart.plusMinutes(info.getPerSlotTime());

        while (!slotEnd.isAfter(info.getEndTime()))
        {
            // making  slots
            DoctorSlots slot = new DoctorSlots();
            slot.setId(IdGenerator.generateId());
            slot.setIsActive(Message.TRUE);
            slot.setDeleted(Message.FALSE);
            slot.setBeginTime(currentStart);
            slot.setEndTime(slotEnd);
            slot.setTimeSlotInfo(info);

            slots.add(slot);

            // logic for nect slot
            currentStart = slotEnd.plusMinutes(info.getBufferTime());
            slotEnd = currentStart.plusMinutes(info.getPerSlotTime());
        }

        return slots;
    }

    @Override
    public TimeSlotInfo timeSlotInfoStatus(String id) {
        TimeSlotInfo existingSlotInfo = timeSlotInfoRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.TIMESLOT));

        existingSlotInfo.setIsActive(existingSlotInfo.getIsActive() ? Message.FALSE:Message.TRUE);
       return timeSlotInfoRepository.save(existingSlotInfo);
    }

    @Override
    public String delete(String id)
    {
        // 1. Fetch TimeSlotInfo or throw exception if not found
        TimeSlotInfo timeSlotInfo = timeSlotInfoRepository.findById(id)
                .orElseThrow(() -> NotFoundException.getExceptionWithDesc(Message.TIMESLOT));

        Doctor doctor = timeSlotInfo.getDoctor();
        String subject = "Appointment Cancellation";

        // 2. Process slots that have an appointment
        timeSlotInfo.getSlots().stream()
                .map(DoctorSlots::getAppointment)          // Get Appointment from each slot
                .filter(Objects::nonNull)                  // Only non-null appointments
                .forEach(appointment ->
                {
                    Patient patient = appointment.getPatient();

                    if (patient != null)
                    {
                        // Prepare cancellation message
                        String patientMessage = "Dear " + patient.getName() +
                                ",\nYour appointment with Dr. " + doctor.getName() +
                                " has been cancelled due to some personal issues.\n\n" +
                                "Sorry for the inconvenience.\n\nRegards,\nMedilab";

                        // Send email
                        emailService.sendAppointmentEmail(patient.getEmail(), subject, patientMessage);

                        // Mark patient & appointment as deleted
                        appointment.setStatus("Cancelled");
                        appointment.setDeleted(Message.TRUE);
                    }
                });

        // 3. Mark all doctor slots as deleted
        timeSlotInfo.getSlots().forEach(slot -> slot.setDeleted(Message.TRUE));

        // 4. Delete the TimeSlotInfo record
        timeSlotInfo.setDeleted(Message.TRUE);

        //  Save to persist all soft delete changes
        timeSlotInfoRepository.save(timeSlotInfo);

        return Message.TIMESLOT + Message.TAB
                + Message.DELETED + Message.TAB
                + Message.SUCCESSFULLY + Message.DOT;
    }


    @Override
    public List<TimeSlotInfo> getAllDoctorTimeSlotByDate(String doctorId,LocalDate date) {
        doctorService.findById(doctorId);

        List<TimeSlotInfo> timeSlotInfos = timeSlotInfoRepository.findAllByDoctorIdAndDate(doctorId,date);

        if (timeSlotInfos.isEmpty())
            throw NotFoundException.getExceptionWithDesc(Message.TIMESLOT);

        return timeSlotInfos;
    }
}
