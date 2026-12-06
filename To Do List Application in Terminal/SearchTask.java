import java.util.Scanner;

public class SearchTask {

    public static void search(Scanner sc, TaskManager manager) {

        System.out.print("Enter Task Name: ");
        String keyword = sc.nextLine();

        boolean found = false;

        for (Task task : manager.getTasks()) {

            if (task.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase())) {

                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Task Not Found!");
        }
    }
}
