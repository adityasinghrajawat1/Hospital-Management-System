package com.ms.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.time.LocalTime;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE doctor_slots SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class DoctorSlots extends AbstractPersistable implements Serializable
{

    LocalTime beginTime;

    LocalTime endTime;

    @ManyToOne
    @JoinColumn(name = "timeSlotInfo_id")
    private TimeSlotInfo timeSlotInfo;

    @OneToOne(mappedBy = "doctorSlot",cascade = CascadeType.ALL)
    private Appointment appointment;
}
