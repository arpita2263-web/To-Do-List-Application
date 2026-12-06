public class Priority {

    public static void showOptions() {

        System.out.println("1. High");
        System.out.println("2. Medium");
        System.out.println("3. Low");
    }

    public static String getPriority(int choice) {

        switch (choice) {

            case 1:
                return "High";

            case 2:
                return "Medium";

            case 3:
                return "Low";

            default:
                return "Medium";
        }
    }
}
