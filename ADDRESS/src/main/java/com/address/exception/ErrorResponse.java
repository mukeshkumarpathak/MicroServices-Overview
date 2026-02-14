package com.address.exception;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.springframework.http.HttpStatus;

import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorResponse {
    private  String message;
    @JsonDeserialize(using = HttpStatusDeserializer.class)
    private HttpStatus status;
    private LocalDateTime timestamp;

    public static class HttpStatusDeserializer extends JsonDeserializer<HttpStatus> {
        @Override
        public HttpStatus deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            String value = p.getValueAsString();
            if (value == null) {
                return null;
            }
            
            // Handle formats like "404 NOT_FOUND" or just "NOT_FOUND"
            if (value.contains(" ")) {
                String[] parts = value.split(" ", 2);
                if (parts.length == 2) {
                    try {
                        // Try to parse as integer first (404)
                        return HttpStatus.valueOf(Integer.parseInt(parts[0]));
                    } catch (NumberFormatException e) {
                        // If not a number, use the enum name (NOT_FOUND)
                        return HttpStatus.valueOf(parts[1]);
                    }
                }
            }
            
            // Handle just the enum name
            try {
                return HttpStatus.valueOf(value);
            } catch (IllegalArgumentException e) {
                // Try to parse as integer
                return HttpStatus.valueOf(Integer.parseInt(value));
            }
        }
    }

    public ErrorResponse() {
    }

    public  ErrorResponse(String message, HttpStatus status) {
        this.message = message;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
