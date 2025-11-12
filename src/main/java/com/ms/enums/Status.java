package com.ms.enums;

import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;

import java.util.Arrays;

public enum Status
{
    SCHEDULED("Scheduled"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");

    private final String value;

    Status(String value) {this.value = value;}
    public String getValue(){return value;}

    public static void validate(String s)
    {
        Boolean isValid =  Arrays.stream(Status.values())
                .anyMatch(as -> as.getValue().equalsIgnoreCase(s));

        if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.STATUS+Message.DOT);
    }

    public static Status fromString(String name)
    {
        return Arrays.stream(Status.values())
                .filter(s -> s.getValue().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.STATUS+Message.DOT));
    }
}
