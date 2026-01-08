package com.jenkins.demo.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for StringUtils class
 */
@DisplayName("StringUtils Tests")
class StringUtilsTest {
    
    @Test
    @DisplayName("Should check isEmpty correctly")
    void testIsEmpty() {
        assertTrue(StringUtils.isEmpty(null));
        assertTrue(StringUtils.isEmpty(""));
        assertFalse(StringUtils.isEmpty(" "));
        assertFalse(StringUtils.isEmpty("test"));
    }
    
    @Test
    @DisplayName("Should check isBlank correctly")
    void testIsBlank() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("test"));
        assertFalse(StringUtils.isBlank(" test "));
    }
    
    @Test
    @DisplayName("Should check isNotEmpty correctly")
    void testIsNotEmpty() {
        assertFalse(StringUtils.isNotEmpty(null));
        assertFalse(StringUtils.isNotEmpty(""));
        assertTrue(StringUtils.isNotEmpty(" "));
        assertTrue(StringUtils.isNotEmpty("test"));
    }
    
    @Test
    @DisplayName("Should check isNotBlank correctly")
    void testIsNotBlank() {
        assertFalse(StringUtils.isNotBlank(null));
        assertFalse(StringUtils.isNotBlank(""));
        assertFalse(StringUtils.isNotBlank("   "));
        assertTrue(StringUtils.isNotBlank("test"));
    }
    
    @Test
    @DisplayName("Should truncate string correctly")
    void testTruncate() {
        assertEquals("Hello...", StringUtils.truncate("Hello World", 8));
        assertEquals("Hello", StringUtils.truncate("Hello", 10));
        assertEquals("Hel", StringUtils.truncate("Hello", 3));
        assertNull(StringUtils.truncate(null, 5));
    }
    
    @Test
    @DisplayName("Should capitalize correctly")
    void testCapitalize() {
        assertEquals("Hello", StringUtils.capitalize("hello"));
        assertEquals("Hello", StringUtils.capitalize("HELLO"));
        assertEquals("H", StringUtils.capitalize("h"));
        assertEquals("", StringUtils.capitalize(""));
        assertNull(StringUtils.capitalize(null));
    }
    
    @Test
    @DisplayName("Should convert to title case correctly")
    void testToTitleCase() {
        assertEquals("Hello World", StringUtils.toTitleCase("hello world"));
        assertEquals("Hello World", StringUtils.toTitleCase("HELLO WORLD"));
        assertEquals("Hello", StringUtils.toTitleCase("hello"));
        assertEquals("", StringUtils.toTitleCase(""));
        assertNull(StringUtils.toTitleCase(null));
    }
    
    @Test
    @DisplayName("Should pad left correctly")
    void testPadLeft() {
        assertEquals("00123", StringUtils.padLeft("123", 5, '0'));
        assertEquals("12345", StringUtils.padLeft("12345", 5, '0'));
        assertEquals("123456", StringUtils.padLeft("123456", 5, '0'));
        assertEquals("00000", StringUtils.padLeft("", 5, '0'));
        assertEquals("00000", StringUtils.padLeft(null, 5, '0'));
    }
    
    @Test
    @DisplayName("Should pad right correctly")
    void testPadRight() {
        assertEquals("123--", StringUtils.padRight("123", 5, '-'));
        assertEquals("12345", StringUtils.padRight("12345", 5, '-'));
        assertEquals("123456", StringUtils.padRight("123456", 5, '-'));
    }
    
    @Test
    @DisplayName("Should reverse string correctly")
    void testReverse() {
        assertEquals("olleh", StringUtils.reverse("hello"));
        assertEquals("", StringUtils.reverse(""));
        assertNull(StringUtils.reverse(null));
    }
    
    @Test
    @DisplayName("Should count occurrences correctly")
    void testCountOccurrences() {
        assertEquals(3, StringUtils.countOccurrences("abcabc abc", "abc"));
        assertEquals(0, StringUtils.countOccurrences("hello", "xyz"));
        assertEquals(0, StringUtils.countOccurrences(null, "test"));
        assertEquals(0, StringUtils.countOccurrences("test", null));
        assertEquals(0, StringUtils.countOccurrences("test", ""));
    }
}
