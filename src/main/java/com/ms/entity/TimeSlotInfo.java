package com.ms.entity;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE TIME_SLOT_INFO SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class TimeSlotInfo extends AbstractPersistable implements Serializable
{
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Integer perSlotTime;
    private Integer totalSlots;

    private Integer bufferTime;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToMany(mappedBy = "timeSlotInfo", cascade = CascadeType.ALL)
    private List<DoctorSlots> slots;
}
