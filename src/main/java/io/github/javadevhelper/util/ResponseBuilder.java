package io.github.javadevhelper.util;

import java.util.Objects;

/**
 * Builds simple unified response objects without binding to a web framework.
 */
public final class ResponseBuilder {

    public static final String SUCCESS_CODE = "SUCCESS";
    public static final String DEFAULT_FAILURE_CODE = "FAILURE";

    private ResponseBuilder() {
    }

    public static <T> Response<T> success(T data) {
        return success("Success", data);
    }

    public static <T> Response<T> success(String message, T data) {
        return new Response<T>(true, SUCCESS_CODE, message, data);
    }

    public static Response<Void> failure(String message) {
        return failure(DEFAULT_FAILURE_CODE, message);
    }

    public static Response<Void> failure(String code, String message) {
        String responseCode = StringUtils.isBlank(code) ? DEFAULT_FAILURE_CODE : code.trim();
        String responseMessage = StringUtils.isBlank(message) ? "Failure" : message.trim();
        return new Response<Void>(false, responseCode, responseMessage, null);
    }

    public static final class Response<T> {

        private final boolean success;
        private final String code;
        private final String message;
        private final T data;

        private Response(boolean success, String code, String message, T data) {
            this.success = success;
            this.code = code;
            this.message = message;
            this.data = data;
        }

        public boolean isSuccess() {
            return success;
        }

        public String getCode() {
            return code;
        }

        public String getMessage() {
            return message;
        }

        public T getData() {
            return data;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Response)) {
                return false;
            }
            Response<?> response = (Response<?>) object;
            return success == response.success
                    && Objects.equals(code, response.code)
                    && Objects.equals(message, response.message)
                    && Objects.equals(data, response.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(success, code, message, data);
        }

        @Override
        public String toString() {
            return "Response{"
                    + "success=" + success
                    + ", code='" + code + '\''
                    + ", message='" + message + '\''
                    + ", data=" + data
                    + '}';
        }
    }
}
