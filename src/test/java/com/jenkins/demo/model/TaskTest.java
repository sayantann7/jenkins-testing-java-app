package com.jenkins.demo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Task model class
 */
@DisplayName("Task Model Tests")
class TaskTest {
    
    @Test
    @DisplayName("Should create task with correct properties")
    void testTaskCreation() {
        // Arrange & Act
        Task task = new Task(1, "Test Task", "Test Description", Priority.HIGH);
        
        // Assert
        assertEquals(1, task.getId());
        assertEquals("Test Task", task.getTitle());
        assertEquals("Test Description", task.getDescription());
        assertEquals(Priority.HIGH, task.getPriority());
        assertFalse(task.isCompleted());
        assertNotNull(task.getCreatedAt());
        assertNull(task.getCompletedAt());
    }
    
    @Test
    @DisplayName("Should mark task as complete")
    void testCompleteTask() {
        // Arrange
        Task task = new Task(1, "Test Task", "Description", Priority.MEDIUM);
        
        // Act
        task.complete();
        
        // Assert
        assertTrue(task.isCompleted());
        assertNotNull(task.getCompletedAt());
    }
    
    @Test
    @DisplayName("Should set completed with timestamp")
    void testSetCompleted() {
        // Arrange
        Task task = new Task(1, "Test Task", "Description", Priority.MEDIUM);
        
        // Act
        task.setCompleted(true);
        
        // Assert
        assertTrue(task.isCompleted());
        assertNotNull(task.getCompletedAt());
        
        // Act - unset completed
        task.setCompleted(false);
        
        // Assert
        assertFalse(task.isCompleted());
        assertNull(task.getCompletedAt());
    }
    
    @Test
    @DisplayName("Should update task properties")
    void testSetters() {
        // Arrange
        Task task = new Task(1, "Original", "Original Desc", Priority.LOW);
        
        // Act
        task.setId(2);
        task.setTitle("Updated");
        task.setDescription("Updated Desc");
        task.setPriority(Priority.HIGH);
        
        // Assert
        assertEquals(2, task.getId());
        assertEquals("Updated", task.getTitle());
        assertEquals("Updated Desc", task.getDescription());
        assertEquals(Priority.HIGH, task.getPriority());
    }
    
    @Test
    @DisplayName("Should format creation date correctly")
    void testFormattedCreatedAt() {
        // Arrange
        Task task = new Task(1, "Test", "Desc", Priority.MEDIUM);
        
        // Act
        String formatted = task.getFormattedCreatedAt();
        
        // Assert
        assertNotNull(formatted);
        assertTrue(formatted.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}"));
    }
    
    @Test
    @DisplayName("Should have correct toString format")
    void testToString() {
        // Arrange
        Task task = new Task(1, "Test Task", "Description", Priority.HIGH);
        
        // Act
        String result = task.toString();
        
        // Assert
        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("title='Test Task'"));
        assertTrue(result.contains("priority=High")); // Priority.toString() returns displayName
        assertTrue(result.contains("completed=false"));
    }
    
    @Test
    @DisplayName("Should be equal based on ID")
    void testEquals() {
        // Arrange
        Task task1 = new Task(1, "Task 1", "Desc 1", Priority.HIGH);
        Task task2 = new Task(1, "Task 2", "Desc 2", Priority.LOW);
        Task task3 = new Task(2, "Task 1", "Desc 1", Priority.HIGH);
        
        // Assert
        assertEquals(task1, task2); // Same ID
        assertNotEquals(task1, task3); // Different ID
        assertNotEquals(task1, null);
        assertNotEquals(task1, "string");
        assertEquals(task1, task1); // Same object
    }
    
    @Test
    @DisplayName("Should have consistent hashCode")
    void testHashCode() {
        // Arrange
        Task task1 = new Task(1, "Task 1", "Desc", Priority.HIGH);
        Task task2 = new Task(1, "Task 2", "Desc", Priority.LOW);
        
        // Assert
        assertEquals(task1.hashCode(), task2.hashCode());
    }
}
