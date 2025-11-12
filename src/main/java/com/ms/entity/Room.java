package com.ms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;
import java.util.List;

@SuperBuilder
@Inheritance
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE ROOM SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Room extends AbstractPersistable implements Serializable
{
    private String roomNumber;
    private String type;
    private int capacity;
    private int occupiedBeds;

    @OneToMany(mappedBy = "room")
    private List<Bed> beds;
}
/*
    type = ICU, General, Private
 */
