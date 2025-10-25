package ru.elfracturado.domain;

import ru.elfracturado.viewmodel.GoalVM;

import java.time.LocalDate;

public class Goal {

    private Long id;
    private Long parentId;
    private String goal;
    private LocalDate deadline;
    private Group goalGroup;
    private int priority;

    public Goal() {}

    public Goal(String goal) {
        this.goal = goal;
        this.goalGroup = Group.NO_GROUP;
    }

    public Goal(String goal, Long parentId, Group group) {
        this.goal = goal;
        this.parentId = parentId;
        this.goalGroup = group;
    }

    public Goal(GoalVM goalVM) {
        this.id = goalVM.getId();
        this.goal = goalVM.getGoal();
        this.deadline = goalVM.getDeadline();
        this.goalGroup = goalVM.getGroup();
        this.priority = goalVM.getAttractiveness();
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public Group getGroup() {
        return goalGroup;
    }

    public void setGroup(Group goalGroup) {
        this.goalGroup = goalGroup;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }
}
