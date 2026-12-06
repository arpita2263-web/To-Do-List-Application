import javax.swing.*;
import java.util.ArrayList;
import java.util.Comparator;

public class DueDateFeature {

    public static void show(TaskWindow window) {

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        tasks.sort(Comparator.comparing(Task::getDueDate));

        StringBuilder result = new StringBuilder();

        for (Task task : tasks) {
            result.append("Title: ").append(task.getTitle())
                    .append("\nDue Date: ").append(task.getDueDate())
                    .append("\nStatus: ").append(task.getStatus())
                    .append("\n\n");
        }

        if (tasks.isEmpty()) {
            result.append("No tasks available.");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                window.getFrame(),
                new JScrollPane(area),
                "Tasks by Due Date",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
