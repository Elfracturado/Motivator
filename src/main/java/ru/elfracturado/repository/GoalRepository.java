package ru.elfracturado.repository;

import javafx.collections.ObservableList;
import ru.elfracturado.domain.Goal;
import ru.elfracturado.viewmodel.GoalVM;

import java.util.Collection;

public interface GoalRepository {
    ObservableList<GoalVM> getAllGoalVMs();
    void addAll(Collection<Goal> newGoals);
    GoalVM getGoalVMById(Long id);
}
