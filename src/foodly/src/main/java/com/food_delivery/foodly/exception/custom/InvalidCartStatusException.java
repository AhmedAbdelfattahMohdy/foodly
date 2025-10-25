package com.food_delivery.foodly.exception.custom;

import com.food_delivery.foodly.enums.CartStatus;

public class InvalidCartStatusException extends RuntimeException {
    public InvalidCartStatusException(String message) {
        super(message);
    }

    public InvalidCartStatusException(CartStatus status) {
        super("Cannot modify cart with status: " + status);
    }
}
