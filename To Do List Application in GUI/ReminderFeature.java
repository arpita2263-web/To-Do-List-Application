import javax.swing.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class ReminderFeature {

    public static void show(TaskWindow window) {

        LocalDate today = LocalDate.now();
        LocalDate upcoming = today.plusDays(2);

        StringBuilder result = new StringBuilder();

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        for (Task task : tasks) {

            if (!task.isCompleted()
                    && !task.getDueDate().isBefore(today)
                    && !task.getDueDate().isAfter(upcoming)) {

                result.append("Reminder: ")
                        .append(task.getTitle())
                        .append("\nDue Date: ")
                        .append(task.getDueDate())
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("No upcoming reminders!");
        }

        JOptionPane.showMessageDialog(
                window.getFrame(),
                result.toString(),
                "Task Reminder",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
