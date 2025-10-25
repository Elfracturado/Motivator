package ru.elfracturado.view;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import ru.elfracturado.Main;

import java.net.URL;

public class View {

    @FXML
    public Button affirmationsButton;

    @FXML
    public Button badHabitsButton;

    @FXML
    private ToggleButton goalListToggleButton;

    @FXML
    private Button generalGoalListButton;

    @FXML
    private Button groupedGoalListButton;


    public void initialize() {
        generalGoalListButton.managedProperty().bind(goalListToggleButton.selectedProperty());
        groupedGoalListButton.managedProperty().bind(goalListToggleButton.selectedProperty());

        generalGoalListButton.visibleProperty().bind(goalListToggleButton.selectedProperty());
        groupedGoalListButton.visibleProperty().bind(goalListToggleButton.selectedProperty());
    }

    public void onGoalListButtonAction() {

    }
    public void openGeneralGoalList() throws Exception {
        Scene scene = generalGoalListButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/general-goal-list.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");

        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent newRoot = loader.load();

        scene.setRoot(newRoot);
    }

    public void openGroupedGoalList() throws Exception {
        Scene scene = generalGoalListButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/grouped-goal-list.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");

        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent newRoot = loader.load();

        scene.setRoot(newRoot);
    }


    public void openAffirmationsList() throws Exception {
        Scene scene = affirmationsButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/affirmations-list.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");

        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent newRoot = loader.load();

        scene.setRoot(newRoot);
    }

    public void openBadHabitsList() throws Exception {
        Scene scene = badHabitsButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/bad-habits-list.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");

        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent newRoot = loader.load();

        scene.setRoot(newRoot);
    }
}
