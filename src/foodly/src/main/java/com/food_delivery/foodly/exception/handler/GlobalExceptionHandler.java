package com.food_delivery.foodly.exception.handler;

import com.food_delivery.foodly.exception.custom.*;
import com.food_delivery.foodly.util.dto.GenericApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(CartItemNotFoundException.class)
    public ResponseEntity<GenericApiResponse> handleCartItemNotFound(
            CartItemNotFoundException ex, WebRequest request) {
        log.error("Cart item not found: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<GenericApiResponse> handleCustomerNotFound(
            CustomerNotFoundException ex, WebRequest request) {
        log.error("Customer not found: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(UnauthorizedCartAccessException.class)
    public ResponseEntity<GenericApiResponse> handleUnauthorizedCartAccess(
            UnauthorizedCartAccessException ex, WebRequest request) {
        log.warn("Unauthorized cart access attempt: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<GenericApiResponse> handleInsufficientStock(
            InsufficientStockException ex, WebRequest request) {
        log.warn("Insufficient stock: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.CONFLICT, request);
    }

    @ExceptionHandler(InvalidCartStatusException.class)
    public ResponseEntity<GenericApiResponse> handleInvalidCartStatus(
            InvalidCartStatusException ex, WebRequest request) {
        log.warn("Invalid cart status: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.CONFLICT, request);
    }

    @ExceptionHandler(InvalidOrderStatusTransitionException.class)
    public ResponseEntity<GenericApiResponse> handleInvalidOrderStatusTransition(
            InvalidOrderStatusTransitionException ex, WebRequest request) {
        log.warn("Invalid order status transition: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<GenericApiResponse> handleOrderNotFound(
            OrderNotFoundException ex, WebRequest request) {
        log.error("Order not found: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(UnauthorizedOrderAccessException.class)
    public ResponseEntity<GenericApiResponse> handleUnauthorizedOrderAccess(
            UnauthorizedOrderAccessException ex, WebRequest request) {
        log.warn("Unauthorized order access attempt: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN, request);
    }

    @ExceptionHandler(StatusNotFoundException.class)
    public ResponseEntity<GenericApiResponse> handleStatusNotFound(
            StatusNotFoundException ex, WebRequest request) {
        log.error("Status not found: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<GenericApiResponse> handleValidationErrors(
            MethodArgumentNotValidException ex, WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        log.warn("Validation errors: {}", errors);

        GenericApiResponse.ApiError apiError = new GenericApiResponse.ApiError();
        apiError.setCode(HttpStatus.BAD_REQUEST.value());
        apiError.setMessage("Validation failed");
        apiError.setDetails(ex.getMessage());
        apiError.setValidationErrors(errors);

        GenericApiResponse apiResponse = GenericApiResponse.builder()
                .success(false)
                .error(apiError)
                .build();

        return new ResponseEntity<>(apiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MenuItemNotFoundException.class)
    public ResponseEntity<GenericApiResponse> handleMenuItemNotFound(MenuItemNotFoundException ex, WebRequest request) {
        log.error("Menu item not found: {}", ex.getMessage());
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<GenericApiResponse> handleGenericException(
            Exception ex, WebRequest request) {
        log.error("Unexpected error occurred: ", ex);
        return buildErrorResponse(
                "An unexpected error occurred: " + ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR,
                request);
    }

    private ResponseEntity<GenericApiResponse> buildErrorResponse(
            String message, HttpStatus status, WebRequest request) {
        GenericApiResponse apiResponse = GenericApiResponse.error(
                status.value(),
                status.getReasonPhrase(),
                message
        );
        return new ResponseEntity<>(apiResponse, status);
    }

}
