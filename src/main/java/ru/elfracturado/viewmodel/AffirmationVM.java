package ru.elfracturado.viewmodel;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import ru.elfracturado.domain.Affirmation;

public class AffirmationVM {
    private final LongProperty idProperty = new SimpleLongProperty();
    private final StringProperty affirmationProperty = new SimpleStringProperty();

    public AffirmationVM(Affirmation affirmation) {
        this.idProperty.setValue(affirmation.getId());
        this.affirmationProperty.setValue(affirmation.getAffirmation());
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

    public String getAffirmation() {
        return affirmationProperty.get();
    }

    public StringProperty affirmationProperty() {
        return affirmationProperty;
    }

    public void setAffirmation(String habit) {
        this.affirmationProperty.setValue(habit);
    }
}
