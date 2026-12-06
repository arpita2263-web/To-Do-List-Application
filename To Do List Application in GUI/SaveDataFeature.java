import javax.swing.*;

public class SaveDataFeature {

    public static void show(TaskWindow window) {

        window.getTaskStore().saveTasks();

        JOptionPane.showMessageDialog(
                window.getFrame(),
                "All Tasks Saved Successfully!"
        );
    }
}
