package ru.elfracturado.view;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import ru.elfracturado.viewmodel.GoalVM;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GoalCard {

    @FXML
    private AnchorPane root;

    @FXML
    private Label goalLabel;

    @FXML
    private Label deadlineLabel;

    @FXML
    private Label attractivenessLabel;

    private GoalVM vm;
    private final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public void bind(GoalVM vm) {
        unbind();
        this.vm = vm;

        if (vm.getGoalProperty() != null) {
            goalLabel.textProperty().bind(vm.getGoalProperty());
        }

        if (vm.getDeadlineProperty() != null) {
            StringBinding dl = Bindings.createStringBinding(() -> {
                LocalDate d = vm.getDeadlineProperty().get();
                return d != null ? d.format(DTF) : "—";
            }, vm.getDeadlineProperty());
            deadlineLabel.textProperty().bind(dl);
        } else {
            deadlineLabel.setText("—");
        }

        if (vm.getAttractivenessProperty() != null) {
            attractivenessLabel.textProperty().bind(
                    vm.getAttractivenessProperty().asString()
            );
        } else {
            attractivenessLabel.setText("");
        }
    }

    public void unbind() {
        if (vm == null) return;
        goalLabel.textProperty().unbind();
        deadlineLabel.textProperty().unbind();
        attractivenessLabel.textProperty().unbind();
        vm = null;
    }

    public Node getRoot() { return root; }

    public GoalVM getGoal() {
        return this.vm;
    }
}
