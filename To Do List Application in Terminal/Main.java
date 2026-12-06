import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
@SuppressWarnings("unchecked")
        ArrayList<User> users =
                (ArrayList<User>) FileManager.load(
                        "users.dat",
                        new ArrayList<User>()
                );

        UserManager userManager = new UserManager(users);

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       TO DO LIST APPLICATION");
            System.out.println("====================================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose an option: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input!");
                continue;
            }

            if (choice == 1) {

                System.out.print("Enter Username: ");
                String username = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (userManager.register(username, password)) {

                    FileManager.save(users, "users.dat");

                    System.out.println("Registration Successful!");

                } else {

                    System.out.println("Username Already Exists!");
                }

            } else if (choice == 2) {

                System.out.print("Enter Username: ");
                String username = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                if (userManager.login(username, password)) {

                    System.out.println("Login Successful!");
@SuppressWarnings("unchecked")
                    TaskManager manager = new TaskManager(
                            (ArrayList<Task>) FileManager.load(
                                    username + "_tasks.dat",
                                    new ArrayList<Task>()
                            )
                    );

                    boolean loggedIn = true;

                    while (loggedIn) {

                        System.out.println("\n====================================");
                        System.out.println("           TODO DASHBOARD");
                        System.out.println("====================================");

                        System.out.println("1. Add Task");
                        System.out.println("2. Edit Task");
                        System.out.println("3. Delete Task");
                        System.out.println("4. Mark as Completed");
                        System.out.println("5. Pending Task List");
                        System.out.println("6. Completed Task List");
                        System.out.println("7. View All Tasks");
                        System.out.println("8. Due Date");
                        System.out.println("9. Search Task");
                        System.out.println("10. Priority");
                        System.out.println("11. Category");
                        System.out.println("12. Reminder");
                        System.out.println("13. Task Summary");
                        System.out.println("14. Save Data");
                        System.out.println("15. Logout");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Choose an option: ");

                        int option;

                        try {
                            option = Integer.parseInt(sc.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid Input!");
                            continue;
                        }

                        switch (option) {

                            case 1:
                                AddTask.add(sc, manager);
                                break;

                            case 2:
                                EditTask.edit(sc, manager);
                                break;

                            case 3:
                                DeleteTask.delete(sc, manager);
                                break;

                            case 4:
                                TaskStatus.complete(sc, manager);
                                break;

                            case 5:
                                manager.showPendingTasks();
                                break;

                            case 6:
                                manager.showCompletedTasks();
                                break;

                            case 7:
                                manager.showAllTasks();
                                break;

                            case 8:
                                manager.showAllTasks();
                                break;

                            case 9:
                                SearchTask.search(sc, manager);
                                break;

                            case 10:
                                Priority.showOptions();
                                break;

                            case 11:
                                Category.showOptions();
                                break;

                            case 12:
                                Reminder.show(manager);
                                break;

                            case 13:
                                TaskSummary.show(manager);
                                break;

                            case 14:
                                FileManager.save(
                                        manager.getTasks(),
                                        username + "_tasks.dat"
                                );
                                break;

                            case 15:

                                FileManager.save(
                                        manager.getTasks(),
                                        username + "_tasks.dat"
                                );

                                loggedIn = false;

                                System.out.println("Logout Successful!");
                                break;
                                case 0:
    System.out.println("Returning to Main Menu...");
    loggedIn = false;
    break;
                            default:
                                System.out.println("Invalid Option!");
                        }
                    }

                } else {

                    System.out.println("Invalid Username or Password!");
                }

            } else if (choice == 3) {

                System.out.println("Thank You For Using Our Application!");
                sc.close();
                return;

            } else {

                System.out.println("Invalid Option!");
            }
        }
    }
}
