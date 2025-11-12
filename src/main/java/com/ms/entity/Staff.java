package com.ms.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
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
@SQLDelete(sql = "UPDATE STAFF SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Staff extends AbstractPersistable implements Serializable
{
    private String name;
    private String role;
    private String department;
    private String contact;
    private String email;
    private LocalDate joinDate;
}
/*
    role = Nurse, Receptionist, Admin

    Represents non-doctor hospital employees.
    Role-based filtering possible.
 */
