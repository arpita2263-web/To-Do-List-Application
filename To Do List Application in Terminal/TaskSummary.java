public class TaskSummary {

    public static void show(TaskManager manager) {

        int total = manager.getTasks().size();
        int completed = 0;

        for (Task task : manager.getTasks()) {

            if (task.isCompleted()) {
                completed++;
            }
        }

        int pending = total - completed;

        System.out.println("Total Tasks: " + total);
        System.out.println("Completed Tasks: " + completed);
        System.out.println("Pending Tasks: " + pending);
    }
}
