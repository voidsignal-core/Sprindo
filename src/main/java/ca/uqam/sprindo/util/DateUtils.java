package ca.uqam.sprindo.util;

import java.text.spi.DateFormatProvider;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateUtils {

    private DateUtils() {
        throw new IllegalStateException("Utility class");
    }

    public static LocalDate parseDate(String date) throws DateTimeParseException {
        DateTimeFormatter formateur = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.parse(date, formateur);
    }
}
