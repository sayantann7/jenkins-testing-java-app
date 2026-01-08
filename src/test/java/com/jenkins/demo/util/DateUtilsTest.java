package com.jenkins.demo.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for DateUtils class
 */
@DisplayName("DateUtils Tests")
class DateUtilsTest {
    
    @Test
    @DisplayName("Should get current date in correct format")
    void testGetCurrentDate() {
        String date = DateUtils.getCurrentDate();
        
        assertNotNull(date);
        assertTrue(date.matches("\\d{4}-\\d{2}-\\d{2}"));
    }
    
    @Test
    @DisplayName("Should get current datetime in correct format")
    void testGetCurrentDateTime() {
        String dateTime = DateUtils.getCurrentDateTime();
        
        assertNotNull(dateTime);
        assertTrue(dateTime.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}"));
    }
    
    @Test
    @DisplayName("Should format LocalDateTime correctly")
    void testFormatDateTime() {
        LocalDateTime dateTime = LocalDateTime.of(2024, 3, 15, 10, 30, 45);
        
        String formatted = DateUtils.formatDateTime(dateTime);
        
        assertEquals("2024-03-15 10:30:45", formatted);
    }
    
    @Test
    @DisplayName("Should return N/A for null datetime")
    void testFormatDateTimeNull() {
        assertEquals("N/A", DateUtils.formatDateTime(null));
    }
    
    @Test
    @DisplayName("Should format LocalDate correctly")
    void testFormatDate() {
        LocalDate date = LocalDate.of(2024, 3, 15);
        
        String formatted = DateUtils.formatDate(date);
        
        assertEquals("2024-03-15", formatted);
    }
    
    @Test
    @DisplayName("Should return N/A for null date")
    void testFormatDateNull() {
        assertEquals("N/A", DateUtils.formatDate(null));
    }
    
    @Test
    @DisplayName("Should calculate days between dates")
    void testDaysBetween() {
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end = LocalDate.of(2024, 1, 10);
        
        long days = DateUtils.daysBetween(start, end);
        
        assertEquals(9, days);
    }
    
    @Test
    @DisplayName("Should return 0 for null dates in daysBetween")
    void testDaysBetweenNull() {
        assertEquals(0, DateUtils.daysBetween(null, LocalDate.now()));
        assertEquals(0, DateUtils.daysBetween(LocalDate.now(), null));
        assertEquals(0, DateUtils.daysBetween(null, null));
    }
    
    @Test
    @DisplayName("Should correctly identify today")
    void testIsToday() {
        assertTrue(DateUtils.isToday(LocalDate.now()));
        assertFalse(DateUtils.isToday(LocalDate.now().minusDays(1)));
        assertFalse(DateUtils.isToday(null));
    }
    
    @Test
    @DisplayName("Should correctly identify past dates")
    void testIsPast() {
        assertTrue(DateUtils.isPast(LocalDate.now().minusDays(1)));
        assertFalse(DateUtils.isPast(LocalDate.now()));
        assertFalse(DateUtils.isPast(LocalDate.now().plusDays(1)));
        assertFalse(DateUtils.isPast(null));
    }
    
    @Test
    @DisplayName("Should correctly identify future dates")
    void testIsFuture() {
        assertTrue(DateUtils.isFuture(LocalDate.now().plusDays(1)));
        assertFalse(DateUtils.isFuture(LocalDate.now()));
        assertFalse(DateUtils.isFuture(LocalDate.now().minusDays(1)));
        assertFalse(DateUtils.isFuture(null));
    }
    
    @Test
    @DisplayName("Should return Unknown for null in getTimeAgo")
    void testGetTimeAgoNull() {
        assertEquals("Unknown", DateUtils.getTimeAgo(null));
    }
    
    @Test
    @DisplayName("Should return Just now for recent time")
    void testGetTimeAgoJustNow() {
        String result = DateUtils.getTimeAgo(LocalDateTime.now());
        assertEquals("Just now", result);
    }
}
