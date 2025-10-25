package ru.elfracturado.view;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ru.elfracturado.viewmodel.GoalVM;

public class GoalAlbum {
    public VBox centerBox;
    public Button closeButton;
    public Button addImageButton;
    public Button addNoteButton;

    private GoalVM goalVM;


    public void addGoalImage() {

    }

    public void addGoalNote() {

    }

    public void close() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    public void bind(GoalVM goalVM) {
        this.goalVM = goalVM;
    }
}
