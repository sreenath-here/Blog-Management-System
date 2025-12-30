package com.project.exceptions;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiError {
    private final int status;
    private final String error;
    private final String message;
    private final Map<String, String> details;
    private final LocalDateTime timestamp;

    // Private constructor for Builder
    private ApiError(Builder builder) {
        this.status = builder.status;
        this.error = builder.error;
        this.message = builder.message;
        this.details = builder.details;
        this.timestamp = builder.timestamp;
    }

    // Getters
    public int getStatus() { return status; }
    public String getError() { return error; }
    public String getMessage() { return message; }
    public Map<String, String> getDetails() { return details; }
    public LocalDateTime getTimestamp() { return timestamp; }

    // Static Builder Method
    public static Builder builder() {
        return new Builder();
    }

    // Builder Class
    public static class Builder {
        private int status;
        private String error;
        private String message;
        private Map<String, String> details;
        private LocalDateTime timestamp = LocalDateTime.now(); // Default value

        public Builder status(int status) {
            this.status = status;
            return this;
        }

        public Builder error(String error) {
            this.error = error;
            return this;
        }

        public Builder message(String message) {
            this.message = message;
            return this;
        }

        public Builder details(Map<String, String> details) {
            this.details = details;
            return this;
        }

        public Builder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public ApiError build() {
            return new ApiError(this);
        }
    }

    @Override
    public String toString() {
        return "ApiError{" + "status=" + status + ", error='" + error + '\'' +
               ", message='" + message + '\'' + ", details=" + details +
               ", timestamp=" + timestamp + '}';
    }
}

