package com.ms.utils;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IdGeneratorTest {

    @Test
    void testGenerateId_NotNullOrEmpty() {
        String id = IdGenerator.generateId();
        assertNotNull(id, "Generated ID should not be null");
        assertFalse(id.isEmpty(), "Generated ID should not be empty");
    }

    @Test
    void testGenerateId_LengthIs10() {
        String id = IdGenerator.generateId();
        assertEquals(10, id.length(), "Generated ID should be 10 characters long");
    }

    @Test
    void testGenerateId_Uniqueness() {
        String id1 = IdGenerator.generateId();
        String id2 = IdGenerator.generateId();
        assertNotEquals(id1, id2, "Two generated IDs should be different");
    }
}
