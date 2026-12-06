import javax.swing.*;
import java.util.ArrayList;

public class SearchTaskFeature {

    public static void show(TaskWindow window) {

        String keyword = JOptionPane.showInputDialog(
                window.getFrame(),
                "Enter task title, description or category:"
        );

        if (keyword == null || keyword.isBlank()) {
            return;
        }

        StringBuilder result = new StringBuilder();

        ArrayList<Task> tasks = window.getTaskStore()
                .getTasks(window.getUser().getUsername());

        for (Task task : tasks) {

            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || task.getDescription().toLowerCase()
                    .contains(keyword.toLowerCase())
                    || task.getCategory().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.append("ID: ").append(task.getId())
                        .append("\nTitle: ").append(task.getTitle())
                        .append("\nCategory: ").append(task.getCategory())
                        .append("\nStatus: ").append(task.getStatus())
                        .append("\n\n");
            }
        }

        if (result.length() == 0) {
            result.append("No matching task found!");
        }

        JTextArea area = new JTextArea(result.toString());
        area.setEditable(false);

        JOptionPane.showMessageDialog(
                window.getFrame(),
                new JScrollPane(area),
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
