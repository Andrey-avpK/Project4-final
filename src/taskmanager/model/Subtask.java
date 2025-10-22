package taskmanager.model;

public class Subtask extends Task {
    private int epicId;

    public Subtask(String name, String description, Status status, int epicId) {
        super(name, description, status);
        if (epicId == this.id && this.id != 0) {
            throw new IllegalArgumentException("Подзадача не может ссылаться на себя как на эпик");
        }
        this.epicId = epicId;
    }

    public int getEpicId() {
        return epicId;
    }

    public void setEpicId(int epicId) {
        if (epicId == this.id) {
            throw new IllegalArgumentException("Подзадача не может ссылаться на себя как на эпик");
        }
        this.epicId = epicId;
    }

    @Override
    public String toString() {
        return "Tasks.ru.itpark.test.taskmanager.SubTask{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", id=" + id +
                ", status=" + status +
                ", epicId=" + epicId +
                '}';
    }
}
