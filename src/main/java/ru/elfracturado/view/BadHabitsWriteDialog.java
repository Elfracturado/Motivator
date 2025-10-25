package ru.elfracturado.view;

import jakarta.inject.Inject;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import ru.elfracturado.domain.BadHabit;
import ru.elfracturado.repository.BadHabitsRepository;

import java.util.ArrayList;
import java.util.List;

public class BadHabitsWriteDialog {

    private final BadHabitsRepository badHabitRepository;

    @FXML
    private TextArea badHabitsInputTextArea;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    @Inject
    public BadHabitsWriteDialog(BadHabitsRepository badHabitRepository) {
        this.badHabitRepository = badHabitRepository;
    }

    public void cancel() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    public void saveBadHabits() {
        ObservableList<CharSequence> paragraphs = badHabitsInputTextArea.getParagraphs();
        List<BadHabit> badHabits = new ArrayList<>();
        for (CharSequence paragraph : paragraphs) {
            if (!paragraph.toString().isEmpty() && !paragraph.toString().isBlank()) {
                BadHabit badHabit = new BadHabit(paragraph.toString());
                badHabits.add(badHabit);
            }
        }
        badHabitRepository.addAll(badHabits);
        Stage stage = (Stage) saveButton.getScene().getWindow();
        stage.close();

    }

}
