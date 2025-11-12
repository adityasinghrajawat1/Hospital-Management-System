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
@SQLDelete(sql = "UPDATE BILL SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Bill  extends AbstractPersistable implements Serializable
{
    private LocalDate billingDate;
    private Double amount;
    private String paymentStatus;
    private String paymentMode;
    private String insuranceClaimStatus;

    @OneToOne
    private Appointment appointment;

    @ManyToOne
    @JoinColumn(name = "Patient_Id")
    private Patient patient;
}

/*
    paymentStatus =  Paid, Unpaid, Pending
    paymentMode = Cash, Card, Insurance
    InsuranceClaimStatus =  SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, NOT_APPLICABLE

    Generated per appointment.
    Can be linked to insurance claims.
    Related to both appointment and patient.
 */
