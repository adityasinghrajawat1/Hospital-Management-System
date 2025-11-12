package com.ms.enums;

import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;

import java.util.Arrays;

public enum BloodGroup {

    APOSITIVE("A+"),
    ANEGATIVE("A-"),
    BPOSITIVE("B+"),
    BNEGATIVE("B-"),
    ABPOSITIVE("AB+"),
    ABNEGATIVE("AB-"),
    OPOSITIVE("O+"),
    ONEGATIVE("O-");

    private final String value;

    BloodGroup(String value) {this.value = value;}
    public String getValue(){return value;}

    public static void validate(String s)
    {
        Boolean isValid =  Arrays.stream(BloodGroup.values())
                .anyMatch(as -> as.getValue().equalsIgnoreCase(s));

        if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.BG+Message.DOT);
    }

    public static BloodGroup fromString(String name)
    {
        return Arrays.stream(BloodGroup.values())
                .filter(s -> s.getValue().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.BG+Message.DOT));
    }
}
