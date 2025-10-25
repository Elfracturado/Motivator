package ru.elfracturado.view;

import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ru.elfracturado.Main;
import ru.elfracturado.repository.GoalRepository;
import ru.elfracturado.viewmodel.GoalVM;

import java.io.IOException;
import java.net.URL;

public class GeneralGoalList {

    private final GoalRepository goalRepository;

    @FXML
    private Button writeGoalsButton;

    @FXML
    private Button backButton;

    @FXML
    private ListView<GoalVM> generalGoalsListView;

    @Inject
    public GeneralGoalList(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public void initialize() {
        generalGoalsListView.setItems(goalRepository.getAllGoalVMs());
        generalGoalsListView.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(GoalVM goal, boolean empty) {
                super.updateItem(goal, empty);
                if (empty || goal == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(goal.getGoal());
                }
            }
        });
    }

    public void openWriteGoalsDialog() throws IOException {
        Stage stage = new Stage();
        URL url = getClass().getResource("/ru/elfracturado/write-goals-dialog.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent root = loader.load();
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Write goals");
        stage.initOwner(writeGoalsButton.getScene().getWindow());
        stage.initModality(Modality.WINDOW_MODAL);
        stage.show();
    }

    public void openMainMenu() throws IOException {
        Scene scene = backButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/view.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        Parent newRoot = javafx.fxml.FXMLLoader.load(url);
        scene.setRoot(newRoot);
    }
}
