import javax.swing.*;
import java.time.LocalDate;

public class EditTaskFeature {

    public static void show(TaskWindow window) {

        int id = window.getSelectedTaskId();

        if (id == -1) {
            return;
        }

        Task task = window.getTaskStore().findTask(
                window.getUser().getUsername(), id
        );

        if (task == null) {
            return;
        }

        JTextField titleField = new JTextField(task.getTitle());
        JTextField descriptionField =
                new JTextField(task.getDescription());

        JTextField dateField =
                new JTextField(task.getDueDate().toString());

        JComboBox<String> priorityBox =
                new JComboBox<>(new String[]{"High", "Medium", "Low"});

        priorityBox.setSelectedItem(task.getPriority());

        JComboBox<String> categoryBox =
                new JComboBox<>(new String[]{
                        "Study", "Personal", "Work", "Other"
                });

        categoryBox.setSelectedItem(task.getCategory());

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
                "Edit Task",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                if (titleField.getText().isBlank()) {
                    JOptionPane.showMessageDialog(
                            window.getFrame(),
                            "Task title is required!"
                    );
                    return;
                }

                task.setTitle(titleField.getText());
                task.setDescription(descriptionField.getText());

                task.setDueDate(
                        LocalDate.parse(dateField.getText())
                );

                task.setPriority(
                        priorityBox.getSelectedItem().toString()
                );

                task.setCategory(
                        categoryBox.getSelectedItem().toString()
                );

                window.getTaskStore().saveTasks();
                window.refreshTable();

                JOptionPane.showMessageDialog(
                        window.getFrame(),
                        "Task Updated Successfully!"
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        window.getFrame(),
                        "Please enter a valid date!"
                );
            }
        }
    }
}
