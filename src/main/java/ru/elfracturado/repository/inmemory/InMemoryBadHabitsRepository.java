package ru.elfracturado.repository.inmemory;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ru.elfracturado.domain.BadHabit;
import ru.elfracturado.repository.BadHabitsRepository;
import ru.elfracturado.viewmodel.BadHabitVM;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class InMemoryBadHabitsRepository implements BadHabitsRepository {

    private static Long id = 0L;

    private final ObservableList<BadHabitVM> badHabitVMs = FXCollections.observableArrayList();
    private final List<BadHabit> badHabits = new ArrayList<>();

    public InMemoryBadHabitsRepository() {
        List<BadHabit> testBadHabits = new ArrayList<>();
        testBadHabits.add(new BadHabit("test1"));
        testBadHabits.add(new BadHabit("test2"));
        testBadHabits.add(new BadHabit("test3"));
        testBadHabits.add(new BadHabit("test4"));
        testBadHabits.add(new BadHabit("test5"));
        testBadHabits.add(new BadHabit("test6"));
        addAll(testBadHabits);
    }
    @Override
    public ObservableList<BadHabitVM> getAllBadHabitVMs() {
        return badHabitVMs;
    }

    @Override
    public void addAll(Collection<BadHabit> newBadHabits) {
        badHabits.addAll(newBadHabits);
        for (BadHabit badHabit: newBadHabits) {
            badHabit.setId(id);
            badHabitVMs.add(new BadHabitVM(badHabit));
            id++;
        }
    }

    @Override
    public BadHabitVM getBadHabitVMById(Long id) {
        for (BadHabitVM badHabitVM : badHabitVMs) {
            if (id == badHabitVM.getId()) {
                return badHabitVM;
            }
        }
        return null;
    }
}
