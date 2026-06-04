package io.github.javadevhelper.util;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * SQL table and column name validation helpers.
 */
public final class SqlNameUtils {

    private static final int MAX_NAME_LENGTH = 64;
    private static final Pattern SQL_NAME_PATTERN = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");
    private static final Set<String> RESERVED_WORDS = new HashSet<String>(Arrays.asList(
            "select", "insert", "update", "delete", "drop", "alter", "create", "table",
            "from", "where", "join", "union", "order", "group", "by", "having", "limit"
    ));

    private SqlNameUtils() {
    }

    public static boolean isValidTableName(String tableName) {
        return isValidSqlName(tableName);
    }

    public static boolean isValidColumnName(String columnName) {
        return isValidSqlName(columnName);
    }

    public static void validateTableName(String tableName) {
        validateSqlName(tableName, "tableName");
    }

    public static void validateColumnName(String columnName) {
        validateSqlName(columnName, "columnName");
    }

    private static boolean isValidSqlName(String value) {
        if (StringUtils.isBlank(value)) {
            return false;
        }

        String name = value.trim();
        return name.length() <= MAX_NAME_LENGTH
                && SQL_NAME_PATTERN.matcher(name).matches()
                && !RESERVED_WORDS.contains(name.toLowerCase(Locale.ROOT));
    }

    private static void validateSqlName(String value, String fieldName) {
        if (!isValidSqlName(value)) {
            throw new IllegalArgumentException(fieldName + " must use letters, numbers, or underscores, start with a letter or underscore, and avoid SQL reserved words.");
        }
    }
}
