package dev.perfectbogus.time;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.Locale;

/**
 * 15 easy challenges to get familiar with the java.time API
 * (LocalDate, LocalTime, LocalDateTime, Duration, Period, DayOfWeek, ZoneId...).
 *
 * General rules:
 *  - Use the java.time classes, not java.util.Date or Calendar.
 *  - Do not do date arithmetic by hand (days in a month, leap years...): let the API do it.
 *  - Never depend on the computer's own time zone or on today's date:
 *    everything you need comes in the parameters.
 */
public class DateTimeBasicsChallenge {

    // ---------------------------------------------------------------
    // Challenge 1: parseDate
    // The text has the format dd/MM/yyyy (example: "15/03/2024").
    // Return the LocalDate. A date that does not exist ("31/02/2024",
    // "29/02/2023", "00/01/2024") must throw a DateTimeParseException:
    // it must NOT be fixed to the nearest valid date.
    //
    // Example: "15/03/2024" -> 2024-03-15
    // ---------------------------------------------------------------
    private static final DateTimeFormatter PARSER =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    public static LocalDate parseDate(String text) {
        return LocalDate.parse(text, PARSER);
    }

    // ---------------------------------------------------------------
    // Challenge 2: formatDate
    // Return the date as: full English day name, a comma, the day of the month
    // (no leading zero), the full English month name and the year.
    //
    // Example: 2024-03-15 -> "Friday, 15 March 2024"
    //          2024-01-01 -> "Monday, 1 January 2024"
    // ---------------------------------------------------------------
    private static final DateTimeFormatter PRINTER =
            DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy", Locale.ENGLISH);

    public static String formatDate(LocalDate date) {
        return date.format(PRINTER);
    }

    // ---------------------------------------------------------------
    // Challenge 3: daysBetween
    // Return the number of days from `from` to `to`. It is negative when
    // `to` is before `from`, and 0 for the same day.
    //
    // Example: (2024-02-28, 2024-03-01) -> 2   (2024 is a leap year)
    //          (2024-03-01, 2024-02-28) -> -2
    // ---------------------------------------------------------------
    public static long daysBetween(LocalDate from, LocalDate to) {
        return ChronoUnit.DAYS.between(from, to);
    }

    // ---------------------------------------------------------------
    // Challenge 4: plusWorkingDays
    // Move forward `days` working days (Monday to Friday; Saturday and Sunday
    // are not working days). days >= 0 and can be 100,000. With 0 days the
    // start date is returned as it is, even if it is a weekend day.
    // The start day itself is never counted.
    //
    // Example: Friday 2024-03-15 + 1 -> Monday 2024-03-18
    //          Saturday 2024-03-16 + 1 -> Monday 2024-03-18
    //          Monday 2024-03-18 + 5 -> Monday 2024-03-25
    // ---------------------------------------------------------------
    public static LocalDate plusWorkingDays(LocalDate start, int days) {
        LocalDate date = start;
        int left = days;
        while (left > 0) {
            date = date.plusDays(1);
            DayOfWeek day = date.getDayOfWeek();
            if (day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY) {
                left--;
            }
        }
        return date;
    }

    // ---------------------------------------------------------------
    // Challenge 5: daysUntilBirthday
    // Return how many days from `today` until the next birthday of someone born
    // on `birthDate` (any year in the past). If the birthday is today, the
    // answer is 0. Someone born on 29 February celebrates on 28 February in the
    // years that are not leap years.
    //
    // Example: (born 1990-06-15, today 2024-06-10) -> 5
    //          (born 1990-06-15, today 2024-06-16) -> 364
    //          (born 2000-02-29, today 2023-02-01) -> 27   (28 Feb 2023)
    // ---------------------------------------------------------------
    public static long daysUntilBirthday(LocalDate birthDate, LocalDate today) {
        LocalDate next = birthDate.withYear(today.getYear());
        if (next.isBefore(today)) {
            next = birthDate.withYear(today.getYear() + 1);
        }
        return ChronoUnit.DAYS.between(today, next);
    }

    // ---------------------------------------------------------------
    // Challenge 6: lastDayOfMonth
    // Return the last day of the given month (month is 1 to 12).
    //
    // Example: (2024, 2) -> 2024-02-29
    //          (2023, 2) -> 2023-02-28
    //          (2024, 12) -> 2024-12-31
    // ---------------------------------------------------------------
    public static LocalDate lastDayOfMonth(int year, int month) {
        return LocalDate.of(year, month, 1).with(TemporalAdjusters.lastDayOfMonth());
    }

    // ---------------------------------------------------------------
    // Challenge 7: ageInYears
    // Return the complete years between `birth` and `today` (birth is not after
    // today). The person has one more year only when today is on or after
    // the birthday of that year. (Births on 29 February are not tested.)
    //
    // Example: (2000-06-15, 2024-06-14) -> 23
    //          (2000-06-15, 2024-06-15) -> 24
    // ---------------------------------------------------------------
    public static int ageInYears(LocalDate birth, LocalDate today) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 8: nextWeekday
    // Return the first date AFTER `date` that falls on the given day of the week.
    // If `date` is already that day, the answer is 7 days later.
    //
    // Example: (Friday 2024-03-15, MONDAY) -> 2024-03-18
    //          (Friday 2024-03-15, FRIDAY) -> 2024-03-22
    // ---------------------------------------------------------------
    public static LocalDate nextWeekday(LocalDate date, DayOfWeek day) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 9: formatDuration
    // Return the duration as HH:MM:SS: hours (at least two digits, and it can
    // be more than 24 or even 100), then minutes and seconds with two digits.
    // The duration is not negative. Ignore any part smaller than a second.
    //
    // Example: 2 hours 5 minutes 30 seconds -> "02:05:30"
    //          26 hours                     -> "26:00:00"
    //          100 hours 1 second           -> "100:00:01"
    // ---------------------------------------------------------------
    public static String formatDuration(Duration duration) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 10: minutesUntil
    // Return how many minutes you wait from the time `from` until the next
    // time `to` (the same day or the next day). The times have no seconds.
    // If both are the same time the answer is 0.
    //
    // Example: (23:30, 00:15) -> 45
    //          (10:00, 09:00) -> 1380
    //          (08:00, 08:00) -> 0
    // ---------------------------------------------------------------
    public static long minutesUntil(LocalTime from, LocalTime to) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 11: endOfShift
    // A shift starts at `start` and lasts `hours` hours and `minutes` minutes
    // (both >= 0, hours can be thousands). Return the date and time when it ends.
    //
    // Example: (2024-02-28T22:30, 5 h, 45 min)  -> 2024-02-29T04:15
    //          (2024-12-31T23:00, 2 h, 0 min)   -> 2025-01-01T01:00
    // ---------------------------------------------------------------
    public static LocalDateTime endOfShift(LocalDateTime start, int hours, int minutes) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 12: convertZone
    // `time` is the local time shown by a clock in the zone `fromZone`
    // (names like "Europe/Madrid", "America/New_York", "Asia/Tokyo", "UTC").
    // Return the local time shown at the same moment by a clock in `toZone`.
    // Summer time (DST) matters. Times that fall in a DST gap or overlap
    // are not tested.
    //
    // Example: (2024-03-15T12:00, "America/New_York", "Europe/London") -> 2024-03-15T16:00
    //          (2024-07-01T12:00, "America/New_York", "Europe/London") -> 2024-07-01T17:00
    // ---------------------------------------------------------------
    public static LocalDateTime convertZone(LocalDateTime time, String fromZone, String toZone) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 13: isoWeekNumber
    // Return the ISO-8601 week number (1 to 53) of the date. The first week
    // of a year is the one with the first Thursday, so the first days of
    // January can be in week 52 or 53 of the year before, and the last
    // days of December can be in week 1 of the next year.
    //
    // Example: 2024-01-01 -> 1
    //          2021-01-03 -> 53
    //          2024-12-30 -> 1
    // ---------------------------------------------------------------
    public static int isoWeekNumber(LocalDate date) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 14: datesOnWeekday
    // Return all the dates of the given month that fall on the given day of the
    // week, in order from the first to the last. (month is 1 to 12)
    //
    // Example: (2024, 2, SATURDAY) -> 2024-02-03, 10, 17, 24
    //          (2024, 3, FRIDAY)   -> 2024-03-01, 08, 15, 22, 29
    // ---------------------------------------------------------------
    public static List<LocalDate> datesOnWeekday(int year, int month, DayOfWeek day) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    // ---------------------------------------------------------------
    // Challenge 15: fromEpochSeconds
    // `seconds` is the number of seconds since 1970-01-01T00:00:00 UTC (it can be
    // negative). Return the local date and time shown by a clock in `zone`
    // at that moment.
    //
    // Example: (0, "UTC")                 -> 1970-01-01T00:00
    //          (1700000000, "UTC")        -> 2023-11-14T22:13:20
    //          (-1, "UTC")                -> 1969-12-31T23:59:59
    //          (0, "Asia/Tokyo")          -> 1970-01-01T09:00
    // ---------------------------------------------------------------
    public static LocalDateTime fromEpochSeconds(long seconds, String zone) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
