package model;

import java.time.LocalDate;
import java.time.Period;

public class RecurrentTask extends Task {
    private Period frequency;
    private LocalDate nextDate;
    
    public RecurrentTask(String title, String description, Period frequency, LocalDate nextDate) {
        super(title, description);
        setFrequency(frequency);
        this.nextDate = nextDate;
    }
    
    @Override
    public String getType() {
        return "Recurrent";
    }
    
    @Override
    public String getSummary() {
        return "[Recurrent every " + frequency + "] " + title;
    }
    
    @Override
    public void markAsCompleted() {
        super.markAsCompleted();
        rescheduleNextDate();
    }
    
    private void rescheduleNextDate() {
        if (frequency != null) {
            this.nextDate = LocalDate.now().plus(frequency);
            this.completed = false;
        }
    }
    
    public Period getFrequency() { return frequency; }
    
    public void setFrequency(Period frequency) {
        if (frequency != null && (frequency.isNegative() || frequency.isZero())) {
            throw new IllegalArgumentException("Frequency must be positive");
        }
        this.frequency = frequency;
    }
    
    public LocalDate getNextDate() { return nextDate; }
    public void setNextDate(LocalDate nextDate) { this.nextDate = nextDate; }
}