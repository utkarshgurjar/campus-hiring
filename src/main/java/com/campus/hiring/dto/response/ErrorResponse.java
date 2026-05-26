package com.campus.hiring.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

public class ErrorResponse {

    @JsonProperty("is_success")
    private boolean success;

    @JsonProperty("error_message")
    private String errorMessage;

    private LocalDateTime timestamp;

    public ErrorResponse() {
    }

    public ErrorResponse(String errorMessage) {
        this.success = false;
        this.errorMessage = errorMessage;
        this.timestamp = LocalDateTime.now();
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
