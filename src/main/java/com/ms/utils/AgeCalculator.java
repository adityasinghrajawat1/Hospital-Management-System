package com.ms.utils;

import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator
{
    public static Integer calculateAge(LocalDate dob)
    {
        LocalDate today = LocalDate.now();
        return Period.between(dob, today).getYears();
    }
}
