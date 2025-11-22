package model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public abstract class Task implements ICompletable, IPrioritizable, Serializable {
    protected String title;
    protected String description;
    protected Priority priority = Priority.MEDIA;
    protected boolean completed = false;
    protected Set<String> tags = new HashSet<>();
    
    public Task(String title, String description) {
        this.title = title;
        this.description = description;
    }
    
    public abstract String getType();
    public abstract String getSummary();
    
    @Override
    public void markAsCompleted() {
        this.completed = true;
    }
    
    @Override
    public boolean isCompleted() {
        return completed;
    }
    
    @Override
    public Priority getPriority() {
        return priority;
    }
    
    @Override
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
    
    // Getters y setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getTags() { return tags; }
    public void addTag(String tag) { this.tags.add(tag); }
    public void removeTag(String tag) { this.tags.remove(tag); }
}