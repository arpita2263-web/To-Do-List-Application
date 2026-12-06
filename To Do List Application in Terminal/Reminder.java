import java.time.LocalDate;

public class Reminder {

    public static void show(TaskManager manager) {

        String today = LocalDate.now().toString();

        boolean found = false;

        for (Task task : manager.getTasks()) {

            if (!task.isCompleted()
                    && task.getDueDate().equals(today)) {

                System.out.println("Reminder: " + task.getTitle());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Tasks Due Today!");
        }
    }
}
