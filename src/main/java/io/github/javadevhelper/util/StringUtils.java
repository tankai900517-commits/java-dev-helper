package io.github.javadevhelper.util;

/**
 * Common string helpers for backend development.
 */
public final class StringUtils {

    private StringUtils() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isNotBlank(String value) {
        return !isBlank(value);
    }

    public static String toCamelCase(String value) {
        if (isBlank(value)) {
            return "";
        }

        String text = value.trim();
        StringBuilder builder = new StringBuilder(text.length());
        boolean upperNext = false;

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);

            if (isSeparator(current)) {
                upperNext = builder.length() > 0;
                continue;
            }

            char lower = Character.toLowerCase(current);
            if (builder.length() == 0) {
                builder.append(lower);
            } else if (upperNext) {
                builder.append(Character.toUpperCase(lower));
            } else {
                builder.append(lower);
            }

            upperNext = false;
        }

        return builder.toString();
    }

    public static String toSnakeCase(String value) {
        if (isBlank(value)) {
            return "";
        }

        String text = value.trim();
        StringBuilder builder = new StringBuilder(text.length() + 8);

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);

            if (isSeparator(current)) {
                appendUnderscore(builder);
                continue;
            }

            if (Character.isUpperCase(current)) {
                if (shouldAddWordBoundary(text, i, builder)) {
                    appendUnderscore(builder);
                }
                builder.append(Character.toLowerCase(current));
            } else {
                builder.append(current);
            }
        }

        return trimTrailingUnderscore(builder.toString());
    }

    private static boolean isSeparator(char value) {
        return value == '_' || value == '-' || Character.isWhitespace(value);
    }

    private static void appendUnderscore(StringBuilder builder) {
        if (builder.length() > 0 && builder.charAt(builder.length() - 1) != '_') {
            builder.append('_');
        }
    }

    private static boolean shouldAddWordBoundary(String text, int index, StringBuilder builder) {
        if (builder.length() == 0 || builder.charAt(builder.length() - 1) == '_') {
            return false;
        }

        char previous = text.charAt(index - 1);
        boolean previousIsLowerOrDigit = Character.isLowerCase(previous) || Character.isDigit(previous);
        boolean acronymEndsHere = Character.isUpperCase(previous)
                && index + 1 < text.length()
                && Character.isLowerCase(text.charAt(index + 1));

        return previousIsLowerOrDigit || acronymEndsHere;
    }

    private static String trimTrailingUnderscore(String value) {
        int end = value.length();
        while (end > 0 && value.charAt(end - 1) == '_') {
            end--;
        }
        return value.substring(0, end);
    }
}
