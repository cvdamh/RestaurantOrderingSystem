package com.restaurant.exception;

public class InvalidMenuItemException extends RestaurantException {

    private static final long serialVersionUID = 1L;

    public InvalidMenuItemException(String message) {
        super(message);
    }

    public InvalidMenuItemException(String message, Throwable cause) {
        super(message, cause);
    }
}