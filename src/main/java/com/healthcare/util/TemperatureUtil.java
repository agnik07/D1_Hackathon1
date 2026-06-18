package com.healthcare.util;

/**
 * Temperature conversion utilities.
 */
public final class TemperatureUtil {

    private TemperatureUtil() {
    }

    /**
     * Converts Celsius to Fahrenheit.
     *
     * @param celsius temperature in Celsius
     * @return temperature in Fahrenheit
     */
    public static double toFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    /**
     * Converts Fahrenheit to Celsius.
     *
     * @param fahrenheit temperature in Fahrenheit
     * @return temperature in Celsius
     */
    public static double toCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    /**
     * Formats a Celsius value as Fahrenheit with one decimal place.
     *
     * @param celsius temperature in Celsius
     * @return formatted Fahrenheit string
     */
    public static String formatFahrenheit(double celsius) {
        return String.format("%.1f°F", toFahrenheit(celsius));
    }
}
