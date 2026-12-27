import java.time.LocalDateTime;
import java.util.ArrayList;

public class Manager {

    private ArrayList<blueprint> tasks = new ArrayList<>();

    public void addTask(String title, LocalDateTime deadline) {
        tasks.add(new blueprint(title, deadline));
        System.out.println("Task added successfully!");
    }

    public void viewTasks() {

        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {

            System.out.println("\nTask ID: " + (i + 1));
            tasks.get(i).displayTask();
        }
    }

    public void completeTask(int id) {

        if (id >= 1 && id <= tasks.size()) {
            tasks.get(id - 1).markCompleted();
            System.out.println("Task marked as DONE!");
        } else {
            System.out.println("Invalid task ID.");
        }
    }

    public void undoTask(int id) {

        if (id >= 1 && id <= tasks.size()) {
            tasks.get(id - 1).markUndone();
            System.out.println("Task marked as UNDONE!");
        } else {
            System.out.println("Invalid task ID.");
        }
    }

    public void deleteTask(int id) {

        if (id >= 1 && id <= tasks.size()) {
            tasks.remove(id - 1);
            System.out.println("Task deleted!");
        } else {
            System.out.println("Invalid task ID.");
        }
    }
}


