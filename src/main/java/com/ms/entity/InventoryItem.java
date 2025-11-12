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
@SQLDelete(sql = "UPDATE INVENTORYITEM SET IS_DELETED = 1 WHERE id = ?")
@Where(clause = "IS_DELETED = false")
public class InventoryItem extends AbstractPersistable implements Serializable
{
    private String itemName;
    private String category;
    private int quantity;
    private String unit;
    private LocalDate expiryDate;
}

/*
    Manages medical stock, medicines, and equipment.
 */
