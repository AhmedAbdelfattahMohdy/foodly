package com.food_delivery.javaeats.util.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class GenericApiResponse {
    private Object result;
    private boolean success;
    private ApiError error;

    // Inner class for ApiError
    public static class ApiError {
        private int code;
        private String message;
        private String details;
        private Object validationErrors;
    }
}
