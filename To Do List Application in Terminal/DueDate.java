import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DueDate {

    public static boolean isValid(String date) {

        try {
            LocalDate.parse(date);
            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
