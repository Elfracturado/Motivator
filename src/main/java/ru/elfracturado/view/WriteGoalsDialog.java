package ru.elfracturado.view;

import jakarta.inject.Inject;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import ru.elfracturado.domain.Goal;
import ru.elfracturado.repository.GoalRepository;

import java.util.ArrayList;
import java.util.List;


public class WriteGoalsDialog {

    private final GoalRepository goalRepository;

    @FXML
    private TextArea goalsInputTextArea;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    @Inject
    public WriteGoalsDialog(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public void cancel() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    public void saveGoals() {
        ObservableList<CharSequence> paragraphs = goalsInputTextArea.getParagraphs();
        List<Goal> goals = new ArrayList<>();
        for (CharSequence paragraph : paragraphs) {
            if (!paragraph.toString().isEmpty() && !paragraph.toString().isBlank()) {
                Goal goal = new Goal(paragraph.toString());
                goals.add(goal);
            }
        }
        goalRepository.addAll(goals);
        Stage stage = (Stage) saveButton.getScene().getWindow();
        stage.close();

    }

}
