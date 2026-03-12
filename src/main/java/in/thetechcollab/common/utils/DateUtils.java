package in.thetechcollab.common.utils;

import in.thetechcollab.common.enums.CalendarType;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DateUtils {

    private static final ZoneId UTC = ZoneOffset.UTC;

    /* -------------------------------------------------------
       Current Time
    ------------------------------------------------------- */

    public static long getCurrentTimeInUTC() {
        return Instant.now().toEpochMilli();
    }

    public static long getCurrentTime(String timezone) {
        return ZonedDateTime.now(ZoneId.of(timezone))
                .toInstant()
                .toEpochMilli();
    }

    /* -------------------------------------------------------
       Today Helpers
    ------------------------------------------------------- */

    public static long getTodayStartUTC() {
        return LocalDate.now(UTC)
                .atStartOfDay(UTC)
                .toInstant()
                .toEpochMilli();
    }

    public static long getTodayEndUTC() {
        return LocalDate.now(UTC)
                .atTime(LocalTime.MAX)
                .atZone(UTC)
                .toInstant()
                .toEpochMilli();
    }

    public static long getStartOfDay(long timestamp, String timezone) {
        LocalDate date = Instant.ofEpochMilli(timestamp)
                .atZone(ZoneId.of(timezone))
                .toLocalDate();

        return date.atStartOfDay(ZoneId.of(timezone))
                .toInstant()
                .toEpochMilli();
    }

    public static long getEndOfDay(long timestamp, String timezone) {
        LocalDate date = Instant.ofEpochMilli(timestamp)
                .atZone(ZoneId.of(timezone))
                .toLocalDate();

        return date.atTime(LocalTime.MAX)
                .atZone(ZoneId.of(timezone))
                .toInstant()
                .toEpochMilli();
    }

    /* -------------------------------------------------------
       Date Conversion
    ------------------------------------------------------- */

    public static LocalDate getLocalDateFromMillis(long millis) {
        return Instant.ofEpochMilli(millis)
                .atZone(UTC)
                .toLocalDate();
    }

    public static LocalDate getLocalDateFromMillis(long millis, String timezone) {
        return Instant.ofEpochMilli(millis)
                .atZone(ZoneId.of(timezone))
                .toLocalDate();
    }

    public static String formatMillis(long millis, String pattern, String timezone) {
        return Instant.ofEpochMilli(millis)
                .atZone(ZoneId.of(timezone))
                .format(DateTimeFormatter.ofPattern(pattern));
    }

    public static long parseDate(String date, String pattern, String timezone) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.US);

        LocalDateTime dateTime = LocalDateTime.parse(date, formatter);

        return dateTime.atZone(ZoneId.of(timezone))
                .toInstant()
                .toEpochMilli();
    }

    /* -------------------------------------------------------
       Date Calculations
    ------------------------------------------------------- */

    public static int minutesBetweenTwoDates(long date1, long date2) {
        return (int) ChronoUnit.MINUTES.between(
                Instant.ofEpochMilli(date1),
                Instant.ofEpochMilli(date2)
        );
    }

    public static long daysBetween(long date1, long date2) {
        LocalDate start = getLocalDateFromMillis(date1);
        LocalDate end = getLocalDateFromMillis(date2);
        return ChronoUnit.DAYS.between(start, end);
    }

    public static long nightsBetween(long checkIn, long checkOut) {
        return daysBetween(checkIn, checkOut);
    }

    /* -------------------------------------------------------
       Add Time
    ------------------------------------------------------- */

    public static long addMinutes(long millis, int minutes) {
        return Instant.ofEpochMilli(millis)
                .plus(minutes, ChronoUnit.MINUTES)
                .toEpochMilli();
    }

    public static long addHours(long millis, int hours) {
        return Instant.ofEpochMilli(millis)
                .plus(hours, ChronoUnit.HOURS)
                .toEpochMilli();
    }

    public static long addDays(long millis, int days) {
        return Instant.ofEpochMilli(millis)
                .plus(days, ChronoUnit.DAYS)
                .toEpochMilli();
    }

    /* -------------------------------------------------------
       Expiry Helpers
    ------------------------------------------------------- */

    public static long getExpiryAfterMinutes(int minutes) {
        return Instant.now()
                .plus(minutes, ChronoUnit.MINUTES)
                .toEpochMilli();
    }

    public static boolean isExpired(long timestamp) {
        return Instant.now().toEpochMilli() > timestamp;
    }

    /* -------------------------------------------------------
       Calendar Addition
    ------------------------------------------------------- */

    public static long plusCalendarTypeInDate(long date,
                                              int unit,
                                              CalendarType calendarType,
                                              String timeZone) {

        LocalDateTime dateTime = Instant.ofEpochMilli(date)
                .atZone(ZoneId.of(timeZone))
                .toLocalDateTime();

        dateTime = switch (calendarType) {
            case WEEK -> dateTime.plusWeeks(unit);
            case MONTH -> dateTime.plusMonths(unit);
            case YEAR -> dateTime.plusYears(unit);
            default -> dateTime.plusDays(unit);
        };

        return dateTime.atZone(ZoneId.of(timeZone))
                .toInstant()
                .toEpochMilli();
    }

    /* -------------------------------------------------------
       Financial Year
    ------------------------------------------------------- */

    public static String getFinancialYear(long millis, String timezone) {

        LocalDate date = Instant.ofEpochMilli(millis)
                .atZone(ZoneId.of(timezone))
                .toLocalDate();

        int year = date.getYear();

        if (date.getMonthValue() < 4) {
            return String.format("%02d-%02d", (year - 1) % 100, year % 100);
        }

        return String.format("%02d-%02d", year % 100, (year + 1) % 100);
    }

}