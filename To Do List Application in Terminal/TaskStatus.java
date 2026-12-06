import java.util.Scanner;

public class TaskStatus {

    public static void complete(Scanner sc, TaskManager manager) {

        manager.showAllTasks();

        if (manager.getTasks().isEmpty()) {
            return;
        }

        System.out.print("Enter Task Number: ");
        int index = Integer.parseInt(sc.nextLine()) - 1;

        if (index >= 0 && index < manager.getTasks().size()) {

            manager.getTasks().get(index).setCompleted(true);

            System.out.println("Task Marked as Completed!");

        } else {

            System.out.println("Invalid Task Number!");
        }
    }
}
