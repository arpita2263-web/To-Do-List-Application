import javax.swing.*;
import java.util.ArrayList;

public class CategoryFeature {

    public static void show(TaskWindow window) {

        String[] categories = {"Study", "Personal", "Work", "Other"};

        String choice = (String) JOptionPane.showInputDialog(
                window.getFrame(),
                "Select Category:",
                "Category Filter",
                JOptionPane.QUESTION_MESSAGE,
                null,
                categories,
                categories[0]
        );

        if (choice == null) {
            return;
        }

        StringBuilder result = new StringBuilder();

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        for (Task task : tasks) {

            if (task.getCategory().equals(choice)) {
                result.append("Title: ").append(task.getTitle())
                        .append("\nCategory: ").append(task.getCategory())
                        .append("\nDue Date: ").append(task.getDueDate())
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("No tasks found in this category.");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                window.getFrame(),
                new JScrollPane(area),
                choice + " Category Tasks",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
