import javax.swing.*;

public class MarkCompletedFeature {

    public static void show(TaskWindow window) {

        int id = window.getSelectedTaskId();

        if (id == -1) {
            return;
        }

        Task task = window.getTaskStore().findTask(
                window.getUser().getUsername(), id
        );

        if (task != null) {
            task.setCompleted(true);

            window.getTaskStore().saveTasks();
            window.refreshTable();

            JOptionPane.showMessageDialog(
                    window.getFrame(),
                    "Task Marked as Completed!"
            );
        }
    }
}
