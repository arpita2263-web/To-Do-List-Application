import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TaskWindow {

    private User user;
    private TaskStore taskStore;
    private JFrame frame;
    private JTable table;
    private DefaultTableModel model;

    public TaskWindow(User user, TaskStore taskStore) {
        this.user = user;
        this.taskStore = taskStore;

        frame = new JFrame("To Do List Dashboard");
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel heading = new JLabel(
                "Welcome " + user.getUsername(),
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        String[] columns = {
                "ID", "Title", "Description",
                "Due Date", "Priority", "Category", "Status"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));

        addButton(buttonPanel, "Add Task",
                () -> AddTaskFeature.show(this));

        addButton(buttonPanel, "Edit Task",
                () -> EditTaskFeature.show(this));

        addButton(buttonPanel, "Delete Task",
                () -> DeleteTaskFeature.show(this));

        addButton(buttonPanel, "Mark Completed",
                () -> MarkCompletedFeature.show(this));

        addButton(buttonPanel, "Pending/Completed",
                () -> PendingCompletedFeature.show(this));

        addButton(buttonPanel, "Due Date",
                () -> DueDateFeature.show(this));

        addButton(buttonPanel, "Search Task",
                () -> SearchTaskFeature.show(this));

        addButton(buttonPanel, "Priority",
                () -> PriorityFeature.show(this));

        addButton(buttonPanel, "Category",
                () -> CategoryFeature.show(this));

        addButton(buttonPanel, "Reminder",
                () -> ReminderFeature.show(this));

        addButton(buttonPanel, "Task Summary",
                () -> TaskSummaryFeature.show(this));

        addButton(buttonPanel, "Save Data",
                () -> SaveDataFeature.show(this));

        addButton(buttonPanel, "Show All",
                () -> refreshTable());

        addButton(buttonPanel, "Logout", () -> {
            frame.dispose();
            new LoginWindow(new UserStore(), taskStore);
        });

        frame.add(heading, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        frame.setVisible(true);
    }

    private void addButton(JPanel panel, String name, Runnable action) {
        JButton button = new JButton(name);
        button.addActionListener(e -> action.run());
        panel.add(button);
    }

    public void refreshTable() {
        model.setRowCount(0);

        for (Task task : taskStore.getTasks(user.getUsername())) {
            FeatureHelper.addRow(model, task);
        }
    }

    public int getSelectedTaskId() {
        return FeatureHelper.selectedId(table);
    }

    public User getUser() {
        return user;
    }

    public TaskStore getTaskStore() {
        return taskStore;
    }

    public JFrame getFrame() {
        return frame;
    }

    public JTable getTable() {
        return table;
    }
}
