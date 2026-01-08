package com.jenkins.demo.model;

/**
 * Enum representing task priority levels
 */
public enum Priority {
    LOW(1, "Low"),
    MEDIUM(2, "Medium"),
    HIGH(3, "High");
    
    private final int value;
    private final String displayName;
    
    Priority(int value, String displayName) {
        this.value = value;
        this.displayName = displayName;
    }
    
    public int getValue() {
        return value;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Get Priority from integer value
     */
    public static Priority fromValue(int value) {
        for (Priority priority : Priority.values()) {
            if (priority.value == value) {
                return priority;
            }
        }
        return MEDIUM; // Default to MEDIUM
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}
