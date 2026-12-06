import javax.swing.*;
import java.time.LocalDate;

public class AddTaskFeature {

    public static void show(TaskWindow window) {

        JTextField titleField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField dateField = new JTextField();
        JComboBox<String> priorityBox =
                new JComboBox<>(new String[]{"High", "Medium", "Low"});

        JComboBox<String> categoryBox =
                new JComboBox<>(new String[]{
                        "Study", "Personal", "Work", "Other"
                });

        Object[] fields = {
                "Task Title:", titleField,
                "Description:", descriptionField,
                "Due Date (YYYY-MM-DD):", dateField,
                "Priority:", priorityBox,
                "Category:", categoryBox
        };

        int result = JOptionPane.showConfirmDialog(
                window.getFrame(),
                fields,
                "Add New Task",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                String title = titleField.getText();
                String description = descriptionField.getText();

                if (title.isBlank()) {
                    JOptionPane.showMessageDialog(
                            window.getFrame(),
                            "Task title is required!"
                    );
                    return;
                }

                LocalDate dueDate =
                        LocalDate.parse(dateField.getText());

                Task task = new Task(
                        window.getTaskStore().getNextId(),
                        window.getUser().getUsername(),
                        title,
                        description,
                        dueDate,
                        priorityBox.getSelectedItem().toString(),
                        categoryBox.getSelectedItem().toString()
                );

                window.getTaskStore().addTask(task);
                window.refreshTable();

                JOptionPane.showMessageDialog(
                        window.getFrame(),
                        "Task Added Successfully!"
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        window.getFrame(),
                        "Please enter a valid date (YYYY-MM-DD)!"
                );
            }
        }
    }
}
