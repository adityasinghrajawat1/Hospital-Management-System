package com.ms.enums;

import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;

import java.util.Arrays;

public enum Gender
{
    MALE("Male"),
    FEMALE("Female"),
    OTHERS("Others");

    private final String value;

    Gender(String value) {this.value = value;}
    public String getValue(){return value;}

    public static void validate(String s)
    {
        Boolean isValid =  Arrays.stream(Gender.values())
                .anyMatch(as -> as.getValue().equalsIgnoreCase(s));

        if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.GENDER+Message.DOT);
    }

    public static Gender fromString(String name)
    {
        return Arrays.stream(Gender.values())
                .filter(s -> s.getValue().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.GENDER+Message.DOT));
    }
}
