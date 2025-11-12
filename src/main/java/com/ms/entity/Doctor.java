package com.ms.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.util.List;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE DOCTOR SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Doctor extends AbstractPersistable implements Serializable
{
    private String name;
    private String designation;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String contact;

    @Lob
    private String description;

    private Integer age;
    private Double experience;
    private Integer consultancyFee;

    @Lob
    @Column(unique = true)
    private String twitter;

    @Lob
    @Column(unique = true)
    private String facebook;

    @Lob
    @Column(unique = true)
    private String instagram;

    @Lob
    @Column(unique = true)
    private String linkedIn;

    private String image;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<TimeSlotInfo> timeSlotInfos;
}

/*

    availabilityStatus : Available,On Leave

    specialization : Gynecology,Pediatrics,Dermatology,Orthopedics,Neurology ,Cardiology

    department : Emergency Department (ER), Outpatient Department (OPD), Intensive Care Unit (ICU)
                General Medicine Department, Surgery Department, Radiology Department

    Stores doctor’s profile, department, specialization.
    Relationships:
    One doctor can handle many appointments.

 */