package com.jenkins.demo.service;

import com.jenkins.demo.model.Task;
import com.jenkins.demo.model.Priority;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service class for managing tasks
 * Contains business logic for task operations
 */
public class TaskService {
    
    private final List<Task> tasks;
    private int nextId;
    
    public TaskService() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }
    
    /**
     * Create a new task
     */
    public Task createTask(String title, String description, Priority priority) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be null or empty");
        }
        
        Task task = new Task(nextId++, title.trim(), description, priority);
        tasks.add(task);
        return task;
    }
    
    /**
     * Create a new task with default MEDIUM priority
     */
    public Task createTask(String title, String description) {
        return createTask(title, description, Priority.MEDIUM);
    }
    
    /**
     * Get all tasks
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    /**
     * Get task by ID
     */
    public Optional<Task> getTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
    }
    
    /**
     * Get all completed tasks
     */
    public List<Task> getCompletedTasks() {
        return tasks.stream()
                .filter(Task::isCompleted)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all pending (not completed) tasks
     */
    public List<Task> getPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted())
                .collect(Collectors.toList());
    }
    
    /**
     * Get tasks by priority
     */
    public List<Task> getTasksByPriority(Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }
    
    /**
     * Mark a task as complete
     */
    public boolean completeTask(int id) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            taskOpt.get().complete();
            return true;
        }
        return false;
    }
    
    /**
     * Delete a task by ID
     */
    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }
    
    /**
     * Update task details
     */
    public boolean updateTask(int id, String title, String description, Priority priority) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            if (title != null && !title.trim().isEmpty()) {
                task.setTitle(title.trim());
            }
            task.setDescription(description);
            if (priority != null) {
                task.setPriority(priority);
            }
            return true;
        }
        return false;
    }
    
    /**
     * Get total number of tasks
     */
    public int getTotalTaskCount() {
        return tasks.size();
    }
    
    /**
     * Get number of completed tasks
     */
    public int getCompletedTaskCount() {
        return (int) tasks.stream().filter(Task::isCompleted).count();
    }
    
    /**
     * Get number of pending tasks
     */
    public int getPendingTaskCount() {
        return (int) tasks.stream().filter(task -> !task.isCompleted()).count();
    }
    
    /**
     * Get number of tasks by priority
     */
    public int getTaskCountByPriority(Priority priority) {
        return (int) tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .count();
    }
    
    /**
     * Calculate completion rate as percentage
     */
    public double getCompletionRate() {
        if (tasks.isEmpty()) {
            return 0.0;
        }
        return (double) getCompletedTaskCount() / getTotalTaskCount() * 100;
    }
    
    /**
     * Search tasks by title (case-insensitive)
     */
    public List<Task> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String lowerKeyword = keyword.toLowerCase();
        return tasks.stream()
                .filter(task -> task.getTitle().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }
    
    /**
     * Get high priority pending tasks
     */
    public List<Task> getHighPriorityPendingTasks() {
        return tasks.stream()
                .filter(task -> !task.isCompleted() && task.getPriority() == Priority.HIGH)
                .collect(Collectors.toList());
    }
    
    /**
     * Clear all tasks
     */
    public void clearAllTasks() {
        tasks.clear();
        nextId = 1;
    }
}
