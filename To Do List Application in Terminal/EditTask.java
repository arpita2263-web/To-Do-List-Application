import java.util.Scanner;

public class EditTask {

    public static void edit(Scanner sc, TaskManager manager) {

        manager.showAllTasks();

        if (manager.getTasks().isEmpty()) {
            return;
        }

        System.out.print("Enter Task Number: ");
        int index = Integer.parseInt(sc.nextLine()) - 1;

        if (index < 0 || index >= manager.getTasks().size()) {
            System.out.println("Invalid Task Number!");
            return;
        }

        Task task = manager.getTasks().get(index);

        System.out.print("New Title: ");
        task.setTitle(sc.nextLine());

        System.out.print("New Description: ");
        task.setDescription(sc.nextLine());

        System.out.print("New Due Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        if (DueDate.isValid(date)) {
            task.setDueDate(date);
        } else {
            System.out.println("Invalid Date. Old Date Kept.");
        }

        Priority.showOptions();

        System.out.print("New Priority: ");
        int p = Integer.parseInt(sc.nextLine());

        task.setPriority(Priority.getPriority(p));

        Category.showOptions();

        System.out.print("New Category: ");
        int c = Integer.parseInt(sc.nextLine());

        task.setCategory(Category.getCategory(c));

        System.out.println("Task Updated Successfully!");
    }
}
