import java.io.*;
import java.util.ArrayList;

public class TaskStore {
    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.dat";
    private int nextId = 1;

    public TaskStore() {
        loadTasks();
        updateNextId();
    }

    public void addTask(Task task) {
        tasks.add(task);
        updateNextId();
        saveTasks();
    }

    public ArrayList<Task> getTasks(String username) {
        ArrayList<Task> result = new ArrayList<>();

        for (Task task : tasks) {
            if (task.getUsername().equals(username)) {
                result.add(task);
            }
        }

        return result;
    }

    public Task findTask(String username, int id) {
        for (Task task : tasks) {
            if (task.getUsername().equals(username)
                    && task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public void deleteTask(String username, int id) {
        tasks.removeIf(task ->
                task.getUsername().equals(username)
                && task.getId() == id
        );
        saveTasks();
    }

    public int getNextId() {
        return nextId++;
    }

    public void saveTasks() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(tasks);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadTasks() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            tasks = (ArrayList<Task>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void updateNextId() {
        for (Task task : tasks) {
            if (task.getId() >= nextId) {
                nextId = task.getId() + 1;
            }
        }
    }
}
