package com.ms.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE PATIENT SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Patient extends AbstractPersistable implements Serializable
{
    private String name;

    private LocalDate dob;

    private String gender;

    private Integer age;

    @Column(unique = true)
    private String contact;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String address;

    private String bloodGroup;

    private Double bodyWeight;

    private Integer height;

    private String image;


    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<MedicalRecord> medicalRecords;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Bill> bills;
}

/*

    insuranceProvider : Star Health Insurance, LIC Health Plus, UnitedHealthcare, ICICI Lombard

    Patient holds personal info, insurance, and emergency contact.
    Relationships:
    One patient can have many appointments, medical records, and bills.

*/