package com.ms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.time.LocalDate;

@SuperBuilder
@Inheritance
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE APPOINTMENT SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Appointment extends AbstractPersistable implements Serializable
{
    private LocalDate appointmentDate;

    private String status;

    private String purpose;

    @ManyToOne
    @JoinColumn(name = "Patient_Id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "Doctor_Id")
    private Doctor doctor;

    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL)
    private MedicalRecord medicalRecord;

    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL)
    private Bill bill;

    @OneToOne
    private DoctorSlots doctorSlot;
}

/*

    status : Scheduled, Completed, Cancelled

    Links a patient with a doctor at a specific time.
    Each appointment may have one medical record and one bill.
 */
