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
import ru.elfracturado.repository.AffirmationsRepository;
import ru.elfracturado.viewmodel.AffirmationVM;

import java.io.IOException;
import java.net.URL;

public class AffirmationsList {
    private final AffirmationsRepository affirmationsRepository;

    @FXML
    private Button writeAffirmationsButton;

    @FXML
    private Button backButton;

    @FXML
    private ListView<AffirmationVM> generalAffirmationsListView;

    @Inject
    public AffirmationsList(AffirmationsRepository affirmationRepository) {
        this.affirmationsRepository = affirmationRepository;
    }

    public void initialize() {
        generalAffirmationsListView.setItems(affirmationsRepository.getAllAffirmationVMs());
        generalAffirmationsListView.setCellFactory(lv -> new ListCell<>() {
            @Override protected void updateItem(AffirmationVM affirmation, boolean empty) {
                super.updateItem(affirmation, empty);
                if (empty || affirmation == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(affirmation.getAffirmation());
                }
            }
        });
    }

    public void openWriteAffirmationsDialog() throws IOException {
        Stage stage = new Stage();
        URL url = getClass().getResource("/ru/elfracturado/affirmations-write-dialog.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        FXMLLoader loader = new FXMLLoader(url);
        loader.setControllerFactory(Main.INJECTOR::getInstance);
        Parent root = loader.load();
        stage.setScene(new javafx.scene.Scene(root));
        stage.setTitle("Write Bad Habits");
        stage.initOwner(writeAffirmationsButton.getScene().getWindow());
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
