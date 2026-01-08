package com.jenkins.demo.service;

import com.jenkins.demo.model.Priority;
import com.jenkins.demo.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TaskService class
 * These tests will be run during Jenkins build
 */
@DisplayName("TaskService Tests")
class TaskServiceTest {
    
    private TaskService taskService;
    
    @BeforeEach
    void setUp() {
        taskService = new TaskService();
    }
    
    @Test
    @DisplayName("Should create a task with all properties")
    void testCreateTask() {
        // Arrange
        String title = "Test Task";
        String description = "Test Description";
        Priority priority = Priority.HIGH;
        
        // Act
        Task task = taskService.createTask(title, description, priority);
        
        // Assert
        assertNotNull(task);
        assertEquals(1, task.getId());
        assertEquals(title, task.getTitle());
        assertEquals(description, task.getDescription());
        assertEquals(priority, task.getPriority());
        assertFalse(task.isCompleted());
    }
    
    @Test
    @DisplayName("Should create task with default MEDIUM priority")
    void testCreateTaskWithDefaultPriority() {
        // Act
        Task task = taskService.createTask("Test Task", "Description");
        
        // Assert
        assertEquals(Priority.MEDIUM, task.getPriority());
    }
    
    @Test
    @DisplayName("Should throw exception for null title")
    void testCreateTaskWithNullTitle() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(null, "Description", Priority.HIGH);
        });
    }
    
    @Test
    @DisplayName("Should throw exception for empty title")
    void testCreateTaskWithEmptyTitle() {
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask("   ", "Description", Priority.HIGH);
        });
    }
    
    @Test
    @DisplayName("Should get all tasks")
    void testGetAllTasks() {
        // Arrange
        taskService.createTask("Task 1", "Desc 1", Priority.LOW);
        taskService.createTask("Task 2", "Desc 2", Priority.MEDIUM);
        taskService.createTask("Task 3", "Desc 3", Priority.HIGH);
        
        // Act
        List<Task> tasks = taskService.getAllTasks();
        
        // Assert
        assertEquals(3, tasks.size());
    }
    
    @Test
    @DisplayName("Should get task by ID")
    void testGetTaskById() {
        // Arrange
        Task created = taskService.createTask("Find Me", "Description", Priority.HIGH);
        
        // Act
        Optional<Task> found = taskService.getTaskById(created.getId());
        
        // Assert
        assertTrue(found.isPresent());
        assertEquals("Find Me", found.get().getTitle());
    }
    
    @Test
    @DisplayName("Should return empty optional for non-existent ID")
    void testGetTaskByIdNotFound() {
        // Act
        Optional<Task> found = taskService.getTaskById(999);
        
        // Assert
        assertFalse(found.isPresent());
    }
    
    @Test
    @DisplayName("Should complete a task")
    void testCompleteTask() {
        // Arrange
        Task task = taskService.createTask("Complete Me", "Description", Priority.HIGH);
        
        // Act
        boolean result = taskService.completeTask(task.getId());
        
        // Assert
        assertTrue(result);
        assertTrue(taskService.getTaskById(task.getId()).get().isCompleted());
    }
    
    @Test
    @DisplayName("Should return false when completing non-existent task")
    void testCompleteNonExistentTask() {
        // Act
        boolean result = taskService.completeTask(999);
        
        // Assert
        assertFalse(result);
    }
    
    @Test
    @DisplayName("Should delete a task")
    void testDeleteTask() {
        // Arrange
        Task task = taskService.createTask("Delete Me", "Description", Priority.LOW);
        assertEquals(1, taskService.getTotalTaskCount());
        
        // Act
        boolean result = taskService.deleteTask(task.getId());
        
        // Assert
        assertTrue(result);
        assertEquals(0, taskService.getTotalTaskCount());
    }
    
    @Test
    @DisplayName("Should return false when deleting non-existent task")
    void testDeleteNonExistentTask() {
        // Act
        boolean result = taskService.deleteTask(999);
        
        // Assert
        assertFalse(result);
    }
    
    @Test
    @DisplayName("Should get completed tasks")
    void testGetCompletedTasks() {
        // Arrange
        taskService.createTask("Task 1", "Desc", Priority.HIGH);
        Task task2 = taskService.createTask("Task 2", "Desc", Priority.MEDIUM);
        taskService.createTask("Task 3", "Desc", Priority.LOW);
        taskService.completeTask(task2.getId());
        
        // Act
        List<Task> completed = taskService.getCompletedTasks();
        
        // Assert
        assertEquals(1, completed.size());
        assertEquals("Task 2", completed.get(0).getTitle());
    }
    
    @Test
    @DisplayName("Should get pending tasks")
    void testGetPendingTasks() {
        // Arrange
        taskService.createTask("Task 1", "Desc", Priority.HIGH);
        Task task2 = taskService.createTask("Task 2", "Desc", Priority.MEDIUM);
        taskService.createTask("Task 3", "Desc", Priority.LOW);
        taskService.completeTask(task2.getId());
        
        // Act
        List<Task> pending = taskService.getPendingTasks();
        
        // Assert
        assertEquals(2, pending.size());
    }
    
    @Test
    @DisplayName("Should get tasks by priority")
    void testGetTasksByPriority() {
        // Arrange
        taskService.createTask("High 1", "Desc", Priority.HIGH);
        taskService.createTask("High 2", "Desc", Priority.HIGH);
        taskService.createTask("Medium", "Desc", Priority.MEDIUM);
        taskService.createTask("Low", "Desc", Priority.LOW);
        
        // Act
        List<Task> highPriority = taskService.getTasksByPriority(Priority.HIGH);
        
        // Assert
        assertEquals(2, highPriority.size());
    }
    
    @Test
    @DisplayName("Should update task details")
    void testUpdateTask() {
        // Arrange
        Task task = taskService.createTask("Original", "Original Desc", Priority.LOW);
        
        // Act
        boolean result = taskService.updateTask(task.getId(), "Updated", "Updated Desc", Priority.HIGH);
        
        // Assert
        assertTrue(result);
        Task updated = taskService.getTaskById(task.getId()).get();
        assertEquals("Updated", updated.getTitle());
        assertEquals("Updated Desc", updated.getDescription());
        assertEquals(Priority.HIGH, updated.getPriority());
    }
    
    @Test
    @DisplayName("Should calculate correct task counts")
    void testTaskCounts() {
        // Arrange
        taskService.createTask("Task 1", "Desc", Priority.HIGH);
        taskService.createTask("Task 2", "Desc", Priority.HIGH);
        Task task3 = taskService.createTask("Task 3", "Desc", Priority.MEDIUM);
        taskService.completeTask(task3.getId());
        
        // Assert
        assertEquals(3, taskService.getTotalTaskCount());
        assertEquals(1, taskService.getCompletedTaskCount());
        assertEquals(2, taskService.getPendingTaskCount());
        assertEquals(2, taskService.getTaskCountByPriority(Priority.HIGH));
    }
    
    @Test
    @DisplayName("Should calculate completion rate")
    void testCompletionRate() {
        // Arrange
        Task task1 = taskService.createTask("Task 1", "Desc", Priority.HIGH);
        taskService.createTask("Task 2", "Desc", Priority.MEDIUM);
        taskService.completeTask(task1.getId());
        
        // Act
        double rate = taskService.getCompletionRate();
        
        // Assert
        assertEquals(50.0, rate, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0% completion rate for empty list")
    void testCompletionRateEmpty() {
        // Act
        double rate = taskService.getCompletionRate();
        
        // Assert
        assertEquals(0.0, rate, 0.01);
    }
    
    @Test
    @DisplayName("Should search tasks by title")
    void testSearchByTitle() {
        // Arrange
        taskService.createTask("Setup Jenkins", "Desc", Priority.HIGH);
        taskService.createTask("Configure Pipeline", "Desc", Priority.MEDIUM);
        taskService.createTask("Jenkins Testing", "Desc", Priority.LOW);
        
        // Act
        List<Task> results = taskService.searchByTitle("jenkins");
        
        // Assert
        assertEquals(2, results.size());
    }
    
    @Test
    @DisplayName("Should return empty list for blank search")
    void testSearchByTitleBlank() {
        // Arrange
        taskService.createTask("Task 1", "Desc", Priority.HIGH);
        
        // Act
        List<Task> results = taskService.searchByTitle("  ");
        
        // Assert
        assertTrue(results.isEmpty());
    }
    
    @Test
    @DisplayName("Should get high priority pending tasks")
    void testGetHighPriorityPendingTasks() {
        // Arrange
        taskService.createTask("High 1", "Desc", Priority.HIGH);
        Task high2 = taskService.createTask("High 2", "Desc", Priority.HIGH);
        taskService.createTask("Medium", "Desc", Priority.MEDIUM);
        taskService.completeTask(high2.getId());
        
        // Act
        List<Task> results = taskService.getHighPriorityPendingTasks();
        
        // Assert
        assertEquals(1, results.size());
        assertEquals("High 1", results.get(0).getTitle());
    }
    
    @Test
    @DisplayName("Should clear all tasks")
    void testClearAllTasks() {
        // Arrange
        taskService.createTask("Task 1", "Desc", Priority.HIGH);
        taskService.createTask("Task 2", "Desc", Priority.MEDIUM);
        assertEquals(2, taskService.getTotalTaskCount());
        
        // Act
        taskService.clearAllTasks();
        
        // Assert
        assertEquals(0, taskService.getTotalTaskCount());
    }
    
    @Test
    @DisplayName("Should assign sequential IDs")
    void testSequentialIds() {
        // Act
        Task task1 = taskService.createTask("Task 1", "Desc", Priority.HIGH);
        Task task2 = taskService.createTask("Task 2", "Desc", Priority.MEDIUM);
        Task task3 = taskService.createTask("Task 3", "Desc", Priority.LOW);
        
        // Assert
        assertEquals(1, task1.getId());
        assertEquals(2, task2.getId());
        assertEquals(3, task3.getId());
    }
}
