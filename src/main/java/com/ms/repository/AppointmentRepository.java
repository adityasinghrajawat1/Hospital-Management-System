package com.ms.repository;

import com.ms.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment,String> {


    Boolean existsByDoctorSlot_Id(String slotId);

    List<Appointment> findByAppointmentDateAndStatus(LocalDate date, String status);

}
