public class Category {

    public static void showOptions() {

        System.out.println("1. Study");
        System.out.println("2. Personal");
        System.out.println("3. Work");
        System.out.println("4. Other");
    }

    public static String getCategory(int choice) {

        switch (choice) {

            case 1:
                return "Study";

            case 2:
                return "Personal";

            case 3:
                return "Work";

            case 4:
                return "Other";

            default:
                return "Other";
        }
    }
}
