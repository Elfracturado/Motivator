package ru.elfracturado.repository;

import ru.elfracturado.domain.AlbumNote;
import ru.elfracturado.viewmodel.AlbumNoteVM;

import java.util.List;

public interface AlbumRepository {
    void addAlbumNote(AlbumNote albumNote);
    List<AlbumNoteVM> getAllAlbumNoteVMsByGoalId(Long goalId);
}
