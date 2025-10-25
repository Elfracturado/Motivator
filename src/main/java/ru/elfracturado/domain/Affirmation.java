package ru.elfracturado.domain;

public class Affirmation {
    private Long id;
    private String affirmation;

    public Affirmation(String affirmation) {
        this.affirmation = affirmation;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAffirmation() {
        return affirmation;
    }

    public void setAffirmation(String affirmation) {
        this.affirmation = affirmation;
    }
}
