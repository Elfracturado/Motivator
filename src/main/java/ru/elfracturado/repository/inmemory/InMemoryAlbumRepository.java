package ru.elfracturado.repository.inmemory;

import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import ru.elfracturado.domain.AlbumNote;
import ru.elfracturado.repository.AlbumRepository;
import ru.elfracturado.viewmodel.AlbumNoteVM;

import java.util.ArrayList;
import java.util.List;

public class InMemoryAlbumRepository implements AlbumRepository {

    private static Long id = 0L;

    private final ObservableList<AlbumNoteVM> albumNoteVMS = FXCollections.observableArrayList(albumNote ->
            new Observable[]{albumNote.goalIdProperty()}
    );

    private final List<AlbumNote> albumNotes = new ArrayList<>();

    @Override
    public void addAlbumNote(AlbumNote albumNote) {
        albumNote.setId(id);
        albumNotes.add(albumNote);
        albumNoteVMS.add(new AlbumNoteVM(albumNote));
        id++;
    }

    @Override
    public List<AlbumNoteVM> getAllAlbumNoteVMsByGoalId(Long goalId) {
        return List.copyOf(albumNoteVMS);
    }
}
