package service;

import model.Task;
import model.SimpleTask;
import model.DeadlineTask;
import model.RecurrentTask;
import model.IPrioritizable;
import repository.ITaskRepository;
import commands.ICommand;
import commands.CreateTaskCommand;
import commands.DeleteTaskCommand;
import commands.CompleteTaskCommand;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TaskService {
    private final List<Task> tasks;
    private final ITaskRepository repository;
    private final CommandManager commandManager;
    private ISortingStrategy sortingStrategy;
    
    public TaskService(ITaskRepository repository) {
        this.repository = repository;
        this.tasks = new ArrayList<>();
        this.commandManager = new CommandManager();
        this.sortingStrategy = new SortByPriority();
        
        loadTasks();
    }
    
    public void addTask(Task task) {
        ICommand command = new CreateTaskCommand(tasks, task);
        commandManager.execute(command);
        saveTasks();
    }
    
    public void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            ICommand command = new DeleteTaskCommand(tasks, index);
            commandManager.execute(command);
            saveTasks();
        }
    }
    
    public void completeTask(int index, boolean complete) {
        if (index >= 0 && index < tasks.size()) {
            ICommand command = new CompleteTaskCommand(tasks, index, complete);
            commandManager.execute(command);
            saveTasks();
        }
    }
    
    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }
    
    public List<Task> getSortedTasks() {
        return sortingStrategy.sort(new ArrayList<>(tasks));
    }
    
    public List<Task> filterTasks(Predicate<Task> filter) {
        return tasks.stream()
                .filter(filter)
                .collect(Collectors.toList());
    }
    
    public void setSortingStrategy(ISortingStrategy strategy) {
        this.sortingStrategy = strategy;
    }
    
    public void undo() {
        commandManager.undo();
        saveTasks();
    }
    
    public void redo() {
        commandManager.redo();
        saveTasks();
    }
    
    public boolean canUndo() {
        return commandManager.canUndo();
    }
    
    public boolean canRedo() {
        return commandManager.canRedo();
    }
    
    private void loadTasks() {
        tasks.clear();
        tasks.addAll(repository.loadAll());
    }
    
    private void saveTasks() {
        repository.saveAll(tasks);
    }
}