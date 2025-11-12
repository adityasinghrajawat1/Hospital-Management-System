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
import java.util.List;

@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE DEPARTMENT SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class Department extends AbstractPersistable implements Serializable
{
        @Column(unique = true)
        private String name;

        @Lob
        private String description;

        @Lob
        private String imagePath;

        @OneToMany(mappedBy = "department",cascade = CascadeType.ALL)
        private List<Doctor> doctors;

}
