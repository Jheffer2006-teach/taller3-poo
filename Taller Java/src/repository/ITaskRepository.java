package repository;

import model.Task;
import java.util.List;

public interface ITaskRepository {
    void saveAll(List<Task> tasks);
    List<Task> loadAll();
    String getFilePath();
}