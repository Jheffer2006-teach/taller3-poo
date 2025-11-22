package controller;

import model.Task;
import model.SimpleTask;
import model.DeadlineTask;
import model.RecurrentTask;
import model.IPrioritizable;
import service.TaskService;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;

public class TaskController {
    private final TaskService taskService;
    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    public void createTask(String type, String title, String description, IPrioritizable.Priority priority) {
        Task newTask = createTaskInstance(type, title, description);
        newTask.setPriority(priority);
        taskService.addTask(newTask);
    }
    
    private Task createTaskInstance(String type, String title, String description) {
        switch (type) {
            case "Deadline":
                return new DeadlineTask(title, description, LocalDateTime.now().plusDays(1));
            case "Recurrent":
                return new RecurrentTask(title, description, Period.ofDays(7), LocalDate.now().plusDays(1));
            default:
                return new SimpleTask(title, description);
        }
    }
    
    public void deleteTask(int index) {
        taskService.deleteTask(index);
    }
    
    public void completeTask(int index) {
        taskService.completeTask(index, true);
    }
    
    public void undo() {
        taskService.undo();
    }
    
    public void redo() {
        taskService.redo();
    }
    
    public boolean canUndo() {
        return taskService.canUndo();
    }
    
    public boolean canRedo() {
        return taskService.canRedo();
    }
    
    public List<Task> getAllTasks() {
        return taskService.getTasks();
    }
    
    public List<Task> getSortedTasks() {
        return taskService.getSortedTasks();
    }
}