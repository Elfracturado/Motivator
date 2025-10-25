package ru.elfracturado.viewmodel;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import ru.elfracturado.domain.AlbumNote;

public class AlbumNoteVM {
    private final LongProperty id = new SimpleLongProperty();
    private final LongProperty goalId = new SimpleLongProperty();
    private final StringProperty text = new SimpleStringProperty();

    public AlbumNoteVM(AlbumNote albumNote) {
        this.id.setValue(albumNote.getId());
        this.goalId.setValue(albumNote.getGoalId());
        this.text.setValue(albumNote.getText());
    }
    public long getId() {
        return id.get();
    }

    public LongProperty idProperty() {
        return id;
    }

    public long getGoalId() {
        return goalId.get();
    }

    public LongProperty goalIdProperty() {
        return goalId;
    }

    public String getText() {
        return text.get();
    }

    public StringProperty textProperty() {
        return text;
    }

    public void setId(Long id) {
        this.id.setValue(id);
    }

    public void setGoalId(Long goalId) {
        this.goalId.setValue(goalId);
    }

    public void setText(String text) {
        this.text.setValue(text);
    }
}
