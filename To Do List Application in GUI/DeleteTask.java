import javax.swing.*;

public class DeleteTaskFeature {

    public static void show(TaskWindow window) {

        int id = window.getSelectedTaskId();

        if (id == -1) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                window.getFrame(),
                "Are you sure you want to delete this task?",
                "Delete Task",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            window.getTaskStore().deleteTask(
                    window.getUser().getUsername(), id
            );

            window.refreshTable();

            JOptionPane.showMessageDialog(
                    window.getFrame(),
                    "Task Deleted Successfully!"
            );
        }
    }
}
