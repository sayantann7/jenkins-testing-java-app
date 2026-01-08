package com.jenkins.demo;

import com.jenkins.demo.model.Task;
import com.jenkins.demo.model.Priority;
import com.jenkins.demo.service.TaskService;
import com.jenkins.demo.util.DateUtils;

import java.util.List;
import java.util.Scanner;

/**
 * Main Application class - Task Manager CLI
 * A simple task management application for learning Jenkins CI/CD
 */
public class App {
    
    private final TaskService taskService;
    private final Scanner scanner;
    
    public App() {
        this.taskService = new TaskService();
        this.scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Task Manager Application v1.0.0");
        System.out.println("   Built with Maven for Jenkins CI/CD");
        System.out.println("========================================");
        System.out.println("Build Date: " + DateUtils.getCurrentDate());
        System.out.println();
        
        App app = new App();
        
        // If arguments provided, run in non-interactive mode
        if (args.length > 0) {
            app.handleCommandLineArgs(args);
        } else {
            app.runInteractiveMode();
        }
    }
    
    /**
     * Handle command line arguments for non-interactive mode
     */
    private void handleCommandLineArgs(String[] args) {
        String command = args[0].toLowerCase();
        
        switch (command) {
            case "demo":
                runDemo();
                break;
            case "help":
                printHelp();
                break;
            case "version":
                System.out.println("Task Manager v1.0.0");
                break;
            default:
                System.out.println("Unknown command: " + command);
                printHelp();
        }
    }
    
    /**
     * Run the application in interactive mode
     */
    private void runInteractiveMode() {
        boolean running = true;
        
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            
            String input = scanner.nextLine().trim();
            
            switch (input) {
                case "1":
                    addNewTask();
                    break;
                case "2":
                    listAllTasks();
                    break;
                case "3":
                    completeTask();
                    break;
                case "4":
                    deleteTask();
                    break;
                case "5":
                    showStatistics();
                    break;
                case "6":
                    runDemo();
                    break;
                case "0":
                    running = false;
                    System.out.println("\nThank you for using Task Manager! Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid option. Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add New Task");
        System.out.println("2. List All Tasks");
        System.out.println("3. Mark Task as Complete");
        System.out.println("4. Delete Task");
        System.out.println("5. Show Statistics");
        System.out.println("6. Run Demo");
        System.out.println("0. Exit");
        System.out.println("-----------------");
    }
    
    private void addNewTask() {
        System.out.print("\nEnter task title: ");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty!");
            return;
        }
        
        System.out.print("Enter task description (optional): ");
        String description = scanner.nextLine().trim();
        
        System.out.println("Select priority (1=LOW, 2=MEDIUM, 3=HIGH): ");
        String priorityInput = scanner.nextLine().trim();
        
        Priority priority;
        switch (priorityInput) {
            case "1":
                priority = Priority.LOW;
                break;
            case "3":
                priority = Priority.HIGH;
                break;
            default:
                priority = Priority.MEDIUM;
        }
        
        Task task = taskService.createTask(title, description, priority);
        System.out.println("\n✓ Task created successfully!");
        System.out.println("  ID: " + task.getId());
        System.out.println("  Title: " + task.getTitle());
        System.out.println("  Priority: " + task.getPriority());
    }
    
    private void listAllTasks() {
        List<Task> tasks = taskService.getAllTasks();
        
        if (tasks.isEmpty()) {
            System.out.println("\nNo tasks found. Add a new task to get started!");
            return;
        }
        
        System.out.println("\n--- All Tasks (" + tasks.size() + ") ---");
        for (Task task : tasks) {
            String status = task.isCompleted() ? "✓" : "○";
            System.out.printf("[%s] #%d | %s | Priority: %s%n",
                    status, task.getId(), task.getTitle(), task.getPriority());
            if (task.getDescription() != null && !task.getDescription().isEmpty()) {
                System.out.println("    Description: " + task.getDescription());
            }
        }
    }
    
    private void completeTask() {
        System.out.print("\nEnter task ID to mark as complete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean success = taskService.completeTask(id);
            
            if (success) {
                System.out.println("✓ Task #" + id + " marked as complete!");
            } else {
                System.out.println("Task not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a number.");
        }
    }
    
    private void deleteTask() {
        System.out.print("\nEnter task ID to delete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            boolean success = taskService.deleteTask(id);
            
            if (success) {
                System.out.println("✓ Task #" + id + " deleted successfully!");
            } else {
                System.out.println("Task not found with ID: " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Please enter a number.");
        }
    }
    
    private void showStatistics() {
        System.out.println("\n--- Task Statistics ---");
        System.out.println("Total Tasks: " + taskService.getTotalTaskCount());
        System.out.println("Completed: " + taskService.getCompletedTaskCount());
        System.out.println("Pending: " + taskService.getPendingTaskCount());
        System.out.println("High Priority: " + taskService.getTaskCountByPriority(Priority.HIGH));
        System.out.println("Medium Priority: " + taskService.getTaskCountByPriority(Priority.MEDIUM));
        System.out.println("Low Priority: " + taskService.getTaskCountByPriority(Priority.LOW));
        System.out.printf("Completion Rate: %.1f%%%n", taskService.getCompletionRate());
    }
    
    /**
     * Run a demo with sample tasks
     */
    private void runDemo() {
        System.out.println("\n--- Running Demo ---");
        
        // Clear existing tasks
        taskService.clearAllTasks();
        
        // Add sample tasks
        taskService.createTask("Setup Jenkins Pipeline", "Configure CI/CD pipeline for this project", Priority.HIGH);
        taskService.createTask("Write Unit Tests", "Add comprehensive test coverage", Priority.HIGH);
        taskService.createTask("Code Review", "Review pull requests", Priority.MEDIUM);
        taskService.createTask("Update Documentation", "Update README with build instructions", Priority.MEDIUM);
        taskService.createTask("Refactor Utils", "Clean up utility classes", Priority.LOW);
        
        // Complete one task
        taskService.completeTask(3);
        
        System.out.println("Demo tasks created successfully!\n");
        
        // Show all tasks
        listAllTasks();
        
        // Show statistics
        showStatistics();
    }
    
    private void printHelp() {
        System.out.println("\nUsage: java -jar task-manager-1.0.0.jar [command]");
        System.out.println("\nCommands:");
        System.out.println("  demo     Run a demo with sample tasks");
        System.out.println("  help     Show this help message");
        System.out.println("  version  Show version information");
        System.out.println("\nIf no command is provided, the application runs in interactive mode.");
    }
}
