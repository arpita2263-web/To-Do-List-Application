import java.util.Scanner;

public class DeleteTask {

    public static void delete(Scanner sc, TaskManager manager) {

        manager.showAllTasks();

        if (manager.getTasks().isEmpty()) {
            return;
        }

        System.out.print("Enter Task Number: ");
        int index = Integer.parseInt(sc.nextLine()) - 1;

        if (index >= 0 && index < manager.getTasks().size()) {

            manager.deleteTask(index);

            System.out.println("Task Deleted Successfully!");

        } else {

            System.out.println("Invalid Task Number!");
        }
    }
}
