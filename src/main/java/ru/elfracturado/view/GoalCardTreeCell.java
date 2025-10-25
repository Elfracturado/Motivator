package ru.elfracturado.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TreeCell;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.TransferMode;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ru.elfracturado.Main;
import ru.elfracturado.viewmodel.GoalVM;

import java.io.IOException;
import java.net.URL;

public final class GoalCardTreeCell extends TreeCell<GoalVM> {
    private final GoalCard controller;
    private final Parent view;


    public GoalCardTreeCell() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ru/elfracturado/goal-card.fxml")
            );
            view = loader.load();
            controller = loader.getController();
        } catch (IOException e) { throw new RuntimeException(e); }
        setText(null);

        view.setOnDragDetected(e -> {
            if (getItem() != null && !isEmpty()) {
                var db = startDragAndDrop(TransferMode.MOVE);
                var cc = new ClipboardContent();
                cc.putString(Long.toString(getItem().getId()));
                db.setContent(cc);
                e.consume();
            }
        });
        view.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && !event.isConsumed()) {
                event.consume();
                try {
                    URL url = getClass().getResource("/ru/elfracturado/goal-info.fxml");
                    if (url == null) throw new IllegalStateException("FXML not found");

                    FXMLLoader loader = new FXMLLoader(url);
                    loader.setControllerFactory(Main.INJECTOR::getInstance);
                    Parent root = loader.load();

                    GoalInfo goalInfo = loader.getController();
                    goalInfo.bind(getItem());

                    Stage stage = new Stage();
                    stage.setScene(new Scene(root));
                    stage.setTitle("Goal info");
                    stage.initOwner(view.getScene().getWindow());
                    stage.initModality(Modality.WINDOW_MODAL);
                    stage.show();

                } catch (IOException e) {
                    throw new RuntimeException("Failed to open goal info window", e);
                }
            }
        });

    }

    @Override
    protected void updateItem(GoalVM vm, boolean empty) {
        super.updateItem(vm, empty);
        if (empty || vm == null) {
            controller.unbind();
            setGraphic(null);
        } else {
            controller.bind(vm);
            setGraphic(view);
        }
    }
}