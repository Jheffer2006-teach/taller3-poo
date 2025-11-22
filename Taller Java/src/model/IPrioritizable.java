package model;

public interface IPrioritizable {
    enum Priority { BAJA, MEDIA, ALTA, CRITICA }
    Priority getPriority();
    void setPriority(Priority priority);
}