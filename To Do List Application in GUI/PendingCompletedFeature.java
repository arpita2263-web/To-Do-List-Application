import javax.swing.*;
import java.util.ArrayList;

public class PendingCompletedFeature {

    public static void show(TaskWindow window) {

        String[] options = {"Pending", "Completed"};

        String choice = (String) JOptionPane.showInputDialog(
                window.getFrame(),
                "Select Task Status:",
                "Task List",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == null) {
            return;
        }

        StringBuilder result = new StringBuilder();

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        for (Task task : tasks) {

            if ((choice.equals("Pending") && !task.isCompleted())
                    || (choice.equals("Completed") && task.isCompleted())) {

                result.append("ID: ").append(task.getId())
                        .append("\nTitle: ").append(task.getTitle())
                        .append("\nDue Date: ").append(task.getDueDate())
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("No ").append(choice).append(" tasks found.");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                window.getFrame(),
                new JScrollPane(area),
                choice + " Tasks",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
