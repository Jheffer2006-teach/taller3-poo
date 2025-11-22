package model;

public class SimpleTask extends Task {
    
    public SimpleTask(String title, String description) {
        super(title, description);
    }
    
    @Override
    public String getType() {
        return "Simple";
    }
    
    @Override
    public String getSummary() {
        return "[Simple] " + title;
    }
}