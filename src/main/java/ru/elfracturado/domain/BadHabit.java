package ru.elfracturado.domain;

public class BadHabit {
    private Long id;
    private String habit;

    public BadHabit(String habit) {
        this.habit = habit;
    }

    public String getHabit() {
        return habit;
    }

    public void setHabit(String habit) {
        this.habit = habit;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
