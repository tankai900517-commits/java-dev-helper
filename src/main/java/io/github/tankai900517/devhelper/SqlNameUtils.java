package io.github.tankai900517.devhelper;

import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

public final class SqlNameUtils {

    private static final int MAX_NAME_LENGTH = 64;
    private static final Pattern SQL_NAME_PATTERN = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");
    private static final Set<String> RESERVED_KEYWORDS = Set.of(
            "SELECT",
            "FROM",
            "WHERE",
            "INSERT",
            "UPDATE",
            "DELETE",
            "TABLE",
            "GROUP",
            "ORDER",
            "BY",
            "USER"
    );

    private SqlNameUtils() {
    }

    public static boolean isValidTableName(String name) {
        return isValidName(name);
    }

    public static boolean isValidColumnName(String name) {
        return isValidName(name);
    }

    public static boolean isReservedKeyword(String name) {
        return name != null && RESERVED_KEYWORDS.contains(name.toUpperCase(Locale.ROOT));
    }

    private static boolean isValidName(String name) {
        return name != null
                && !name.isEmpty()
                && name.length() <= MAX_NAME_LENGTH
                && SQL_NAME_PATTERN.matcher(name).matches();
    }
}
