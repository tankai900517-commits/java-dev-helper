package io.github.tankai900517.devhelper;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SqlNameUtilsTest {

    @Test
    void shouldValidateTableName() {
        assertTrue(SqlNameUtils.isValidTableName("user_account"));
        assertTrue(SqlNameUtils.isValidTableName("UserAccount1"));
        assertTrue(SqlNameUtils.isValidTableName("_system_table"));
        assertTrue(SqlNameUtils.isValidTableName("a".repeat(64)));
    }

    @Test
    void shouldRejectInvalidTableName() {
        assertFalse(SqlNameUtils.isValidTableName(null));
        assertFalse(SqlNameUtils.isValidTableName(""));
        assertFalse(SqlNameUtils.isValidTableName("1_user"));
        assertFalse(SqlNameUtils.isValidTableName("user-name"));
        assertFalse(SqlNameUtils.isValidTableName("user name"));
        assertFalse(SqlNameUtils.isValidTableName("user$name"));
        assertFalse(SqlNameUtils.isValidTableName("a".repeat(65)));
    }

    @Test
    void shouldValidateColumnName() {
        assertTrue(SqlNameUtils.isValidColumnName("id"));
        assertTrue(SqlNameUtils.isValidColumnName("created_at"));
        assertTrue(SqlNameUtils.isValidColumnName("_version2"));
        assertTrue(SqlNameUtils.isValidColumnName("b".repeat(64)));
    }

    @Test
    void shouldRejectInvalidColumnName() {
        assertFalse(SqlNameUtils.isValidColumnName(null));
        assertFalse(SqlNameUtils.isValidColumnName(""));
        assertFalse(SqlNameUtils.isValidColumnName("9column"));
        assertFalse(SqlNameUtils.isValidColumnName("created-at"));
        assertFalse(SqlNameUtils.isValidColumnName("created at"));
        assertFalse(SqlNameUtils.isValidColumnName("column.name"));
        assertFalse(SqlNameUtils.isValidColumnName("b".repeat(65)));
    }

    @Test
    void shouldDetectReservedKeyword() {
        assertTrue(SqlNameUtils.isReservedKeyword("SELECT"));
        assertTrue(SqlNameUtils.isReservedKeyword("from"));
        assertTrue(SqlNameUtils.isReservedKeyword("Where"));
        assertTrue(SqlNameUtils.isReservedKeyword("INSERT"));
        assertTrue(SqlNameUtils.isReservedKeyword("UPDATE"));
        assertTrue(SqlNameUtils.isReservedKeyword("DELETE"));
        assertTrue(SqlNameUtils.isReservedKeyword("TABLE"));
        assertTrue(SqlNameUtils.isReservedKeyword("GROUP"));
        assertTrue(SqlNameUtils.isReservedKeyword("ORDER"));
        assertTrue(SqlNameUtils.isReservedKeyword("BY"));
        assertTrue(SqlNameUtils.isReservedKeyword("USER"));
    }

    @Test
    void shouldRejectNonReservedKeyword() {
        assertFalse(SqlNameUtils.isReservedKeyword(null));
        assertFalse(SqlNameUtils.isReservedKeyword(""));
        assertFalse(SqlNameUtils.isReservedKeyword("account"));
        assertFalse(SqlNameUtils.isReservedKeyword("username"));
    }
}
