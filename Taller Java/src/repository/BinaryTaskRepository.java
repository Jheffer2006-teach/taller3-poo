package repository;

import model.Task;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BinaryTaskRepository implements ITaskRepository {
    private static final String FILE_NAME = "tasks.dat";
    private final File dataFile;
    
    public BinaryTaskRepository() {
        this.dataFile = new File(FILE_NAME);
    }
    
    @Override
    public void saveAll(List<Task> tasks) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(dataFile))) {
            oos.writeObject(tasks);
        } catch (IOException e) {
            throw new RuntimeException("Error saving tasks: " + e.getMessage(), e);
        }
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public List<Task> loadAll() {
        if (!dataFile.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            return (List<Task>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error loading tasks: " + e.getMessage(), e);
        }
    }
    
    @Override
    public String getFilePath() {
        return dataFile.getAbsolutePath();
    }
}