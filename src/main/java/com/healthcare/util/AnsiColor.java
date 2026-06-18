package com.healthcare.util;

/**
 * ANSI escape codes for console coloring when supported.
 */
public final class AnsiColor {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String BOLD = "\u001B[1m";

    private static final boolean SUPPORTED = !Boolean.getBoolean("com.healthcare.disableAnsi")
            && System.console() != null;

    private AnsiColor() {
    }

    /**
     * Applies color when ANSI output is supported.
     *
     * @param text text to color
     * @param color ANSI color code
     * @return colored or plain text
     */
    public static String colorize(String text, String color) {
        if (!SUPPORTED) {
            return text;
        }
        return color + text + RESET;
    }
}
