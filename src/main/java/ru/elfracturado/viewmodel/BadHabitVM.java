package ru.elfracturado.viewmodel;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import ru.elfracturado.domain.BadHabit;

public class BadHabitVM {
    private final LongProperty idProperty = new SimpleLongProperty();
    private final StringProperty badHabitProperty = new SimpleStringProperty();

    public BadHabitVM(BadHabit badHabit) {
        this.idProperty.setValue(badHabit.getId());
        this.badHabitProperty.setValue(badHabit.getHabit());
    }

    public long getId() {
        return idProperty.get();
    }

    public LongProperty idProperty() {
        return idProperty;
    }

    public void setId(Long id) {
        this.idProperty.setValue(id);
    }

    public String getBadHabit() {
        return badHabitProperty.get();
    }

    public StringProperty badHabitProperty() {
        return badHabitProperty;
    }

    public void setBadHabit(String habit) {
        this.badHabitProperty.setValue(habit);
    }
}
