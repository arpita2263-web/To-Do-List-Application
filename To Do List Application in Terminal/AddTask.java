import java.util.Scanner;

public class AddTask {

    public static void add(Scanner sc, TaskManager manager) {

        System.out.print("Enter Task Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        String date;

        while (true) {

            System.out.print("Enter Due Date (YYYY-MM-DD): ");
            date = sc.nextLine();

            if (DueDate.isValid(date)) {
                break;
            }

            System.out.println("Invalid Date! Try Again.");
        }

        Priority.showOptions();

        System.out.print("Choose Priority: ");
        int p = Integer.parseInt(sc.nextLine());

        Category.showOptions();

        System.out.print("Choose Category: ");
        int c = Integer.parseInt(sc.nextLine());

        Task task = new Task(
                title,
                description,
                date,
                Priority.getPriority(p),
                Category.getCategory(c)
        );

        manager.addTask(task);

        System.out.println("Task Added Successfully!");
    }
}
