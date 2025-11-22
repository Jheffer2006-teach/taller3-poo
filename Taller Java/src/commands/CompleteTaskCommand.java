package commands;

import model.Task;
import java.util.List;

public class CompleteTaskCommand implements ICommand {
    private final List<Task> taskList;
    private final int index;
    private final boolean previousState;
    private final boolean newState;
    
    public CompleteTaskCommand(List<Task> taskList, int index, boolean complete) {
        this.taskList = taskList;
        this.index = index;
        this.previousState = taskList.get(index).isCompleted();
        this.newState = complete;
    }
    
    @Override
    public void execute() {
        Task task = taskList.get(index);
        if (newState) {
            task.markAsCompleted();
        }
    }
    
    @Override
    public void undo() {
        Task task = taskList.get(index);
        if (previousState) {
            task.markAsCompleted();
        }
    }
}