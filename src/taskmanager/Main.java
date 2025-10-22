package java.taskmanager;

public class Main {
    public static void main(String[] args) {

        TaskManager manager = Managers.getDefault();


        Task task1 = new Task("Покупки", "Купить продукты", Status.NEW);
        int taskId = manager.addNewTask(task1);

        Epic epic1 = new Epic("Переезд", "Организация переезда");
        int epicId = manager.addNewEpic(epic1);

        Subtask subtask1 = new Subtask("Упаковка", "Упаковать вещи", Status.NEW, epicId);
        int subtaskId = manager.addNewSubtask(subtask1);


        System.out.println("=== Все задачи ===");
        for (Task t : manager.getTasks()) {
            System.out.println(t);
        }

        System.out.println("\n=== Все эпики ===");
        for (Epic e : manager.getEpics()) {
            System.out.println(e);
        }

        System.out.println("\n=== Подзадачи эпика ===");
        for (Task t : manager.getEpicSubtasks(epicId)) {
            System.out.println("--> " + t);
        }

        System.out.println("\n=== История просмотров ===");
        for (Task t : manager.getHistory()) {
            System.out.println(t);
        }


        subtask1.setStatus(Status.DONE);
        manager.updateSubtask(subtask1);

        System.out.println("\n=== Эпик после обновления подзадачи ===");
        System.out.println(manager.getEpic(epicId));


        manager.removeTask(taskId);
        manager.removeEpic(epicId);

        System.out.println("\n=== После удаления ===");
        System.out.println("Задач: " + manager.getTasks().size());
        System.out.println("Эпиков: " + manager.getEpics().size());
        System.out.println("Подзадач: " + manager.getSubtasks().size());

        System.out.println("\n=== История после удаления (должна сохраниться) ===");
        for (Task t : manager.getHistory()) {
            System.out.println(t);
        }
    }
}