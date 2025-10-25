package ru.elfracturado.repository.inmemory;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ru.elfracturado.domain.Goal;
import ru.elfracturado.repository.GoalRepository;
import ru.elfracturado.viewmodel.GoalVM;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class InMemoryGoalRepository implements GoalRepository {

    private static Long id = 0L;

    private final ObservableList<GoalVM> goalVMs = FXCollections.observableArrayList(goal ->
            new Observable[] { goal.getGroupProperty() }
    );
    private final List<Goal> goals = new ArrayList<>();

    public InMemoryGoalRepository() {
        List<Goal> testGoals = new ArrayList<>();
        testGoals.add(new Goal("test1"));
        testGoals.add(new Goal("test2"));
        testGoals.add(new Goal("test3"));
        testGoals.add(new Goal("test4"));
        testGoals.add(new Goal("test5"));
        testGoals.add(new Goal("test6"));
        addAll(testGoals);
    }
    @Override
    public ObservableList<GoalVM> getAllGoalVMs() {
        return goalVMs;
    }

    @Override
    public void addAll(Collection<Goal> newGoals) {
        goals.addAll(newGoals);
        for (Goal goal: newGoals) {
            goal.setId(id);
            goalVMs.add(new GoalVM(goal));
            id++;
        }
    }

    @Override
    public GoalVM getGoalVMById(Long id) {
        for (GoalVM goalVM : goalVMs) {
            if (id == goalVM.getId()) {
                return goalVM;
            }
        }
        return null;
    }
}
