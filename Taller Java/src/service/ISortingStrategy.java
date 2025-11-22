package service;

import model.Task;
import java.util.List;

public interface ISortingStrategy {
    List<Task> sort(List<Task> tasks);
}