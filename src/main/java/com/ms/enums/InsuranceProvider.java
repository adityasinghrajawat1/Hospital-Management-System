package com.ms.enums;

import com.ms.constant.Message;
import com.ms.exception.InvalidTypeException;

import java.util.Arrays;

public enum InsuranceProvider
{
    //Star Health Insurance, LIC Health Plus, UnitedHealthcare, ICICI Lombard
    STARHEALTH("Star Health"),
    LICHEALTHPLUS("LIC Health Plus"),
    UNITEDHEALTHCARE("United Health Care"),
    ICICILOMBARD("ICICI Lombard");

    private final String value;

    InsuranceProvider(String value) {this.value = value;}
    public String getValue() {return value;}

    public static void validate(String isp)
    {
        Boolean isValid =  Arrays.stream(InsuranceProvider.values())
                .anyMatch(as -> as.getValue().equalsIgnoreCase(isp));

        if (!isValid)
            throw new InvalidTypeException(Message.INVALID+Message.TAB+Message.INSPROVIDER+Message.DOT);
    }

    public static InsuranceProvider fromString(String name)
    {
        return Arrays.stream(InsuranceProvider.values())
                .filter(s -> s.getValue().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new InvalidTypeException(Message.INVALID+Message.TAB+Message.INSPROVIDER+Message.DOT));
    }
}
