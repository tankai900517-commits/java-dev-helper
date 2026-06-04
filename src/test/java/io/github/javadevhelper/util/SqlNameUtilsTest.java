package io.github.javadevhelper.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SqlNameUtilsTest {

    @Test
    void shouldValidateTableNames() {
        assertTrue(SqlNameUtils.isValidTableName("sys_user"));
        assertTrue(SqlNameUtils.isValidTableName("_audit_log"));

        assertFalse(SqlNameUtils.isValidTableName(null));
        assertFalse(SqlNameUtils.isValidTableName(""));
        assertFalse(SqlNameUtils.isValidTableName("1_user"));
        assertFalse(SqlNameUtils.isValidTableName("user-name"));
        assertFalse(SqlNameUtils.isValidTableName("user;drop table user"));
        assertFalse(SqlNameUtils.isValidTableName("select"));
    }

    @Test
    void shouldValidateColumnNames() {
        assertTrue(SqlNameUtils.isValidColumnName("user_name"));
        assertTrue(SqlNameUtils.isValidColumnName("created_at_2026"));

        assertFalse(SqlNameUtils.isValidColumnName("user.name"));
        assertFalse(SqlNameUtils.isValidColumnName("order"));
    }

    @Test
    void shouldThrowForInvalidNames() {
        assertDoesNotThrow(() -> SqlNameUtils.validateTableName("sys_user"));
        assertThrows(IllegalArgumentException.class, () -> SqlNameUtils.validateColumnName("drop"));
    }
}
