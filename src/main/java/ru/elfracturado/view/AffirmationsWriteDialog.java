package ru.elfracturado.view;

import jakarta.inject.Inject;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import ru.elfracturado.domain.Affirmation;
import ru.elfracturado.repository.AffirmationsRepository;

import java.util.ArrayList;
import java.util.List;

public class AffirmationsWriteDialog {
    private final AffirmationsRepository affirmationRepository;

    @FXML
    private TextArea affirmationsInputTextArea;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;

    @Inject
    public AffirmationsWriteDialog(AffirmationsRepository affirmationRepository) {
        this.affirmationRepository = affirmationRepository;
    }

    public void cancel() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    public void saveAffirmations() {
        ObservableList<CharSequence> paragraphs = affirmationsInputTextArea.getParagraphs();
        List<Affirmation> affirmations = new ArrayList<>();
        for (CharSequence paragraph : paragraphs) {
            if (!paragraph.toString().isEmpty() && !paragraph.toString().isBlank()) {
                Affirmation affirmation = new Affirmation(paragraph.toString());
                affirmations.add(affirmation);
            }
        }
        affirmationRepository.addAll(affirmations);
        Stage stage = (Stage) saveButton.getScene().getWindow();
        stage.close();

    }
}
