package ru.elfracturado.repository;

import javafx.collections.ObservableList;
import ru.elfracturado.domain.Affirmation;
import ru.elfracturado.viewmodel.AffirmationVM;


import java.util.Collection;

public interface AffirmationsRepository {
    ObservableList<AffirmationVM> getAllAffirmationVMs();
    void addAll(Collection<Affirmation> newAffirmations);
    AffirmationVM getAffirmationVMById(Long id);
}
