package com.ms.enums;

import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;


import java.util.Arrays;

public enum DepartmentName
{
    GYNECOLOGY("Gynecology"),
    PEDIATRICS("Pediatrics"),
    CARDIOLOGY("Cardiology"),
    NEUROLOGY("Neurology"),
    ORTHOPEDICS("Orthopedics"),
    DERMATOLOGY("Dermatology"),
    DENTIST("Dentist"),
    GASTROENTEROLOGISTS("Gastroenterologists");

    private final String displayName;

    DepartmentName(String displayName) {this.displayName = displayName;}
    public String getDisplayName() {return displayName;}

    public static void validate(String s)
    {
        Boolean isValid = Arrays.stream(DepartmentName.values())
                .anyMatch(d -> d.getDisplayName().equalsIgnoreCase(s));

        if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.DEPARTMENT+Message.TAB+Message.NAME+Message.DOT);
    }

    public static DepartmentName fromString(String name)
    {
        return Arrays.stream(DepartmentName.values())
                .filter(d -> d.getDisplayName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.DEPARTMENT+Message.TAB+Message.NAME+Message.DOT));
    }
}
