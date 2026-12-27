import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class blueprint {
    private String title;
    private LocalDateTime deadline;
    private boolean completed;
    public blueprint(String title, LocalDateTime deadline) {
        this.title = title;
        this.deadline = deadline;
        this.completed = false;
    }
    public String getTitle() {
        return title;
    }
    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public void markUndone() {
        completed = false;
    }

    public void displayTask() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("\nTask: " + title);
        System.out.println("Deadline: " +
                deadline.format(formatter));
        if (completed) {
            System.out.println("Status: DONE");
            return;
        }

LocalDateTime now=LocalDateTime.now();
        Duration duration =Duration.between(LocalDateTime.now(),deadline);

        long seconds = duration.getSeconds();

        if (seconds > 0) {

            long days = seconds / 86400;
            long hours = (seconds % 86400) / 3600;
            long minutes = (seconds % 3600) / 60;

            System.out.println("Status: UNDONE");
            System.out.println("Time remaining: " +
                    days + " days, " +
                    hours + " hours, " +
                    minutes + " minutes");

        } else {

            long overdueSeconds = Math.abs(seconds);

            long days = overdueSeconds / 86400;
            long hours = (overdueSeconds % 86400) / 3600;
            long minutes = (overdueSeconds % 3600) / 60;

            System.out.println("Status: OVERDUE");
            System.out.println("Overdue by: " +
                    days + " days, " +
                    hours + " hours, " +
                    minutes + " minutes");
        }

        System.out.println("--------------------------");
    }
}


