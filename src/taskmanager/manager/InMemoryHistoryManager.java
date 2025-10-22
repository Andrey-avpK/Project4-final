package taskmanager;

import taskmanager.model.Task;

import java.util.*;

public class InMemoryHistoryManager implements HistoryManager {

    private final List<Task> history = new ArrayList<>();


    @Override
    public void add(Task task) {
        if (task == null) return;


        Task copy = new Task(task.getName(), task.getDescription(), task.getId(), task.getStatus());
        copy.setId(task.getId());

        history.removeIf(t -> t.getId() == copy.getId());
        history.add(copy);

        if (history.size() > 10) {
            history.remove(0);
        }
    }

    @Override
    public List<Task> getHistory() {
        return new ArrayList<>(history);
    }
}
