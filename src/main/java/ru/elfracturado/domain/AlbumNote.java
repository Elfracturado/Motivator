package ru.elfracturado.domain;

import java.util.Objects;

public class AlbumNote {
    private Long id;
    private Long goalId;
    private String text;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGoalId() {
        return goalId;
    }

    public void setGoalId(Long goalId) {
        this.goalId = goalId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AlbumNote albumNote = (AlbumNote) o;
        return Objects.equals(id, albumNote.id) && Objects.equals(goalId, albumNote.goalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, goalId);
    }
}
