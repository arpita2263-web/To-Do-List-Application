import javax.swing.*;
import java.awt.*;

public class LoginWindow {

    private UserStore userStore;
    private TaskStore taskStore;

    public LoginWindow(UserStore userStore, TaskStore taskStore) {
        this.userStore = userStore;
        this.taskStore = taskStore;

        JFrame frame = new JFrame("To Do List - Login");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            User user = this. userStore.login(username, password);

            if (user != null) {
                JOptionPane.showMessageDialog(frame, "Login Successful!");
                frame.dispose();
                new TaskWindow(user,this. taskStore);
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Invalid Username or Password!");
            }
        });

        registerButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (username.isBlank() || password.isBlank()) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter username and password!");
                return;
            }

            boolean success = this. userStore.register(username, password);

            if (success) {
                JOptionPane.showMessageDialog(frame,
                        "Registration Successful!");
            } else {
                JOptionPane.showMessageDialog(frame,
                        "Username Already Exists!");
            }
        });

        frame.setVisible(true);
    }
}
