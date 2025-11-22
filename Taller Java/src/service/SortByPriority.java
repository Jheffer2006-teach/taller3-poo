package service;

import model.Task;
import java.util.Comparator;
import java.util.List;

public class SortByPriority implements ISortingStrategy {
    @Override
    public List<Task> sort(List<Task> tasks) {
        tasks.sort(Comparator.comparing(Task::getPriority).reversed());
        return tasks;
    }
}