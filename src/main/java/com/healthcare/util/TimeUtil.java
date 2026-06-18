package com.healthcare.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * Time-related helper utilities.
 */
public final class TimeUtil {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME
            .withZone(ZoneId.systemDefault());

    private TimeUtil() {
    }

    /**
     * Formats an instant for display.
     *
     * @param instant instant to format
     * @return formatted string
     */
    public static String formatInstant(Instant instant) {
        if (instant == null) {
            return "(unknown)";
        }
        return FORMATTER.format(instant);
    }
}

