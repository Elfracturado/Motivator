package ru.elfracturado.repository.sqlite;

import jakarta.inject.Inject;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.jooq.DSLContext;
import org.jooq.Record6;
import org.jooq.impl.SQLDataType;
import ru.elfracturado.domain.Goal;
import ru.elfracturado.domain.Group;
import ru.elfracturado.repository.GoalRepository;
import ru.elfracturado.viewmodel.GoalVM;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

import static org.jooq.impl.DSL.constraint;
import static org.jooq.impl.DSL.field;
import static org.jooq.impl.DSL.table;

public class SQLiteGoalRepository implements GoalRepository { //TODO: разделить на репо и сервис
    private final DSLContext dsl;
    private final ObservableList<GoalVM> goalVMs = FXCollections.observableArrayList(goal ->
            new Observable[]{goal.getGroupProperty()});

    @Inject
    public SQLiteGoalRepository(DSLContext dsl) {
        this.dsl = dsl;
    }

    public void initTable() {
        dsl.createTableIfNotExists("goal")
                .column("id", SQLDataType.INTEGER.identity(true))
                .column("parent_id", SQLDataType.INTEGER)
                .column("goal", SQLDataType.VARCHAR(255).nullable(false))
                .column("deadline", SQLDataType.LOCALDATE)
                .column("goal_group", SQLDataType.VARCHAR)
                .column("priority", SQLDataType.INTEGER)
                .constraints(constraint("pk_goal").primaryKey("id"),
                        constraint("fk_goal_parent")
                                .foreignKey("parent_id")
                                .references("goal", "id")
                                .onDeleteCascade())
                .execute();
    }

    @Override
    public ObservableList<GoalVM> getAllGoalVMs() {
        initTable(); // Временно, при первом получении пытается создать таблицу
        List<Goal> goals = dsl.select(
                        field("id", Long.class),
                        field("parent_id", Long.class),
                        field("goal", String.class),
                        field("deadline", LocalDate.class),
                        field("goal_group", String.class),
                        field("priority", Integer.class))
                .from(table("goal"))
                .fetch(record -> {
                    Goal goal = new Goal();
                    goal.setId(record.get("id", Long.class));
                    goal.setParentId(record.get("parent_id", Long.class));
                    goal.setGoal(record.get("goal", String.class));
                    goal.setDeadline(record.get("deadline", LocalDate.class));
                    goal.setGroup(Group.valueOf(record.get("goal_group", String.class)));
                    goal.setPriority(record.get("priority", Integer.class));
                    goalVMs.add(new GoalVM(goal));
                    return goal;
                });
        return goalVMs;
    }

    @Override
    public void addAll(Collection<Goal> newGoals) {
        for (Goal goal : newGoals) {
            dsl.insertInto(table("goal"))
                    .columns(
                            field("parent_id", Long.class),
                            field("goal", String.class),
                            field("deadline", LocalDate.class),
                            field("goal_group", String.class),
                            field("priority", Integer.class))
                    .values(
                            goal.getParentId(),
                            goal.getGoal(),
                            goal.getDeadline(),
                            goal.getGroup().name(),
                            goal.getPriority())
                    .execute();
            goalVMs.add(new GoalVM(goal));
        }
    }

    @Override
    public GoalVM getGoalVMById(Long id) {
        Record6<Long, Long, String, LocalDate, String, Integer> record = dsl
                .select(
                        field("id", Long.class),
                        field("parent_id", Long.class),
                        field("goal", String.class),
                        field("deadline", LocalDate.class),
                        field("goal_group", String.class),
                        field("priority", Integer.class)
                )
                .from(table("goal"))
                .where(field("id").eq(id))
                .fetchOne();

        if (record == null) return null;

        Goal goal = new Goal();
        goal.setId(record.value1());
        goal.setParentId(record.value2());
        goal.setGoal(record.value3());
        goal.setDeadline(record.value4());
        goal.setGroup(Group.valueOf(record.value5()));
        goal.setPriority(record.value6());

        return new GoalVM(goal);
    }
}
