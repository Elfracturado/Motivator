package ru.elfracturado.repository;

import javafx.collections.ObservableList;
import ru.elfracturado.domain.BadHabit;
import ru.elfracturado.viewmodel.BadHabitVM;

import java.util.Collection;

public interface BadHabitsRepository {
    ObservableList<BadHabitVM> getAllBadHabitVMs();
    void addAll(Collection<BadHabit> newBadHabits);
    BadHabitVM getBadHabitVMById(Long id);
}
