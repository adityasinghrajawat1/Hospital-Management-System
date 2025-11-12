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
@SQLDelete(sql = "UPDATE BED SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Bed extends AbstractPersistable implements Serializable
{
    private String bedNumber;
    private boolean occupied;

    @ManyToOne
    @JoinColumn(name = "Room_Id")
    private Room room;

    @OneToOne
    private Patient patient;
}

/*
    Beds are assigned to rooms and optionally to patients.
    Room has multiple beds.
 */