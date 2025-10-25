package ru.elfracturado.viewmodel;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import ru.elfracturado.domain.Goal;
import ru.elfracturado.domain.Group;

import java.time.LocalDate;

public class GoalVM {
    private final LongProperty idProperty = new SimpleLongProperty();
    private final LongProperty parentIdProperty = new SimpleLongProperty();
    private final StringProperty goalProperty = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> deadlineProperty = new SimpleObjectProperty<>();
    private final ObjectProperty<Group> groupProperty = new SimpleObjectProperty<>();
    private final IntegerProperty attractivenessProperty = new SimpleIntegerProperty();

    public GoalVM(Goal goal) {
        idProperty.setValue(goal.getId());
        parentIdProperty.setValue(goal.getParentId());
        goalProperty.setValue(goal.getGoal());
        deadlineProperty.setValue(goal.getDeadline());
        groupProperty.setValue(goal.getGroup());
        attractivenessProperty.setValue(goal.getPriority());
    }

    public long getId() {
        return idProperty.get();
    }

    public void setId(Long id) {
        idProperty.setValue(id);
    }

    public LongProperty getIdProperty() {
        return idProperty;
    }

    public String getGoal() {
        return goalProperty.get();
    }

    public void setGoal(String goal) {
        goalProperty.setValue(goal);
    }

    public StringProperty getGoalProperty() {
        return goalProperty;
    }

    public LocalDate getDeadline() {
        return deadlineProperty.get();
    }

    public void setDeadline(LocalDate deadline) {
        deadlineProperty.setValue(deadline);
    }

    public ObjectProperty<LocalDate> getDeadlineProperty() {
        return deadlineProperty;
    }

    public Group getGroup() {
        return groupProperty.get();
    }
    public void setGroup(Group group) {
        groupProperty.setValue(group);
    }

    public ObjectProperty<Group> getGroupProperty() {
        return groupProperty;
    }

    public int getAttractiveness() {
        return attractivenessProperty.get();
    }

    public void setAttractiveness(int priority) {
        attractivenessProperty.setValue(priority);
    }

    public IntegerProperty getAttractivenessProperty() {
        return attractivenessProperty;
    }

    public long getParentId() {
        return parentIdProperty.get();
    }

    public LongProperty parentIdProperty() {
        return parentIdProperty;
    }

    public void setParentId(Long parentId) {
        parentIdProperty.setValue(parentId);
    }
}
