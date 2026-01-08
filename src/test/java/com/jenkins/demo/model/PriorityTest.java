package com.jenkins.demo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Priority enum
 */
@DisplayName("Priority Enum Tests")
class PriorityTest {
    
    @Test
    @DisplayName("Should have correct values")
    void testPriorityValues() {
        assertEquals(1, Priority.LOW.getValue());
        assertEquals(2, Priority.MEDIUM.getValue());
        assertEquals(3, Priority.HIGH.getValue());
    }
    
    @Test
    @DisplayName("Should have correct display names")
    void testPriorityDisplayNames() {
        assertEquals("Low", Priority.LOW.getDisplayName());
        assertEquals("Medium", Priority.MEDIUM.getDisplayName());
        assertEquals("High", Priority.HIGH.getDisplayName());
    }
    
    @Test
    @DisplayName("Should convert from value correctly")
    void testFromValue() {
        assertEquals(Priority.LOW, Priority.fromValue(1));
        assertEquals(Priority.MEDIUM, Priority.fromValue(2));
        assertEquals(Priority.HIGH, Priority.fromValue(3));
    }
    
    @Test
    @DisplayName("Should return MEDIUM for unknown value")
    void testFromValueUnknown() {
        assertEquals(Priority.MEDIUM, Priority.fromValue(0));
        assertEquals(Priority.MEDIUM, Priority.fromValue(99));
        assertEquals(Priority.MEDIUM, Priority.fromValue(-1));
    }
    
    @Test
    @DisplayName("Should have correct toString")
    void testToString() {
        assertEquals("Low", Priority.LOW.toString());
        assertEquals("Medium", Priority.MEDIUM.toString());
        assertEquals("High", Priority.HIGH.toString());
    }
    
    @Test
    @DisplayName("Should have three priority levels")
    void testPriorityCount() {
        assertEquals(3, Priority.values().length);
    }
}
