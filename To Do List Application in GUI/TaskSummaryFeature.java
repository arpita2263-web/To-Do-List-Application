import javax.swing.*;
import java.util.ArrayList;

public class TaskSummaryFeature {

    public static void show(TaskWindow window) {

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        int total = tasks.size();
        int completed = 0;
        int pending = 0;

        for (Task task : tasks) {

            if (task.isCompleted()) {
                completed++;
            } else {
                pending++;
            }
        }

        String summary =
                "===== TASK SUMMARY =====\n\n"
                + "Total Tasks: " + total + "\n"
                + "Completed Tasks: " + completed + "\n"
                + "Pending Tasks: " + pending;

        JOptionPane.showMessageDialog(
                window.getFrame(),
                summary,
                "Task Summary",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
