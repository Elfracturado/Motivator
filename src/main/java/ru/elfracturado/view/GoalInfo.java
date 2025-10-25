package ru.elfracturado.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ru.elfracturado.Main;
import ru.elfracturado.viewmodel.GoalVM;

import java.io.IOException;
import java.net.URL;

public class GoalInfo {

    @FXML
    public Label goalLabel;

    @FXML
    public TextField goalTextField;

    @FXML
    public Button editGoalButton;

    @FXML
    public DatePicker deadlineDatePicker;

    @FXML
    public Spinner<Integer> attractivenessSpinner;

    @FXML
    public Button saveButton;

    @FXML
    public Button splitButton;

    @FXML
    public Button openAlbumButton;

    @FXML
    public Button closeButton;

    @FXML
    public Button saveGoalEditButton;

    @FXML
    public Button cancelGoalEditButton;

    private GoalVM goal;

    public void initialize() {
        goalTextField.setManaged(false);
        goalTextField.setVisible(false);
        cancelGoalEditButton.setManaged(false);
        cancelGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
        attractivenessSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 0, 1));
    }

    public void bind(GoalVM goalVM) {
        goal = goalVM;
        goalLabel.setText(goal.getGoal());
        goalTextField.setText(goal.getGoal());
        deadlineDatePicker.setValue(goal.getDeadline());
        attractivenessSpinner.getEditor().setText(String.valueOf(goal.getAttractiveness()));
    }

    public void editGoal() {
        goalLabel.setVisible(false);
        goalLabel.setManaged(false);
        editGoalButton.setVisible(false);
        editGoalButton.setManaged(false);
        goalTextField.setManaged(true);
        goalTextField.setVisible(true);
        cancelGoalEditButton.setManaged(true);
        cancelGoalEditButton.setVisible(true);
        saveGoalEditButton.setVisible(true);
        saveGoalEditButton.setVisible(true);
    }

    public void saveEditGoal() {
        goalLabel.setText(goalTextField.getText());
        goalLabel.setVisible(true);
        goalLabel.setManaged(true);
        editGoalButton.setVisible(true);
        editGoalButton.setManaged(true);
        goalTextField.setManaged(false);
        goalTextField.setVisible(false);
        cancelGoalEditButton.setManaged(false);
        cancelGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
    }

    public void cancelGoalEdit() {
        goalTextField.setText(goalLabel.getText());
        goalLabel.setVisible(true);
        goalLabel.setManaged(true);
        editGoalButton.setVisible(true);
        editGoalButton.setManaged(true);
        goalTextField.setManaged(false);
        goalTextField.setVisible(false);
        cancelGoalEditButton.setManaged(false);
        cancelGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
        saveGoalEditButton.setVisible(false);
    }

    public void openSplitGoalsDialog() throws IOException {
        Stage stage = new Stage();
        URL url = getClass().getResource("/ru/elfracturado/goal-split-menu.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent root = loader.load();
        GoalSplitMenu goalSplitMenu = loader.getController();
        goalSplitMenu.bind(goal);
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Write goals");
        stage.initOwner(splitButton.getScene().getWindow());
        stage.initModality(Modality.WINDOW_MODAL);
        stage.show();
    }

    public void openAlbum() throws IOException {
        Stage stage = new Stage();
        URL url = getClass().getResource("/ru/elfracturado/goal-album");
        if (url == null) throw new IllegalStateException("FXML not found");
        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent root = loader.load();
        GoalAlbum goalAlbum = loader.getController();
        goalAlbum.bind(goal);
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Write goals");
        stage.initOwner(splitButton.getScene().getWindow());
        stage.initModality(Modality.WINDOW_MODAL);
        stage.show();
    }

    public void save() {
        goal.setGoal(goalTextField.getText());
        goal.setDeadline(deadlineDatePicker.getValue());
        goal.setAttractiveness(attractivenessSpinner.getValue());
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }

    public void close() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
