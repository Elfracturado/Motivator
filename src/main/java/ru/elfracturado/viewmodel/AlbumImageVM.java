package ru.elfracturado.viewmodel;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AlbumImageVM {
    private final LongProperty id = new SimpleLongProperty();
    private final LongProperty goalId = new SimpleLongProperty();
    private final StringProperty source = new SimpleStringProperty();
}
