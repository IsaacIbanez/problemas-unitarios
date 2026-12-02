package es.ingsoft.tasks;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Composed implements Task {

    private final List<Task> subtasks = new ArrayList<>();

    public void addSubtask(Task subtask) {
        if (subtask == null) {
            throw new IllegalArgumentException("Subtask cannot be null");
        }
        subtasks.add(subtask);
    }

    @Override
    public BigDecimal costInEuros() {
        BigDecimal total = BigDecimal.ZERO;
        for (Task subtask : subtasks) {
            total = total.add(subtask.costInEuros());
        }
        return total;
    }

    protected List<Task> getSubtasks() {
        return Collections.unmodifiableList(subtasks);
    }
}
