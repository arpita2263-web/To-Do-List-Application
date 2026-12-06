import java.util.ArrayList;

public class UserManager {

    private ArrayList<User> users;

    public UserManager(ArrayList<User> users) {
        this.users = users;
    }

    public boolean register(String username, String password) {

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }

        users.add(new User(username, password));
        return true;
    }

    public boolean login(String username, String password) {

        for (User user : users) {
            if (user.getUsername().equals(username)
                    && user.getPassword().equals(password)) {
                return true;
            }
        }

        return false;
    }
}
