package taskmanager.manager;

import taskmanager.model.Epic;
import taskmanager.model.Subtask;
import taskmanager.model.Task;

import java.util.List;

public interface TaskManager {

    int addNewTask(Task task);
    Task getTask(int id);
    List<Task> getTasks();
    void updateTask(Task task);
    void removeTask(int id);


    int addNewEpic(Epic epic);
    Epic getEpic(int id);
    List<Epic> getEpics();
    void updateEpic(Epic epic);
    void removeEpic(int id);
    List<Task> getEpicSubtasks(int epicId);


    int addNewSubtask(Subtask subtask);
    Subtask getSubtask(int id);
    List<Subtask> getSubtasks();
    void updateSubtask(Subtask subtask);
    void removeSubtask(int id);


    List<Task> getHistory();
}