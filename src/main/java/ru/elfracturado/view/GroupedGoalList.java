package ru.elfracturado.view;

import com.google.inject.Inject;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import ru.elfracturado.domain.Group;
import ru.elfracturado.repository.GoalRepository;
import ru.elfracturado.viewmodel.GoalVM;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class GroupedGoalList {

    private final GoalRepository goalRepository;

    @FXML
    private Button backButton;

    @FXML
    private Button showGeneralGoalListButton;

    @FXML
    private Button hideGeneralGoalListButton;

    @FXML
    private Label generalGoalListLabel;

    @FXML
    private ListView<GoalVM> generalGoalListView;

    @FXML
    private TreeView<GoalVM> aGoalGroupTreeView;

    @FXML
    private TreeView<GoalVM> bGoalGroupTreeView;

    @FXML
    private TreeView<GoalVM> cGoalGroupTreeView;

    @Inject
    public GroupedGoalList(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public void initialize() {

        FilteredList<GoalVM> noGroupGoals = new FilteredList<>(goalRepository.getAllGoalVMs(),
                g -> g.getGroup() == Group.NO_GROUP);
        generalGoalListView.setItems(noGroupGoals);

        hideGeneralGoalList();

        FilteredList<GoalVM> aGoals = new FilteredList<>(goalRepository.getAllGoalVMs(),
                g -> g.getGroup() == Group.A_GROUP);
        FilteredList<GoalVM> bGoals = new FilteredList<>(goalRepository.getAllGoalVMs(),
                g -> g.getGroup() == Group.B_GROUP);
        FilteredList<GoalVM> cGoals = new FilteredList<>(goalRepository.getAllGoalVMs(),
                g -> g.getGroup() == Group.C_GROUP);

        bindTreeTo(aGoals, aGoalGroupTreeView);
        bindTreeTo(bGoals, bGoalGroupTreeView);
        bindTreeTo(cGoals, cGoalGroupTreeView);

        enableDragFromList(generalGoalListView);
        enableDropToTree(aGoalGroupTreeView, Group.A_GROUP);
        enableDropToTree(bGoalGroupTreeView, Group.B_GROUP);
        enableDropToTree(cGoalGroupTreeView, Group.C_GROUP);
    }

    public void openMainMenu() throws IOException {
        Scene scene = backButton.getScene();
        URL url = getClass().getResource("/ru/elfracturado/view.fxml");
        if (url == null) throw new IllegalStateException("FXML not found");
        Parent newRoot = javafx.fxml.FXMLLoader.load(url);
        scene.setRoot(newRoot);
    }

    public void showGeneralGoalList() {
        generalGoalListView.setManaged(true);
        generalGoalListView.setVisible(true);
        generalGoalListLabel.setManaged(true);
        generalGoalListLabel.setVisible(true);
        showGeneralGoalListButton.setManaged(false);
        showGeneralGoalListButton.setVisible(false);
        hideGeneralGoalListButton.setManaged(true);
        hideGeneralGoalListButton.setVisible(true);
    }

    public void hideGeneralGoalList() {
        generalGoalListView.setManaged(false);
        generalGoalListView.setVisible(false);
        generalGoalListLabel.setManaged(false);
        generalGoalListLabel.setVisible(false);
        showGeneralGoalListButton.setManaged(true);
        showGeneralGoalListButton.setVisible(true);
        hideGeneralGoalListButton.setManaged(false);
        hideGeneralGoalListButton.setVisible(false);
    }

    private void bindTreeTo(FilteredList<GoalVM> source, TreeView<GoalVM> tree) {
        TreeItem<GoalVM> root = new TreeItem<>(null);
        root.setExpanded(true);
        tree.setRoot(root);
        tree.setShowRoot(false);
        tree.setCellFactory(tv -> new GoalCardTreeCell());

        Runnable rebuild = () -> {
            // (опционально) сохраним развёрнутость и выбранный узел
            Map<Long, Boolean> expanded = root.getChildren().stream()
                    .filter(ti -> ti.getValue() != null)
                    .collect(java.util.stream.Collectors.toMap(
                            ti -> ti.getValue().getId(),
                            TreeItem::isExpanded,
                            (a, b) -> a,
                            java.util.LinkedHashMap::new
                    ));
            Long selectedId = null;
            if (tree.getSelectionModel().getSelectedItem() != null &&
                    tree.getSelectionModel().getSelectedItem().getValue() != null) {
                selectedId = tree.getSelectionModel().getSelectedItem().getValue().getId();
            }

            root.getChildren().clear();

            // 1) создаём узлы для всех видимых VM
            java.util.Map<Long, TreeItem<GoalVM>> nodeById = new java.util.LinkedHashMap<>();
            for (GoalVM vm : source) {
                nodeById.put(vm.getId(), new TreeItem<>(vm));
            }

            // 2) связываем: parentId == 0 -> первый уровень; иначе -> ребёнок
            for (GoalVM vm : source) {
                TreeItem<GoalVM> node = nodeById.get(vm.getId());
                long pid = vm.getParentId();
                if (pid == 0L) {
                    // первый уровень
                    node.setExpanded(true); // второй уровень сразу развёрнут
                    root.getChildren().add(node);
                } else {
                    TreeItem<GoalVM> parent = nodeById.get(pid);
                    if (parent != null) {
                        parent.getChildren().add(node);
                    } else {
                        // сирота: родителя во view нет (фильтр/удалён). Покажем наверху.
                        root.getChildren().add(node);
                    }
                }
            }

            // восстановим развёрнутость
            root.getChildren().forEach(ti -> {
                GoalVM v = ti.getValue();
                if (v == null) return;
                Boolean keep = expanded.get(v.getId());
                ti.setExpanded(keep != null ? keep : true);
            });

            // восстановим выделение
            if (selectedId != null) {
                TreeItem<GoalVM> toSelect = findNodeById(root, selectedId);
                if (toSelect != null) tree.getSelectionModel().select(toSelect);
            }
        };

        rebuild.run();
        // слушаем изменения и на отфильтрованном, и на исходном списке
        source.addListener((javafx.collections.ListChangeListener<GoalVM>) c -> rebuild.run());
        source.getSource().addListener((javafx.collections.ListChangeListener<GoalVM>) c -> rebuild.run());
    }

    private static TreeItem<GoalVM> findNodeById(TreeItem<GoalVM> root, long id) {
        if (root.getValue() != null && root.getValue().getId() == id) return root;
        for (TreeItem<GoalVM> ch : root.getChildren()) {
            TreeItem<GoalVM> hit = findNodeById(ch, id);
            if (hit != null) return hit;
        }
        return null;
    }

    private void enableDragFromList(ListView<GoalVM> list) {
        list.setCellFactory(lv -> {
            ListCell<GoalVM> cell = new ListCell<>() {
                @Override
                protected void updateItem(GoalVM g, boolean empty) {
                    super.updateItem(g, empty);
                    setText(empty || g == null ? null : g.getGoal());
                }
            };
            cell.setOnDragDetected(e -> {
                if (!cell.isEmpty()) {
                    Dragboard db = cell.startDragAndDrop(TransferMode.MOVE);
                    ClipboardContent cc = new ClipboardContent();
                    cc.putString(Long.toString(cell.getItem().getId()));
                    db.setContent(cc);
                }
                e.consume();
            });
            return cell;
        });
    }

    private void enableDropToTree(TreeView<GoalVM> tree, Group targetGroup) {
        tree.setOnDragOver(e -> {
            if (e.getDragboard().hasString()) e.acceptTransferModes(TransferMode.MOVE);
            e.consume();
        });
        tree.setOnDragDropped(e -> {
            Dragboard db = e.getDragboard();
            boolean ok = false;
            if (db.hasString()) {
                GoalVM g = goalRepository.getGoalVMById(Long.parseLong(db.getString()));
                if (g != null) {
                    g.setGroup(targetGroup);
                    ok = true;
                }
            }
            e.setDropCompleted(ok);
            e.consume();
        });
    }

}
