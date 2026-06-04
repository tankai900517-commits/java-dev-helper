package io.github.javadevhelper.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ResponseBuilderTest {

    @Test
    void shouldBuildSuccessResponse() {
        ResponseBuilder.Response<String> response = ResponseBuilder.success("created");

        assertTrue(response.isSuccess());
        assertEquals(ResponseBuilder.SUCCESS_CODE, response.getCode());
        assertEquals("Success", response.getMessage());
        assertEquals("created", response.getData());
    }

    @Test
    void shouldBuildSuccessResponseWithMessage() {
        ResponseBuilder.Response<Integer> response = ResponseBuilder.success("Created", 1);

        assertTrue(response.isSuccess());
        assertEquals("Created", response.getMessage());
        assertEquals(1, response.getData());
    }

    @Test
    void shouldBuildFailureResponse() {
        ResponseBuilder.Response<Void> response = ResponseBuilder.failure("USER_NOT_FOUND", "User not found");

        assertFalse(response.isSuccess());
        assertEquals("USER_NOT_FOUND", response.getCode());
        assertEquals("User not found", response.getMessage());
        assertNull(response.getData());
    }

    @Test
    void shouldUseDefaultFailureValues() {
        ResponseBuilder.Response<Void> response = ResponseBuilder.failure(" ", " ");

        assertFalse(response.isSuccess());
        assertEquals(ResponseBuilder.DEFAULT_FAILURE_CODE, response.getCode());
        assertEquals("Failure", response.getMessage());
    }
}
