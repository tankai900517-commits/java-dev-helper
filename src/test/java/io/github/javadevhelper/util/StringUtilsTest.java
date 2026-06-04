package io.github.javadevhelper.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringUtilsTest {

    @Test
    void shouldCheckBlankStrings() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
        assertFalse(StringUtils.isBlank("user"));
        assertTrue(StringUtils.isNotBlank("user"));
    }

    @Test
    void shouldConvertToCamelCase() {
        assertEquals("", StringUtils.toCamelCase(null));
        assertEquals("", StringUtils.toCamelCase(" "));
        assertEquals("userName", StringUtils.toCamelCase("user_name"));
        assertEquals("userName", StringUtils.toCamelCase("USER_NAME"));
        assertEquals("userAccountId", StringUtils.toCamelCase("user-account-id"));
        assertEquals("userName", StringUtils.toCamelCase(" user name "));
    }

    @Test
    void shouldConvertToSnakeCase() {
        assertEquals("", StringUtils.toSnakeCase(null));
        assertEquals("", StringUtils.toSnakeCase(" "));
        assertEquals("user_name", StringUtils.toSnakeCase("userName"));
        assertEquals("user_name", StringUtils.toSnakeCase("UserName"));
        assertEquals("url_value", StringUtils.toSnakeCase("URLValue"));
        assertEquals("user_account_id", StringUtils.toSnakeCase("user account id"));
    }
}
