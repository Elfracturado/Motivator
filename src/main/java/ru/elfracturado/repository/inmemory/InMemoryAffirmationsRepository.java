package ru.elfracturado.repository.inmemory;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ru.elfracturado.domain.Affirmation;
import ru.elfracturado.repository.AffirmationsRepository;
import ru.elfracturado.viewmodel.AffirmationVM;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class InMemoryAffirmationsRepository implements AffirmationsRepository {
    private static Long id = 0L;

    private final ObservableList<AffirmationVM> affirmationVMs = FXCollections.observableArrayList();
    private final List<Affirmation> affirmations = new ArrayList<>();

    public InMemoryAffirmationsRepository() {
        List<Affirmation> testAffirmations = new ArrayList<>();
        testAffirmations.add(new Affirmation("test1"));
        testAffirmations.add(new Affirmation("test2"));
        testAffirmations.add(new Affirmation("test3"));
        testAffirmations.add(new Affirmation("test4"));
        testAffirmations.add(new Affirmation("test5"));
        testAffirmations.add(new Affirmation("test6"));
        addAll(testAffirmations);
    }
    @Override
    public ObservableList<AffirmationVM> getAllAffirmationVMs() {
        return affirmationVMs;
    }

    @Override
    public void addAll(Collection<Affirmation> newAffirmations) {
        affirmations.addAll(newAffirmations);
        for (Affirmation affirmation: newAffirmations) {
            affirmation.setId(id);
            affirmationVMs.add(new AffirmationVM(affirmation));
            id++;
        }
    }

    @Override
    public AffirmationVM getAffirmationVMById(Long id) {
        for (AffirmationVM affirmationVM : affirmationVMs) {
            if (id == affirmationVM.getId()) {
                return affirmationVM;
            }
        }
        return null;
    }
}
