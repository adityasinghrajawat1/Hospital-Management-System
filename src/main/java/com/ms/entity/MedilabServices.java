package com.ms.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.io.Serializable;


@SuperBuilder
@Inheritance
@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE MEDILAB_SERVICES SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class MedilabServices  extends AbstractPersistable implements Serializable
{
    @Column(unique = true)
    private String name;

    @Lob
    private String description;

    private String image;
}
