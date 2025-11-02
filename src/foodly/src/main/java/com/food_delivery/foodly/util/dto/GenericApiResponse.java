package com.food_delivery.foodly.util.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GenericApiResponse {
    private Object result;
    private boolean success;
    private ApiError error;

    public static GenericApiResponse success(Object result) {
        return GenericApiResponse.builder()
                .success(true)
                .result(result)
                .build();
    }

    public static GenericApiResponse error(int code, String message, String details) {
        ApiError apiError = new ApiError();
        apiError.setCode(code);
        apiError.setMessage(message);
        apiError.setDetails(details);

        return GenericApiResponse.builder()
                .success(false)
                .error(apiError)
                .build();
    }

    @Data
    public static class ApiError {
        private int code;
        private String message;
        private String details;
        private Object validationErrors;
    }
}
