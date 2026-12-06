import javax.swing.*;
import java.util.ArrayList;

public class PriorityFeature {

    public static void show(TaskWindow window) {

        String[] priorities = {"High", "Medium", "Low"};

        String choice = (String) JOptionPane.showInputDialog(
                window.getFrame(),
                "Select Priority:",
                "Priority Filter",
                JOptionPane.QUESTION_MESSAGE,
                null,
                priorities,
                priorities[0]
        );

        if (choice == null) {
            return;
        }

        StringBuilder result = new StringBuilder();

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        for (Task task : tasks) {

            if (task.getPriority().equals(choice)) {
                result.append("Title: ").append(task.getTitle())
                        .append("\nPriority: ").append(task.getPriority())
                        .append("\nStatus: ").append(task.getStatus())
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("No tasks found for this priority.");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                window.getFrame(),
                new JScrollPane(area),
                choice + " Priority Tasks",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
