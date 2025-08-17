public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        // Тест по созданию задач

        Task task1 = new Task("Покупки", "Купить продукты", Status.NEW);
        manager.createTask(task1);

        Epic epic1 = new Epic("Переезд", "Организация переезда");
        manager.createEpic(epic1);

        SubTask subTask1 = new SubTask("Упаковка", "Упаковать вещи", Status.NEW, epic1.getId());
        manager.createSubtask(subTask1);

        // Тест по выводу задач

        System.out.println("Все задачи: " + manager.getAllTasks());
        System.out.println("Все подзадачи: " manager.getAllSubtasks());
        System.out.println("Все эпики: " + manager.getAllEpics());

        // Тест обновлению статусов

        subTask1.setStatus(Status.DONE);
        manager.updateSubtask(subTask1);
        System.out.println("Эпик после обновления стал: " + manager.getEpicById(epic1.getId()));

        // Тест по удалению задач

        manager.deleteTaskById(task1.getId());
        manager.deleteEpicById(epic1.getId());
    }
}
