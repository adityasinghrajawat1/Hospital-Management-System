package com.ms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;

@SuperBuilder
@Inheritance
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE MEDICALRECORD SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class  MedicalRecord extends AbstractPersistable implements Serializable
{
    private String diagnosis;
    private String prescriptions;
    private String testResults;
    private String treatmentDetails;

    @OneToOne
    private Appointment appointment;

    @ManyToOne
    @JoinColumn(name = "Patient_Id")
    private Patient patient;
}
/*
    diagnosis :
    prescriptions :

    testResult = enum :
    treatmentDetails :

    Linked to both Appointment and Patient.

    Contains detailed treatment and medical data.
 */
