package commands;

import model.Task;
import java.util.List;

public class DeleteTaskCommand implements ICommand {
    private final List<Task> taskList;
    private final Task task;
    private final int index;
    
    public DeleteTaskCommand(List<Task> taskList, int index) {
        this.taskList = taskList;
        this.index = index;
        this.task = taskList.get(index);
    }
    
    @Override
    public void execute() {
        taskList.remove(index);
    }
    
    @Override
    public void undo() {
        taskList.add(index, task);
    }
}