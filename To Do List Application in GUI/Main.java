import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UserStore userStore = new UserStore();
            TaskStore taskStore = new TaskStore();

            new LoginWindow(userStore, taskStore);
        });
    }
}
