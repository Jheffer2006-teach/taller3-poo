package model;

import java.time.LocalDateTime;

public class DeadlineTask extends Task {
    private LocalDateTime deadline;
    
    public DeadlineTask(String title, String description, LocalDateTime deadline) {
        super(title, description);
        setDeadline(deadline);
    }
    
    @Override
    public String getType() {
        return "Deadline";
    }
    
    @Override
    public String getSummary() {
        return "[Deadline " + deadline + "] " + title;
    }
    
    public LocalDateTime getDeadline() { return deadline; }
    
    public void setDeadline(LocalDateTime deadline) {
        if (deadline != null && deadline.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Deadline must be in the future");
        }
        this.deadline = deadline;
    }
}