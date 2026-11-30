import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Date/time helper using the format DD-MM-YYYY_HH:MM:SS. */
public final class TimeHelper {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy_HH:mm:ss");

    private TimeHelper() {}

    public static String now() {
        return LocalDateTime.now().format(FORMAT);
    }

    public static String format(LocalDateTime time) {
        return time.format(FORMAT);
    }

    /** Returns null when the text is not a valid time. */
    public static LocalDateTime parse(String text) {
        try {
            return LocalDateTime.parse(text, FORMAT);
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }
}
