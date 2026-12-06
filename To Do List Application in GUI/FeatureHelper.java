import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FeatureHelper {

    public static int selectedId(JTable table) {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(null,
                    "Please select a task!");
            return -1;
        }

        return Integer.parseInt(
                table.getValueAt(row, 0).toString()
        );
    }

    public static void addRow(DefaultTableModel model, Task task) {

        model.addRow(new Object[]{
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getCategory(),
                task.getStatus()
        });
    }
}
