package com.ms.enums;


import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;

import java.util.Arrays;

public enum Specialization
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

    Specialization(String displayName) {this.displayName = displayName;}
    public String getDisplayName() {return displayName;}

    public static void validate(String s)
    {
       Boolean isValid =  Arrays.stream(Specialization.values())
                .anyMatch(as -> as.getDisplayName().equalsIgnoreCase(s));

       if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.SPECIALIZATION+Message.DOT);
    }

    public static Specialization fromString(String name)
    {
        return Arrays.stream(Specialization.values())
                .filter(s -> s.getDisplayName().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.SPECIALIZATION+Message.DOT));
    }
}
