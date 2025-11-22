package commands;

import model.Task;
import java.util.List;

public class CreateTaskCommand implements ICommand {
    private final List<Task> taskList;
    private final Task task;
    
    public CreateTaskCommand(List<Task> taskList, Task task) {
        this.taskList = taskList;
        this.task = task;
    }
    
    @Override
    public void execute() {
        taskList.add(task);
    }
    
    @Override
    public void undo() {
        taskList.remove(task);
    }
}