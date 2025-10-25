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
import ru.elfracturado.repository.BadHabitsRepository;
import ru.elfracturado.viewmodel.BadHabitVM;

import java.io.IOException;
import java.net.URL;

public class BadHabitsList {
    private final BadHabitsRepository badHabitsRepository;

    @FXML
    private Button writeBadHabitsButton;

    @FXML
    private Button backButton;

    @FXML
    private ListView<BadHabitVM> generalBadHabitsListView;

    @Inject
    public BadHabitsList(BadHabitsRepository badHabitRepository) {
        this.badHabitsRepository = badHabitRepository;
    }

    public void initialize() {
        generalBadHabitsListView.setItems(badHabitsRepository.getAllBadHabitVMs());
        generalBadHabitsListView.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(BadHabitVM badHabit, boolean empty) {
                super.updateItem(badHabit, empty);
                if (empty || badHabit == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(badHabit.getBadHabit());
                }
            }
        });
    }

    public void openWriteBadHabitsDialog() throws IOException {
        Stage stage = new Stage();
        URL url = getClass().getResource("/ru/elfracturado/bad-habits-write-dialog.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent root = loader.load();
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Write Bad Habits");
        stage.initOwner(writeBadHabitsButton.getScene().getWindow());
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
