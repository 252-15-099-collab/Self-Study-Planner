import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Manager manager = new Manager();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        while (true) {

            System.out.println("\n===== STUDENT STUDY PLANNER =====");
            System.out.println("1. Add Task:");
            System.out.println("2. View Tasks:");
            System.out.println("3. Mark Task as DONE:");
            System.out.println("4. Mark Task as UNDONE:");
            System.out.println("5. Delete Task:");
            System.out.println("6. Exit:");

            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter task name: ");
                    String title = sc.nextLine();

                    System.out.print(
                            "Enter deadline (dd-MM-yyyy HH:mm): ");

                    String date = sc.nextLine();

                    try {
                        LocalDateTime deadline =
                                LocalDateTime.parse(date, formatter);
                        manager.addTask(title, deadline);

                    } catch (Exception e) {
                        System.out.println(
                                "Invalid date format!");
                    }

                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter task ID: ");
                    int completeId = sc.nextInt();

                    manager.completeTask(completeId);
                    break;

                case 4:
                    System.out.print("Enter task ID: ");
                    int undoId = sc.nextInt();

                    manager.undoTask(undoId);
                    break;

                case 5:

                    System.out.print("Enter task ID: ");
                    int deleteId = sc.nextInt();
                    manager.deleteTask(deleteId);
                    break;

                case 6:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
