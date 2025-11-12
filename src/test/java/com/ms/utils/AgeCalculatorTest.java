package com.ms.utils;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class AgeCalculatorTest {

    @Test
    void testCalculateAge_forValidDate() {
        LocalDate dob = LocalDate.now().minusYears(25).minusDays(10);
        Integer age = AgeCalculator.calculateAge(dob);
        assertEquals(25, age);
    }

    @Test
    void testCalculateAge_forToday() {
        LocalDate dob = LocalDate.now();
        Integer age = AgeCalculator.calculateAge(dob);
        assertEquals(0, age);
    }

    @Test
    void testCalculateAge_forFutureDate() {
        LocalDate futureDob = LocalDate.now().plusYears(1);
        Integer age = AgeCalculator.calculateAge(futureDob);
        assertTrue(age < 0, "Age should be negative for a future date");
    }
}
